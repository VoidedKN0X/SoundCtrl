package com.vknxworks.soundctrl.device

import com.vknxworks.soundctrl.proto.Control
import com.vknxworks.soundctrl.proto.Kind
import com.vknxworks.soundctrl.proto.NoiseMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class NoiseCycleTest {
    @Test fun threeModesRoundAndRound() {
        assertEquals(NoiseMode.ANC, NoiseCycle.next(null, false))
        assertEquals(NoiseMode.ANC, NoiseCycle.next(NoiseMode.OFF, false))
        assertEquals(NoiseMode.AMBIENT, NoiseCycle.next(NoiseMode.ANC, false))
        assertEquals(NoiseMode.TALKTHRU, NoiseCycle.next(NoiseMode.AMBIENT, false))
        assertEquals(NoiseMode.ANC, NoiseCycle.next(NoiseMode.TALKTHRU, false))
    }

    @Test fun olderHeadphonesOnlyOnAndOff() {
        assertEquals(NoiseMode.ANC, NoiseCycle.next(null, true))
        assertEquals(NoiseMode.OFF, NoiseCycle.next(NoiseMode.ANC, true))
    }

    @Test fun neverForModelsThatNeedConfirming() {
        val s = DeviceState("00:11:22:33:44:55")
        assertFalse(NoiseCycle.supported(s.copy(control = Control.HP_AIROHA)))
        assertFalse(NoiseCycle.supported(s.copy(control = Control.SPEAKER_P4)))
        assertFalse(NoiseCycle.supported(s.copy(control = Control.HP_P4)))
        assertTrue(NoiseCycle.supported(s.copy(control = Control.HP_P4, noise = NoiseMode.OFF)))
    }

    @Test fun lastHeadphonesNotTheSpeaker() {
        val kinds = mapOf<String?, Kind>("a" to Kind.SPEAKER, "b" to Kind.EARBUDS)
        val list = listOf(Remembered("1", "Speaker", "a"), Remembered("2", "Unknown", null), Remembered("3", "Buds", "b"))
        assertEquals("3", NoiseCycle.pick(list) { kinds[it] }?.address)
        assertNull(NoiseCycle.pick(list.take(2)) { kinds[it] })
    }
}
