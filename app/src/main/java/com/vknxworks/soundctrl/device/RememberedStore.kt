package com.vknxworks.soundctrl.device

import com.vknxworks.soundctrl.data.crypto.DataKeyStore
import com.vknxworks.soundctrl.data.crypto.SealedFile
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

/** Where versions up to 0.1.3 kept the list (plain JSON in the settings). */
interface OldList {
    suspend fun read(): String?
    suspend fun remove()
}

/**
 * The remembered devices in `devices.json`, encrypted at rest ([SealedFile]) under the app's data key ([DataKeyStore]);
 * never written unencrypted. One call at a time, off the main thread.
 *
 * The list is a snapshot of what the devices themselves report, so when the key is really lost ([DataKeyStore.State.LOST])
 * the next device that is remembered starts a new list. The old file is kept aside under a name of its own, and joins the
 * new list if it ever opens again. While the phone's secure storage only doesn't answer, nothing is moved: what is
 * remembered then is kept in memory and saved once the key is there.
 */
class RememberedStore(private val dir: File, private val keys: DataKeyStore, private val old: OldList) {
    private val json = Json { ignoreUnknownKeys = true }
    private val file = File(dir, FILE)
    private val tmp = File(dir, "$FILE.tmp")

    var list: List<Remembered> = emptyList()
        private set
    /** The stored file has been read, or there was none. */
    private var opened = false
    /** Changes that aren't in the file yet. */
    private var unsaved = false

    /** There is a stored list, and it can't be opened. */
    val unreadable: Boolean get() = !opened && file.exists()

    private fun open(from: File, older: Boolean = false): List<Remembered>? {
        val bytes = runCatching { from.readBytes() }.getOrNull() ?: return null
        if (!SealedFile.isSealed(bytes)) return decode(bytes)
        for (key in listOfNotNull(keys.get(create = false)) + if (older) keys.older() else emptyList()) {
            runCatching { SealedFile.open(key, bytes) }.onSuccess { return decode(it) }
        }
        return null
    }

    private fun decode(bytes: ByteArray): List<Remembered>? =
        runCatching { json.decodeFromString<List<Remembered>>(String(bytes, Charsets.UTF_8)) }.getOrNull()

    /** [now] first: it is newer. */
    private fun join(now: List<Remembered>, more: List<Remembered>) = now + more.filter { m -> now.none { it.address == m.address } }

    private fun asides() = dir.listFiles().orEmpty().filter { it.name.startsWith(FILE + ASIDE) }

    /** Reads what can be read, and saves what waits. True when nothing is left to do. */
    suspend fun load(): Boolean {
        if (!opened) {
            if (file.exists()) {
                val stored = open(file) ?: return false
                list = join(list, stored)
                // An ordinary file (written by an earlier version while there was no data key) is sealed now.
                unsaved = unsaved || runCatching { !SealedFile.isSealed(file.readBytes()) }.getOrDefault(true)
            } else {
                old.read()?.let { decode(it.toByteArray(Charsets.UTF_8)) }?.let { list = join(list, it); unsaved = true }
            }
            opened = true
        }
        val back = asides().mapNotNull { f -> open(f, older = true)?.let { f to it } }
        if (back.isNotEmpty()) {
            list = back.fold(list) { now, (_, more) -> join(now, more) }
            unsaved = true
        }
        if (unsaved) unsaved = !write(list)
        if (unsaved) return false
        back.forEach { (f, _) -> f.delete() }
        if (file.exists()) old.remove()
        return true
    }

    /** Changes the list; false when it couldn't be saved (yet): it is kept in memory. */
    suspend fun change(f: (List<Remembered>) -> List<Remembered>): Boolean {
        load()
        val next = f(list)
        if (next == list) return !unsaved
        list = next
        unsaved = true
        if (!opened) {
            if (keys.state == DataKeyStore.State.BUSY) return false
            if (!setAside()) return false
            opened = true
        }
        unsaved = !write(next)
        return !unsaved
    }

    private fun setAside(): Boolean {
        if (keys.startNew() == null) return false
        var time = System.currentTimeMillis()
        while (File(dir, "$FILE$ASIDE-$time").exists()) time++
        return file.renameTo(File(dir, "$FILE$ASIDE-$time"))
    }

    /** Saves [all] in one step and reads it back. True when the file on disk holds exactly that. */
    private fun write(all: List<Remembered>): Boolean = try {
        val plain = json.encodeToString(all).toByteArray(Charsets.UTF_8)
        // With no list yet nobody chose a new key: a lost one makes way here, and is kept.
        val key = keys.get(create = true) ?: (if (keys.state == DataKeyStore.State.LOST) keys.startNew() else null) ?: throw IllegalStateException("no key")
        SealedFile.writeAtomic(file, tmp, SealedFile.sealChecked(key, plain) ?: throw IllegalStateException("not sealed"))
        SealedFile.open(key, file.readBytes()).contentEquals(plain)
    } catch (e: Exception) {
        false
    }

    /** "Forgot PIN?": the list goes, also when it can't be opened, with everything kept aside. False when a file stayed. */
    suspend fun forgetAll(): Boolean {
        list = emptyList()
        unsaved = false
        file.delete()
        tmp.delete()
        asides().forEach { it.delete() }
        if (keys.get(create = false) == null) keys.startNew()
        dir.listFiles().orEmpty().filter { it.name.startsWith(DataKeyStore.FILE) && ASIDE in it.name }.forEach { it.delete() }
        old.remove()
        opened = true
        return !file.exists() && !tmp.exists() && asides().isEmpty()
    }

    companion object {
        const val FILE = "devices.json"
        private const val ASIDE = ".unreadable"
    }
}
