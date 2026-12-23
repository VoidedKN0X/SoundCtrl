package com.vknxworks.soundctrl.device

import android.Manifest
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.drawable.Icon
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import com.vknxworks.soundctrl.MainActivity
import com.vknxworks.soundctrl.R
import com.vknxworks.soundctrl.container
import com.vknxworks.soundctrl.proto.Control
import com.vknxworks.soundctrl.proto.Kind
import com.vknxworks.soundctrl.proto.NoiseMode
import com.vknxworks.soundctrl.ui.lock.AppLock
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

/** What a tap on the noise control tile does, apart from Android's own classes so it can be tested. */
object NoiseCycle {
    /** The next mode: noise cancelling, Ambient Aware, TalkThru, and round again. Older headphones only know on and off. */
    fun next(now: NoiseMode?, onOffOnly: Boolean): NoiseMode = when {
        onOffOnly -> if (now == NoiseMode.ANC) NoiseMode.OFF else NoiseMode.ANC
        now == NoiseMode.ANC -> NoiseMode.AMBIENT
        now == NoiseMode.AMBIENT -> NoiseMode.TALKTHRU
        else -> NoiseMode.ANC
    }

    /** Can SoundCtrl change this device's noise control? Never for a model whose commands aren't established. */
    fun supported(s: DeviceState): Boolean = when (s.control) {
        Control.HP_P4 -> s.noise != null
        Control.HP_AA -> true
        Control.HP_AIROHA -> s.airohaSettings
        else -> false
    }

    /** The last headphones or earbuds that were connected; speakers have no noise control. */
    fun pick(list: List<Remembered>, kindOf: (String?) -> Kind?): Remembered? =
        list.firstOrNull { kindOf(it.pid).let { k -> k != null && k != Kind.SPEAKER } }
}

/**
 * The Quick Settings tile "Noise control", there only if you add it. A tap goes to the next mode on your last
 * headphones. Nothing runs for it in the background: SoundCtrl connects when you tap, sets the mode and lets go again,
 * unless the app itself already had the connection.
 */
class NoiseTile : TileService() {
    override fun onStartListening() = show(null)

    private fun show(note: String?) {
        val tile = qsTile ?: return
        val c = container
        val live = c.devices.session.value?.state?.value?.takeIf { it.connected && NoiseCycle.supported(it) }
        tile.label = getString(R.string.noise_control)
        tile.icon = Icon.createWithResource(this, R.drawable.tile_noise)
        tile.subtitle = note ?: live?.noise?.let { getString(label(it)) } ?: getString(R.string.tile_tap)
        tile.state = if (live?.noise != null && live.noise != NoiseMode.OFF) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.updateTile()
    }

    override fun onClick() {
        val c = container
        val allowed = checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED
        // With the app lock on, SoundCtrl's controls stay behind it, here too.
        if (!allowed || (c.vault.enabled && !AppLock.unlocked)) return openApp()
        if (running?.isActive == true) return
        show(getString(R.string.tile_connecting))
        running = c.appScope.launch {
            withTimeoutOrNull(3_000) { c.devices.loaded.first { it } }
            val open = c.devices.session.value
            if (open?.updating == true) return@launch show(getString(R.string.tile_busy))
            val mine = open?.takeIf { it.state.value.connected && NoiseCycle.supported(it.state.value) }
            val target = NoiseCycle.pick(c.devices.remembered.value) { com.vknxworks.soundctrl.proto.Catalog.find(it)?.kind }
            if (mine == null && target == null) {
                show(null)
                return@launch openApp()
            }
            val session = mine ?: c.devices.open(target!!.address, target.pid, target.le)
            var note = getString(R.string.tile_not_reached)
            try {
                val state = withTimeoutOrNull(REACH_MS) { session.state.first { it.connected && NoiseCycle.supported(it) && (it.noise != null || it.control == Control.HP_AA) } }
                if (state != null) {
                    val next = NoiseCycle.next(state.noise, state.control == Control.HP_AA)
                    note = getString(if (session.setNoise(next)) label(next) else R.string.tile_not_changed)
                }
            } finally {
                // Opened for this tap only: let go, so the headphones are free again and nothing keeps running.
                if (open == null && c.devices.session.value === session && !c.devices.onScreen) c.devices.disconnect()
            }
            show(note)
        }
    }

    private fun openApp() {
        startActivityAndCollapse(PendingIntent.getActivity(this, 0, Intent(this, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK), PendingIntent.FLAG_IMMUTABLE))
    }

    private fun label(m: NoiseMode): Int = when (m) {
        NoiseMode.OFF -> R.string.noise_off
        NoiseMode.ANC -> R.string.noise_anc
        NoiseMode.AMBIENT -> R.string.noise_ambient
        NoiseMode.TALKTHRU -> R.string.noise_talkthru
    }

    private companion object {
        /** One tap at a time, also when Android makes a new tile object in between. */
        var running: Job? = null
        const val REACH_MS = 15_000L
    }
}
