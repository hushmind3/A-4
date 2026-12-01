package com.dominion.mobile.platform.audio

import com.dominion.mobile.data.WaveAudio
import com.dominion.mobile.data.remote.CloudVoiceCapabilities
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class MobileVoiceModulesTest {
    private class Replacement : HostedVoiceModule {
        var calls = 0
        var transcript = " 한국어 "
        var audio = ByteArray(64)
        var onCall: () -> Unit = {}
        override suspend fun capabilities() = CloudVoiceCapabilities(stt=true, tts_ko=true)
        override suspend fun transcribe(wav: ByteArray, language: String): String {
            calls++; onCall(); return transcript
        }
        override suspend fun synthesize(text: String, language: String): ByteArray {
            calls++; onCall(); return audio
        }
    }
    private val wav = WaveAudio.mono16(ShortArray(4000))

    @Test fun replacementUsesSameHostContract() = runBlocking {
        val replacement = Replacement()
        val voice = CheckedHostedVoice(replacement) { "account" }
        assertTrue(voice.capabilities().stt)
        assertEquals("한국어",voice.transcribe(wav,"ko"))
        assertEquals(64,voice.synthesize("안녕하세요","ko").size)
        assertEquals(2,replacement.calls)
    }

    @Test fun invalidInputAndMissingAccountNeverReachProvider() = runBlocking {
        val replacement = Replacement()
        var account: String? = "account"
        val voice = CheckedHostedVoice(replacement) { account }
        assertTrue(runCatching { voice.transcribe(ByteArray(8044),"ko") }.isFailure)
        assertTrue(runCatching { voice.synthesize("test","xx") }.isFailure)
        assertTrue(runCatching { voice.synthesize("x".repeat(701),"ko") }.isFailure)
        account = null
        assertTrue(runCatching { voice.transcribe(wav,"ko") }.isFailure)
        assertEquals(0,replacement.calls)
    }

    @Test fun invalidResultAndAccountChangeAreRejected() = runBlocking {
        val replacement = Replacement()
        var account = "a"
        val voice = CheckedHostedVoice(replacement) { account }
        replacement.transcript = " "
        assertTrue(runCatching { voice.transcribe(wav,"ko") }.isFailure)
        replacement.audio = ByteArray(63)
        assertTrue(runCatching { voice.synthesize("test","en") }.isFailure)
        replacement.audio = ByteArray(64)
        replacement.onCall = { account = "b" }
        assertTrue(runCatching { voice.synthesize("test","en") }.isFailure)
    }
}
