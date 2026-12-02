package com.dominion.mobile.platform.audio

import android.content.Context
import android.view.View
import com.dominion.mobile.data.remote.CallTokenResponse
import com.twilio.audioswitch.AudioDevice
import io.livekit.android.LiveKit
import io.livekit.android.events.RoomEvent
import io.livekit.android.renderer.TextureViewRenderer
import io.livekit.android.room.Room
import io.livekit.android.room.track.Track
import io.livekit.android.room.track.VideoTrack
import io.livekit.android.room.track.AudioTrack
import io.livekit.android.room.track.LocalAudioTrack
import io.livekit.android.room.track.RemoteAudioTrack
import livekit.org.webrtc.AudioTrackSink
import java.nio.ByteBuffer
import io.livekit.android.room.track.screencapture.ScreenCaptureParams
import kotlinx.coroutines.flow.mapNotNull
import java.util.IdentityHashMap

/** All SDK media and rendering types terminate at this adapter. */
object LiveKitMediaFactory : CallMediaFactory {
    override fun create(context: Context): CallMediaSession =
        LiveKitMediaSession(LiveKit.create(context.applicationContext))
}

internal class LiveKitMediaSession(private val room: Room) : CallMediaSession {
    private var closed = false
    private val handles = IdentityHashMap<VideoTrack, LiveKitVideoTrack>()
    private val audioHandles = IdentityHashMap<AudioTrack, LiveKitAudioTrack>()
    override val events = room.events.events.mapNotNull { event ->
        when (event) {
            is RoomEvent.Reconnecting -> CallMediaEvent.Reconnecting
            is RoomEvent.Reconnected -> CallMediaEvent.Reconnected
            is RoomEvent.ParticipantConnected,
            is RoomEvent.ParticipantDisconnected -> CallMediaEvent.PeersChanged
            is RoomEvent.Disconnected, is RoomEvent.FailedToConnect -> CallMediaEvent.Closed
            is RoomEvent.DataReceived -> CallMediaEvent.Data(event.participant?.identity?.value, event.data, event.topic)
            else -> null
        }
    }
    override val peerIdentities get() = room.remoteParticipants.values.map { it.identity?.value.orEmpty() }
    override val localParticipantSid get() = room.localParticipant.sid.value.takeIf { it.isNotBlank() }
    override fun participantSid(identity: String): String? = room.remoteParticipants.values
        .singleOrNull { it.identity?.value == identity }?.sid?.value?.takeIf { it.isNotBlank() }
    override fun registerRpc(method: String, handler: suspend (String, String) -> String): Boolean {
        check(!closed)
        room.localParticipant.registerRpcMethod(method) { data -> handler(data.callerIdentity.value, data.payload) }
        return true
    }
    override val cameraEnabled get() = room.localParticipant.isCameraEnabled
    override val screenPublished get() = room.localParticipant.getTrackPublication(Track.Source.SCREEN_SHARE)
        ?.let { !it.muted && it.track is VideoTrack } == true

    override suspend fun connect(credentials: CallTokenResponse) {
        check(!closed)
        room.connect(credentials.url, credentials.token)
    }
    override suspend fun publishAgentData(identity:String,data:ByteArray):Boolean {
        val peer=room.remoteParticipants.values.singleOrNull()?:return false
        val target=peer.identity?.takeIf{it.value==identity}?:return false
        return room.localParticipant.publishData(data,topic="dominion",identities=listOf(target)).isSuccess
    }
    override suspend fun setMicrophoneEnabled(enable: Boolean) = room.localParticipant.setMicrophoneEnabled(enable)
    override suspend fun setCameraEnabled(enable: Boolean) = room.localParticipant.setCameraEnabled(enable)
    override suspend fun setScreenShareEnabled(enable: Boolean, request: MediaScreenRequest?): Boolean {
        val params = if (enable) requireNotNull(request).let {
            ScreenCaptureParams(it.permissionData, notificationId = it.notificationId,
                notification = it.notification, onStop = it.onStop)
        } else null
        return room.localParticipant.setScreenShareEnabled(enable, params)
    }

    override fun selectSpeaker(enable: Boolean): Boolean {
        val handler = room.audioSwitchHandler ?: return false
        val target = handler.availableAudioDevices.firstOrNull {
            if (enable) it is AudioDevice.Speakerphone else it is AudioDevice.Earpiece
        } ?: if (!enable) handler.availableAudioDevices.firstOrNull { it !is AudioDevice.Speakerphone } else null
        if (target == null) return false
        handler.selectDevice(target)
        return true
    }

    override fun snapshot(): CallMediaSnapshot {
        val local = room.localParticipant.getTrackPublication(Track.Source.CAMERA)
            ?.takeUnless { it.muted }?.track as? VideoTrack
        val localScreen = room.localParticipant.getTrackPublication(Track.Source.SCREEN_SHARE)
            ?.takeUnless { it.muted }?.track as? VideoTrack
        val remote = room.remoteParticipants.values.asSequence().mapNotNull {
            it.getTrackPublication(Track.Source.CAMERA)?.takeUnless { p -> p.muted }?.track as? VideoTrack
        }.firstOrNull()
        val remoteScreen = room.remoteParticipants.values.asSequence().mapNotNull {
            it.getTrackPublication(Track.Source.SCREEN_SHARE)?.takeUnless { p -> p.muted }?.track as? VideoTrack
        }.firstOrNull()
        val active = listOfNotNull(local, localScreen, remote, remoteScreen)
        handles.keys.removeAll { track -> active.none { it === track } }
        fun handle(track: VideoTrack?, localTrack: Boolean): MediaVideoTrack? =
            track?.let { handles.getOrPut(it) { LiveKitVideoTrack(room, it, localTrack) } }
        val microphone=room.localParticipant.getTrackPublication(Track.Source.MICROPHONE)
            ?.takeUnless{it.muted}?.track as? LocalAudioTrack
        val peers=room.remoteParticipants.values.mapNotNull{peer->
            val track=peer.getTrackPublication(Track.Source.MICROPHONE)
                ?.takeUnless{it.muted}?.track as? RemoteAudioTrack ?: return@mapNotNull null
            val identity=peer.identity?.value?.takeIf{it.isNotBlank()} ?: return@mapNotNull null
            Triple(identity,peer.name.orEmpty(),track)
        }
        val activeAudio=listOfNotNull(microphone)+peers.map{it.third}
        audioHandles.keys.removeAll{track->activeAudio.none{it===track}}
        fun audioHandle(track:AudioTrack)=audioHandles.getOrPut(track){LiveKitAudioTrack(track)}
        val remoteLevel = (room.remoteParticipants.values.maxOfOrNull { it.audioLevel } ?: 0f).coerceIn(0f, 1f)
        return CallMediaSnapshot(room.remoteParticipants.size, handle(local, true), handle(remote, false),
            handle(localScreen, true), handle(remoteScreen, false),
            maxOf(room.localParticipant.audioLevel, remoteLevel).coerceIn(0f, 1f), remoteLevel,
            room.audioSwitchHandler?.selectedAudioDevice is AudioDevice.Speakerphone,
            room.localParticipant.isMicrophoneEnabled,microphone?.let(::audioHandle),
            peers.map{MediaPeerAudio(it.first,it.second,audioHandle(it.third))})
    }

    override fun close() {
        if (closed) return
        closed = true
        handles.clear()
        audioHandles.clear()
        try { room.disconnect() } finally { room.release() }
    }
}

private class LiveKitVideoTrack(private val room: Room, private val track: VideoTrack,
    private val local: Boolean) : MediaVideoTrack {
    override fun createRenderer(context: Context): MediaRenderer {
        val renderer = TextureViewRenderer(context).also { room.initVideoRenderer(it) }
        return object : MediaRenderer {
            private var attached = false
            private var closed = false
            override val view: View get() = renderer
            override fun attach() {
                check(!closed)
                if (!attached) { track.addRenderer(renderer); attached = true }
            }
            override fun close() {
                if (closed) return
                closed = true
                try { if (attached) track.removeRenderer(renderer) } finally { renderer.release() }
            }
        }
    }
    override suspend fun captureJpeg(): ByteArray {
        check(local) { "Only local tracks can be captured" }
        return CallFrameCapture.capture(track)
    }
}

private class LiveKitAudioTrack(private val track:AudioTrack):MediaAudioTrack {
    override fun subscribe(sink:MediaPcmSink):AutoCloseable {
        val bridge=object:AudioTrackSink {
            override fun onData(audioData:ByteBuffer?,bitsPerSample:Int,sampleRate:Int,
                numberOfChannels:Int,numberOfFrames:Int,absoluteCaptureTimestampMs:Long) {
                sink.onData(audioData,bitsPerSample,sampleRate,numberOfChannels,numberOfFrames)
            }
        }
        track.addSink(bridge)
        return AutoCloseable{track.removeSink(bridge)}
    }
}
