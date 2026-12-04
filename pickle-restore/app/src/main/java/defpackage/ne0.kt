package defpackage

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioDeviceInfo
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.os.Build
import java.util.LinkedHashSet

/**
 * App-owned call audio coordinator. Source:
 * src/sources/defpackage/ne0.java.
 *
 * Reconstitutes the source's audio focus, route and lifecycle transitions.
 * The dependent c81/zl3/mc0 implementations remain separate restore targets.
 */
class ne0(context: Context, scope: ec3) {
    companion object {
        @JvmField val p: Set<Int> = linkedSetOf(3, 4, 22)
        @JvmField val q: LinkedHashSet<Int> = linkedSetOf(3, 4, 22, 7, 26)
    }

    @JvmField val a: AudioManager =
        requireNotNull(context.getSystemService(AudioManager::class.java))
    @JvmField val b: c81 = c81(scope)
    @JvmField var c: Boolean = false
    @JvmField var d: le0 = le0.a
    @JvmField var e: f71? = null
    @JvmField var f: ke0 = ke0.a
    @JvmField var g: AudioFocusRequest? = null
    @JvmField var h: Boolean = false
    @JvmField var i: Boolean = false
    @JvmField val j: i59 = b.l as i59
    @JvmField val k: v0b = MutableStateFlow<Any?>(false)
    @JvmField val l: i59 = k.asStateFlow()
    @JvmField val m: i59 =
        combine(k, b.m as i59) { focused, available -> (focused as Boolean) && (available as Boolean) }
            .stateIn(scope, SharingStarted.Eagerly, false)
    @JvmField val n: f71 = zl3(this, 9)
    @JvmField val o: mc0 = mc0(this, 1)

    /** Select the focus owner, install/remove audio routes and update mic state. */
    fun a() {
        val next = when {
            !c -> ke0.a
            d == le0.c -> ke0.c
            d == le0.b -> ke0.b
            d == le0.e -> ke0.a
            else -> ke0.d
        }
        if (next == f) return
        f = next

        val requiresFocus = next == ke0.b || next == ke0.d
        if (requiresFocus && g == null) {
            a.mode = 3
            val request = AudioFocusRequest.Builder(2)
                .setAudioAttributes(
                    AudioAttributes.Builder().setUsage(2).setContentType(1).build()
                )
                .setAcceptsDelayedFocusGain(false)
                .setOnAudioFocusChangeListener(je0())
                .build()
            g = request
            a.requestAudioFocus(request)
        }

        if (next != ke0.d && h) {
            h = false
            a.unregisterAudioDeviceCallback(o)
            if (Build.VERSION.SDK_INT >= 31) {
                a.clearCommunicationDevice()
            } else {
                a.isSpeakerphoneOn = false
            }
        }

        if (!requiresFocus) {
            g?.let { focus ->
                a.abandonAudioFocusRequest(focus)
                g = null
                a.mode = 0
            }
        }

        when (next) {
            ke0.a, ke0.b -> {
                b.a()
                b.e = null
                b.d()
            }
            ke0.c -> {
                e?.let { mic ->
                    b.a()
                    if (b.f == null) b.f = (b.j as v0b).value
                    b.e = mic
                    b.f()
                }
            }
            ke0.d -> {
                if (!h) {
                    h = true
                    i = n.m()
                    a.registerAudioDeviceCallback(o, null)
                }
                b.a()
                if (b.f == null) b.f = (b.j as v0b).value
                b.e = n
                b.f()
            }
            else -> throw NoWhenBranchMatchedException()
        }
        k.value = next == ke0.d || (next == ke0.c && e == null)
    }

    /** Device callbacks refresh the source/mute state. */
    fun b() {
        b.g(n, true)
        val speaker = n.m()
        if (f == ke0.d && speaker && !i) {
            b.f = false
            b.b = false
            b.f()
        }
        i = speaker
    }

    /** Communication-device preference (API 31+) from the original Java. */
    fun c(speaker: Boolean): AudioDeviceInfo? {
        if (Build.VERSION.SDK_INT < 31) return null
        val devices = a.availableCommunicationDevices
        if (speaker) return devices.firstOrNull { it.type == 2 }
        return devices.firstOrNull { it.type in p }
            ?: devices.firstOrNull { it.type in q }
            ?: devices.firstOrNull { it.type == 1 }
    }

    /** End the call, drop focus and restore default microphone flags. */
    fun d() {
        if (!c) return
        c = false
        a()
        d = le0.a
        e = null
        b.a()
        b.f = true
        b.b = true
        b.f()
    }
}
