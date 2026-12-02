package com.dominion.mobile.platform.audio

import android.content.Context
import com.dominion.mobile.data.WaveAudio
import com.dominion.mobile.data.remote.CloudAccountRepository
import com.dominion.mobile.data.remote.CloudVoiceCapabilities
import com.dominion.mobile.data.remote.DictationGrant
import com.dominion.mobile.data.remote.DictationSessionModule
import java.util.concurrent.atomic.AtomicBoolean

/** Native dictation provider; the selected OS recognition service may use its
 * own hosted recognition. It is separate from a bidirectional LiveKit call. */
interface DictationRecognitionModule {
    fun available(context: Context): Boolean
    suspend fun listenUntil(context:Context,language:String,stop:AtomicBoolean,onPartial:(String)->Unit):String
}

/** Trusted app-composed local recognition. Implementations must not use network STT.
 * Throw DeviceRecognitionUnavailable only before a user's utterance was consumed. */
interface DeviceRecognitionModule : DictationRecognitionModule {
    override fun available(context: Context): Boolean
    suspend fun listen(context: Context, language: String, onPartial: (String) -> Unit): String
    /** Optional manual endpoint; fail before capturing if the adapter cannot stop. */
    override suspend fun listenUntil(context:Context,language:String,stop:AtomicBoolean,onPartial:(String)->Unit):String =
        throw DeviceRecognitionUnavailable()
}

/** A local synthesis session owns its resources; close must be idempotent. */
interface VoicePlaybackSession {
    suspend fun speak(text: String, stop: AtomicBoolean, communication: Boolean): Boolean
    suspend fun speakListening(context: Context, text: String, stop: AtomicBoolean): ByteArray?
    /** A replacement that cannot stop capture independently must use ordinary
     * playback. Microphone mute must never mute the assistant's output. */
    suspend fun speakListening(context:Context,text:String,stop:AtomicBoolean,microphoneStop:AtomicBoolean):ByteArray? {
        speak(text,stop,communication=true)
        return null
    }
    fun close()
}

interface DeviceSynthesisModule {
    suspend fun availability(context: Context): DeviceSpeechAvailability
    suspend fun open(context: Context, language: String): VoicePlaybackSession?
    suspend fun open(context: Context, language: String, tone:com.dominion.mobile.data.model.VoiceTone):VoicePlaybackSession? =
        open(context,language)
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
    private val hosted: HostedVoiceModule? = null,
    val dictation: DictationRecognitionModule = SystemDictationRecognition,
    private val dictationSessions: DictationSessionModule? = null,
    private val streamingDictation: StreamingDictationModule = CloudStreamingDictation
) {
    internal fun bindDictation(cloud:CloudAccountRepository):DictationInputModule {
        val provider=dictationSessions?:object:DictationSessionModule{
            override suspend fun begin(language:String,nativeAvailable:Boolean)=cloud.beginDictation(language,nativeAvailable)
            override suspend fun finish(grant:DictationGrant,seconds:Double,outcome:String){cloud.finishDictation(grant,seconds,outcome)}
        }
        val checked=object:DictationSessionModule{
            private var owner:String?=null
            override suspend fun begin(language:String,nativeAvailable:Boolean):DictationGrant{
                val account=requireNotNull(cloud.savedAccountId())
                return provider.begin(language,nativeAvailable).checked().also{
                    check(cloud.savedAccountId()==account);owner=account
                }
            }
            override suspend fun finish(grant:DictationGrant,seconds:Double,outcome:String){
                if(owner!=null&&cloud.savedAccountId()==owner)provider.finish(grant,seconds,outcome)
            }
        }
        return SessionDictationInput(checked,dictation,streamingDictation)
    }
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
