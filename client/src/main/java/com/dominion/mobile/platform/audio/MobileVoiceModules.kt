package com.dominion.mobile.platform.audio

import android.content.Context
import com.dominion.mobile.data.WaveAudio
import com.dominion.mobile.data.remote.CloudAccountRepository
import com.dominion.mobile.data.remote.CloudVoiceCapabilities
import java.util.concurrent.atomic.AtomicBoolean

/** Trusted app-composed local recognition. Implementations must not use network STT.
 * Throw DeviceRecognitionUnavailable only before a user's utterance was consumed. */
interface DeviceRecognitionModule {
    fun available(context: Context): Boolean
    suspend fun listen(context: Context, language: String, onPartial: (String) -> Unit): String
    /** Optional manual endpoint; fail before capturing if the adapter cannot stop. */
    suspend fun listenUntil(context:Context,language:String,stop:AtomicBoolean,onPartial:(String)->Unit):String =
        throw DeviceRecognitionUnavailable()
}

/** A local synthesis session owns its resources; close must be idempotent. */
interface VoicePlaybackSession {
    suspend fun speak(text: String, stop: AtomicBoolean, communication: Boolean): Boolean
    suspend fun speakListening(context: Context, text: String, stop: AtomicBoolean): ByteArray?
    fun close()
}

interface DeviceSynthesisModule {
    suspend fun availability(context: Context): DeviceSpeechAvailability
    suspend fun open(context: Context, language: String): VoicePlaybackSession?
}

/** Hosted implementation returns bounded text or encoded MP3, never a task receipt. */
interface HostedVoiceModule {
    suspend fun capabilities(): CloudVoiceCapabilities
    suspend fun transcribe(wav: ByteArray, language: String): String
    suspend fun synthesize(text: String, language: String): ByteArray
}

/** Replacements are selected at AppContainer construction, not by model output. */
class MobileVoiceModules(
    val recognition: DeviceRecognitionModule = DeviceRecognition,
    val synthesis: DeviceSynthesisModule = DeviceSpeech,
    private val hosted: HostedVoiceModule? = null
) {
    internal fun bindHosted(cloud: CloudAccountRepository): HostedVoiceModule {
        val provider = hosted ?: object : HostedVoiceModule {
            override suspend fun capabilities() = cloud.mobileVoiceCapabilities()
            override suspend fun transcribe(wav: ByteArray, language: String) = cloud.transcribeForMobile(wav, language)
            override suspend fun synthesize(text: String, language: String) = cloud.speakForMobile(text, language)
        }
        return CheckedHostedVoice(provider, cloud::savedAccountId)
    }
}

/** Host-owned input/output limits and account boundary survive provider changes.
 * Capabilities can refresh login as before; actual media requires a verified account. */
internal class CheckedHostedVoice(
    private val provider: HostedVoiceModule,
    private val accountId: () -> String?
) : HostedVoiceModule {
    override suspend fun capabilities(): CloudVoiceCapabilities = provider.capabilities()

    private suspend fun <T> scoped(action: suspend () -> T): T {
        val account = requireNotNull(accountId()) { "DOMINION Cloud login required" }
        return action().also { check(accountId() == account) { "Account changed during voice request" } }
    }

    override suspend fun transcribe(wav: ByteArray, language: String): String {
        require(WaveAudio.isWave(wav) && wav.size in 8044..640044)
        require(language in setOf("ko", "en"))
        return scoped { provider.transcribe(wav, language) }.trim()
            .also { require(it.isNotBlank() && it.length <= 5000) }
    }

    override suspend fun synthesize(text: String, language: String): ByteArray {
        require(text.isNotBlank() && text.length <= 700 && language in setOf("ko", "en"))
        return scoped { provider.synthesize(text, language) }
            .also { require(it.size in 64..3000000) }
    }
}
