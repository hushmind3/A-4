package com.dominion.mobile.platform.audio

import android.app.Notification
import android.content.Context
import android.content.Intent
import android.view.View
import com.dominion.mobile.data.remote.CallTokenResponse
import kotlinx.coroutines.flow.Flow
import java.nio.ByteBuffer

/** Transport-independent events. The foreground host owns all authorization. */
sealed interface CallMediaEvent {
    data object Reconnecting : CallMediaEvent
    data object Reconnected : CallMediaEvent
    data object PeersChanged : CallMediaEvent
    data object Closed : CallMediaEvent
    data class Data(val senderIdentity: String?, val data: ByteArray, val topic: String? = null) : CallMediaEvent
}

data class MediaScreenRequest(val permissionData: Intent, val notificationId: Int,
    val notification: Notification, val onStop: () -> Unit)

interface MediaRenderer {
    val view: View
    fun attach()
    fun close()
}

/** Stable reference while the same track is published. Only local tracks can capture. */
interface MediaVideoTrack {
    fun createRenderer(context: Context): MediaRenderer
    suspend fun captureJpeg(): ByteArray
}

/** PCM subscription owns a single sink; close must detach it. */
fun interface MediaPcmSink {
    fun onData(data:ByteBuffer?, bitsPerSample:Int, sampleRate:Int, channels:Int, frames:Int)
}
interface MediaAudioTrack {
    fun subscribe(sink:MediaPcmSink):AutoCloseable
}
data class MediaPeerAudio(val identity:String,val name:String,val track:MediaAudioTrack)

data class CallMediaSnapshot(
    val peerCount: Int = 0,
    val localVideo: MediaVideoTrack? = null,
    val remoteVideo: MediaVideoTrack? = null,
    val localScreen: MediaVideoTrack? = null,
    val remoteScreen: MediaVideoTrack? = null,
    val audioLevel: Float = 0f,
    val remoteAudioLevel: Float = 0f,
    val speaker: Boolean = false,
    val microphoneEnabled:Boolean?=null,
    val localAudio:MediaAudioTrack?=null,
    val remoteAudio:List<MediaPeerAudio> = emptyList()
)

/** Implementations must not publish mic/camera/screen in connect().
 * Participant identities must be authenticated by the media server. The host
 * grants publication only after session, participant and device permission checks. */
interface CallMediaSession {
    val events: Flow<CallMediaEvent>
    val peerIdentities: List<String>
    val localParticipantSid: String? get() = null
    fun participantSid(identity: String): String? = null
    fun registerRpc(method: String, handler: suspend (caller: String, payload: String) -> String): Boolean = false
    val cameraEnabled: Boolean
    val screenPublished: Boolean
    suspend fun connect(credentials: CallTokenResponse)
    suspend fun publishAgentData(identity:String,data:ByteArray):Boolean = false
    suspend fun setMicrophoneEnabled(enable: Boolean): Boolean
    suspend fun setCameraEnabled(enable: Boolean): Boolean
    suspend fun setScreenShareEnabled(enable: Boolean, request: MediaScreenRequest?): Boolean
    fun selectSpeaker(enable: Boolean): Boolean
    fun snapshot(): CallMediaSnapshot
    /** Stop publication and release resources; idempotent. */
    fun close()
}

fun interface CallMediaFactory {
    fun create(context: Context): CallMediaSession
}
