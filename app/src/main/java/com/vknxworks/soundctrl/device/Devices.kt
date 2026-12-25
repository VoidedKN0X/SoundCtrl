package com.vknxworks.soundctrl.device

import android.annotation.SuppressLint
import android.bluetooth.BluetoothA2dp
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothHeadset
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothProfile
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanFilter
import android.bluetooth.le.ScanResult
import android.bluetooth.le.ScanSettings
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.ParcelUuid
import androidx.datastore.preferences.core.stringPreferencesKey
import com.vknxworks.soundctrl.data.crypto.DataKeyStore
import com.vknxworks.soundctrl.data.crypto.KeystoreWrapper
import com.vknxworks.soundctrl.proto.AdvertParser
import com.vknxworks.soundctrl.proto.Catalog
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.Serializable

/** A device SoundCtrl remembers (stored on the phone only). */
@Serializable
data class Remembered(
    val address: String,
    val name: String,
    val pid: String? = null,
    val firmware: String? = null,
    /** Last battery levels seen (percent). */
    val battery: Int? = null,
    val left: Int? = null,
    val right: Int? = null,
    val case: Int? = null,
    val le: Boolean = true,
)

/** Something found by a scan or among the phone's paired devices. */
data class Found(val address: String, val name: String, val pid: String?, val le: Boolean, val rssi: Int?)

/**
 * The remembered devices ([RememberedStore]: encrypted at rest), scanning, and the one open connection. Everything that
 * reads or writes the list goes through this class, one step at a time, off the main thread.
 */
@SuppressLint("MissingPermission") // The UI asks for BLUETOOTH_SCAN / BLUETOOTH_CONNECT first.
class Devices(private val context: Context, private val scope: CoroutineScope, private val settings: com.vknxworks.soundctrl.data.settings.SafePrefs) {
    /** Where versions up to 0.1.3 kept the list (plain JSON in the settings DataStore). */
    private val legacyKey = stringPreferencesKey("devices")
    private val store = RememberedStore(
        context.filesDir,
        DataKeyStore(context.filesDir, KeystoreWrapper(KEY_ALIAS)),
        object : OldList {
            override suspend fun read(): String? = runCatching { settings.dataOrCautious.first()[legacyKey] }.getOrNull()
            override suspend fun remove() {
                runCatching { if (read() != null) settings.edit { it.remove(legacyKey) } }
            }
        },
    )

    /** One reader or writer of the list at a time. */
    private val mutex = Mutex()

    private val _remembered = MutableStateFlow<List<Remembered>>(emptyList())
    val remembered: StateFlow<List<Remembered>> = _remembered

    /** False until the stored list has been read (or couldn't be); [remembered] is empty until then. */
    private val _loaded = MutableStateFlow(false)
    val loaded: StateFlow<Boolean> = _loaded

    /** There are remembered devices, and they can't be opened. */
    private val _unreadable = MutableStateFlow(false)
    val unreadable: StateFlow<Boolean> = _unreadable

    init {
        scope.launch(Dispatchers.IO) {
            if (withStore { load() }) return@launch
            // Often it only takes a moment.
            for (pause in listOf(1_000L, 4_000L, 15_000L, 60_000L, 300_000L)) {
                delay(pause)
                if (withStore { load() }) break
            }
        }
    }

    private suspend fun withStore(what: suspend RememberedStore.() -> Boolean): Boolean = mutex.withLock {
        val ok = try {
            store.what()
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            false
        }
        _remembered.value = store.list
        _unreadable.value = store.unreadable
        _loaded.value = true
        ok
    }

    fun remember(r: Remembered) = change { list -> listOf(r) + list.filter { it.address != r.address } }

    fun forget(address: String) = change { list -> list.filter { it.address != address } }

    /** "Forgot PIN?" or "Forget all devices": the stored list goes even when it can't be opened, with what was kept aside. */
    fun forgetAll() = scope.launch(Dispatchers.IO) { withStore { forgetAll() } }

    /** The same, and whether all of it is gone from the phone. */
    suspend fun forgetAllNow(): Boolean = kotlinx.coroutines.withContext(Dispatchers.IO) { withStore { forgetAll() } }

    private fun change(transform: (List<Remembered>) -> List<Remembered>) = scope.launch(Dispatchers.IO) { withStore { change(transform) } }

    // ---------- scanning ----------

    private val _found = MutableStateFlow<List<Found>>(emptyList())
    val found: StateFlow<List<Found>> = _found
    private val _scanning = MutableStateFlow(false)
    val scanning: StateFlow<Boolean> = _scanning
    private var scanJob: Job? = null

    private val callback = object : ScanCallback() {
        override fun onScanResult(type: Int, r: ScanResult) {
            val rec = r.scanRecord ?: return
            val data = rec.getManufacturerSpecificData(AdvertParser.HARMAN_COMPANY)
                ?: rec.getManufacturerSpecificData(AdvertParser.HARMAN_COMPANY_HEADPHONES)
                ?: rec.getServiceData(ParcelUuid.fromString(AdvertParser.SERVICE_FDDF))
                ?: rec.getServiceData(ParcelUuid.fromString(AdvertParser.SERVICE_DFFD))
                ?: rec.getServiceData(ParcelUuid.fromString(AdvertParser.SERVICE_FC69))
            val adv = AdvertParser.parse(data)
            val product = Catalog.find(adv?.pid)
            val name = rec.deviceName ?: r.device.name ?: product?.name ?: return
            val f = Found(r.device.address, name, adv?.pid, le = true, rssi = r.rssi)
            _found.update { list ->
                val old = list.firstOrNull { it.address == f.address }
                // Signal strength isn't shown anywhere: an advertisement that changes nothing else keeps the list
                // as it is, so the screen isn't redrawn for every packet during a scan.
                if (old != null && old.copy(rssi = f.rssi) == f) list
                else (list.filter { it.address != f.address } + f).sortedBy { it.name }
            }
        }
    }

    fun scan(seconds: Int = 15) {
        val adapter = context.getSystemService(BluetoothManager::class.java)?.adapter ?: return
        if (!adapter.isEnabled) return
        val scanner = adapter.bluetoothLeScanner ?: return
        scanJob?.cancel()
        // Paired JBL devices first (classic Bluetooth headphones may not advertise while connected).
        val paired = adapter.bondedDevices.orEmpty().filter { (it.name ?: "").contains("JBL", ignoreCase = true) }
            .map { Found(it.address, it.name ?: it.address, null, le = false, rssi = null) }
        _found.value = paired
        val filters = listOf(
            ScanFilter.Builder().setManufacturerData(AdvertParser.HARMAN_COMPANY, ByteArray(0)).build(),
            ScanFilter.Builder().setManufacturerData(AdvertParser.HARMAN_COMPANY_HEADPHONES, ByteArray(0)).build(),
            ScanFilter.Builder().setServiceData(ParcelUuid.fromString(AdvertParser.SERVICE_FDDF), ByteArray(0)).build(),
            ScanFilter.Builder().setServiceData(ParcelUuid.fromString(AdvertParser.SERVICE_DFFD), ByteArray(0)).build(),
            ScanFilter.Builder().setServiceData(ParcelUuid.fromString(AdvertParser.SERVICE_FC69), ByteArray(0)).build(),
        )
        val settings = ScanSettings.Builder().setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY).build()
        try {
            scanner.startScan(filters, settings, callback)
        } catch (_: SecurityException) {
            return
        }
        _scanning.value = true
        scanJob = scope.launch {
            delay(seconds * 1000L)
            stopScan()
        }
    }

    fun stopScan() {
        scanJob?.cancel()
        try {
            context.getSystemService(BluetoothManager::class.java)?.adapter?.bluetoothLeScanner?.stopScan(callback)
        } catch (_: Exception) {
        }
        _scanning.value = false
    }

    // ---------- the one open connection ----------

    private val _session = MutableStateFlow<DeviceSession?>(null)
    val session: StateFlow<DeviceSession?> = _session

    /** Is SoundCtrl on screen? Sessions only retry while it is ([setForeground]). */
    private val foreground = MutableStateFlow(false)
    val onScreen: Boolean get() = foreground.value

    /**
     * Opens (or reuses) the connection to [address]. Only one device is connected at a time. A session that is
     * waiting for its device tries again at once.
     */
    fun open(address: String, pid: String?, le: Boolean): DeviceSession {
        _session.value?.let { if (it.address == address) { it.wake(); return it } }
        _session.value?.let { if (it.updating) return it else it.close() }
        stopScan()
        lateinit var s: DeviceSession
        s = DeviceSession(context, address, pid, le, foreground) { st ->
            // After every (re)connection: keep the remembered entry current. Not for a session closed meanwhile.
            if (_session.value === s) remember(rememberedFrom(address, st, le))
        }
        _session.value = s
        s.start()
        return s
    }

    fun disconnect() {
        val s = _session.value ?: return
        if (s.updating) return
        s.close()
        _session.value = null
    }

    /**
     * Called when SoundCtrl comes to the foreground and when it leaves it. While it is in the foreground, a
     * receiver listens for the phone connecting to a device (ACL link, A2DP or headset profile); the open session
     * for that device then connects at once. Nothing listens while SoundCtrl is in the background.
     */
    fun setForeground(on: Boolean) {
        if (foreground.value == on) return
        foreground.value = on
        if (on) {
            registerConnectionReceiver()
            _session.value?.wake()
        } else {
            unregisterConnectionReceiver()
        }
    }

    private var receiverRegistered = false

    private val connectionReceiver = object : BroadcastReceiver() {
        override fun onReceive(c: Context, intent: Intent) {
            val connected = when (intent.action) {
                BluetoothDevice.ACTION_ACL_CONNECTED -> true
                BluetoothA2dp.ACTION_CONNECTION_STATE_CHANGED, BluetoothHeadset.ACTION_CONNECTION_STATE_CHANGED ->
                    intent.getIntExtra(BluetoothProfile.EXTRA_STATE, -1) == BluetoothProfile.STATE_CONNECTED
                else -> false
            }
            if (!connected) return
            val device = intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE, BluetoothDevice::class.java) ?: return
            val s = _session.value ?: return
            if (device.address.equals(s.address, ignoreCase = true)) s.wake()
        }
    }

    private fun registerConnectionReceiver() {
        if (receiverRegistered) return
        val filter = IntentFilter().apply {
            addAction(BluetoothDevice.ACTION_ACL_CONNECTED)
            addAction(BluetoothA2dp.ACTION_CONNECTION_STATE_CHANGED)
            addAction(BluetoothHeadset.ACTION_CONNECTION_STATE_CHANGED)
        }
        try {
            // Protected system broadcasts (only the Bluetooth stack can send them), delivered with BLUETOOTH_CONNECT.
            // RECEIVER_EXPORTED because they come from the Bluetooth process, not from SoundCtrl itself.
            context.registerReceiver(connectionReceiver, filter, Context.RECEIVER_EXPORTED)
            receiverRegistered = true
        } catch (_: Exception) {
        }
    }

    private fun unregisterConnectionReceiver() {
        if (!receiverRegistered) return
        receiverRegistered = false
        try {
            context.unregisterReceiver(connectionReceiver)
        } catch (_: Exception) {
        }
    }

    companion object {
        private const val KEY_ALIAS = "soundctrl_data_at_rest"

        fun rememberedFrom(address: String, st: DeviceState, le: Boolean) = Remembered(
            address, st.name ?: st.product?.name ?: address, st.pid, st.firmware,
            st.battery?.percent, st.batteryLeft?.percent, st.batteryRight?.percent, st.batteryCase?.percent, le,
        )
    }
}
