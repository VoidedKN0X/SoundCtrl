package com.vknxworks.soundctrl

import com.vknxworks.soundctrl.data.crypto.DataKeyStore
import com.vknxworks.soundctrl.data.crypto.KeyWrapper
import com.vknxworks.soundctrl.device.OldList
import com.vknxworks.soundctrl.device.Remembered
import com.vknxworks.soundctrl.device.RememberedStore
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.File
import java.nio.file.Files

class RememberedStoreTest {
    private class Hardware : KeyWrapper {
        var made = 0
        val dead = HashSet<Int>()
        var busy = false
        override fun wrap(plain: ByteArray): ByteArray = if (busy) error("busy") else byteArrayOf((++made).toByte()) + plain
        override fun unwrap(wrapped: ByteArray): ByteArray = if (busy || wrapped[0].toInt() in dead) error("no") else wrapped.drop(1).toByteArray()
        override fun isBusy(error: Throwable) = busy
        fun allDead() { dead += 1..made }
    }

    private class Old(var text: String? = null) : OldList {
        override suspend fun read() = text
        override suspend fun remove() { text = null }
    }

    private lateinit var dir: File
    private val hw = Hardware()
    private val old = Old()
    private var now = 0L

    @Before fun setUp() { dir = Files.createTempDirectory("sound").toFile() }
    @After fun tearDown() { dir.deleteRecursively() }

    private suspend fun start() = RememberedStore(dir, DataKeyStore(dir, hw) { now }, old).also { it.load() }
    private fun files() = dir.listFiles()!!.associate { it.name to it.readBytes().toList() }
    private suspend fun RememberedStore.add(a: String) = change { l -> listOf(Remembered(a, a)) + l.filter { it.address != a } }
    private fun RememberedStore.names() = list.map { it.address }

    @Test fun aLostOrBusyKeyChangesNothingUntilADeviceIsRemembered() = runBlocking {
        start().add("a")
        val before = files()
        for (busy in listOf(true, false)) {
            hw.busy = busy
            if (!busy) hw.allDead()
            val s = start()
            assertTrue(s.unreadable)
            assertEquals(before, files())
        }
        hw.dead.clear()
        assertEquals(listOf("a"), start().names())
    }

    @Test fun whileTheKeyIsBusyNothingIsMovedAndTheChangeIsSavedLater() = runBlocking {
        start().add("a")
        val before = files()
        hw.busy = true
        val s = start()
        assertFalse(s.add("b"))
        assertEquals(before, files())
        hw.busy = false
        now += 10_000
        assertTrue(s.load())
        assertEquals(listOf("b", "a"), s.names())
        assertEquals(listOf("b", "a"), start().names())
    }

    @Test fun lostTwiceKeepsBothListsAndTheyComeBack() = runBlocking {
        for (a in listOf("a", "b", "c")) {
            assertTrue(start().add(a))
            hw.allDead()
        }
        assertEquals(2, dir.list()!!.count { it.startsWith("devices.json.unreadable-") })
        assertEquals("SOUNDCTRL-REST1", String(File(dir, "devices.json").readBytes().copyOf(15)))
        hw.dead.clear()
        assertEquals(setOf("a", "b", "c"), start().names().toSet())
        assertEquals(0, dir.list()!!.count { it.startsWith("devices.json.unreadable") })
        assertEquals(3, start().names().size)
    }

    @Test fun theListOfVeryOldVersionsMovesOnlyOnceItIsSealed() = runBlocking {
        old.text = """[{"address":"a","name":"a"}]"""
        hw.busy = true
        val s = start()
        assertEquals(listOf("a"), s.names())
        assertEquals(emptyMap<String, Any>(), files())
        assertTrue(old.text != null)
        hw.busy = false
        now += 10_000
        assertTrue(s.load())
        assertNull(old.text)
        assertEquals(listOf("a"), start().names())
    }

    @Test fun forgettingRemovesEverythingAlsoWhatWasKeptAside() = runBlocking {
        start().add("a")
        hw.allDead()
        start().add("b")
        hw.allDead()
        start().forgetAll()
        assertEquals(emptyList<String>(), dir.list()!!.filter { "devices" in it || "unreadable" in it })
        assertTrue(start().add("c"))
    }

    @Test fun theFirstDeviceIsSavedWithALostKeyAndNoList() = runBlocking {
        start().add("a")
        File(dir, RememberedStore.FILE).delete()
        hw.allDead()
        assertTrue(start().add("b"))
        assertEquals(listOf("b"), start().names())
    }
}
