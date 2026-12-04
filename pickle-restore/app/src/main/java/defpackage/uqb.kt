package defpackage

import android.media.AudioAttributes
import android.media.MediaPlayer
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.concurrent.CancellationException
import kotlin.coroutines.resume
import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn

/** Original uqb app voice-sample role 9: A/C/E/V and fac/gac/jac frames.
 * Source: uqb Java and smali/uqb.smali. MediaPlayer remains the Android SDK.
 * Other SDK personalities are kept in src/sources; Jaum mode 6 already has
 * its original app conversion in JaumMotionFrames.kt.
 */
class uqb(@JvmField val c: b10) {
    @JvmField val a = 9
    @JvmField var b = 0
    @JvmField val d = HashMap<String, ByteArray>()
    @JvmField val e = HashMap<String?, Int>()
    @JvmField var f: MediaPlayer? = null

    fun A(voice: String?, completion: lc3<*>?): Any? {
        val frame = if (completion is fac && completion.e and Int.MIN_VALUE != 0) {
            completion.apply { e -= Int.MIN_VALUE }
        } else fac(this, completion)
        var value = frame.c
        val generation: Int
        val index: Int
        when (frame.e) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(value)
                V()
                generation = b
                index = e[voice] ?: 1
                e[voice] = index % 4 + 1
                frame.a = generation
                frame.b = index
                frame.e = 1
                value = E(voice, y10.c.a, index, frame)
                if (value === COROUTINE_SUSPENDED) return value
            }
            1 -> {
                generation = frame.a
                index = frame.b
                CoroutineResultAbi.throwOnFailure(value)
            }
            2 -> {
                generation = frame.a
                index = frame.b
                CoroutineResultAbi.throwOnFailure(value)
            }
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
        if (frame.e == 1) {
            val bytes = value as ByteArray? ?: return false
            if (generation != b) return false
            frame.a = generation
            frame.b = index
            frame.e = 2
            value = C(bytes, frame)
            if (value === COROUTINE_SUSPENDED) return value
        }
        val player = value as MediaPlayer? ?: return false
        if (generation != b) {
            try { player.release() } catch (_: Throwable) {}
            return false
        }
        player.setOnCompletionListener { completed ->
            completed!!.javaClass
            if (f === completed) f = null
            try { completed.release() } catch (_: Throwable) {}
        }
        player.setOnErrorListener { failed, _, _ ->
            failed!!.javaClass
            if (f === failed) f = null
            try { failed.release() } catch (_: Throwable) {}
            true
        }
        player.start()
        f = player
        return true
    }

    fun C(bytes: ByteArray?, completion: lc3<*>?): Any? {
        val frame = if (completion is gac && completion.d and Int.MIN_VALUE != 0) {
            completion.apply { d -= Int.MIN_VALUE }
        } else gac(this, completion)
        var value = frame.b
        val player: MediaPlayer
        if (frame.d == 0) {
            CoroutineResultAbi.throwOnFailure(value)
            player = MediaPlayer()
            try {
                player.setAudioAttributes(AudioAttributes.Builder().setUsage(1).setContentType(1).build())
                player.setDataSource(q4c(bytes!!))
                frame.a = player
                frame.d = 1
                val prepare: suspend () -> Boolean = {
                    suspendCancellableCoroutine { waiting ->
                        player.setOnPreparedListener { if (waiting.isActive) waiting.resume(true) }
                        player.setOnErrorListener { _, _, _ ->
                            waiting.resume(false)
                            true
                        }
                        player.prepareAsync()
                    }
                }
                value = prepare.startCoroutineUninterceptedOrReturn(frame)
                if (value === COROUTINE_SUSPENDED) return value
            } catch (error: CancellationException) {
                try { player.release() } catch (_: Throwable) {}
                throw error
            } catch (_: Exception) {
                try { player.release() } catch (_: Throwable) {}
                return null
            }
        } else {
            if (frame.d != 1) throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            player = frame.a!!
        }
        try {
            CoroutineResultAbi.throwOnFailure(value)
            if (value as Boolean) return player
        } catch (error: CancellationException) {
            try { player.release() } catch (_: Throwable) {}
            throw error
        } catch (_: Exception) {
        }
        try { player.release() } catch (_: Throwable) {}
        return null
    }

    fun E(voice: String?, locale: String?, index: Int, completion: lc3<*>?): Any? {
        val frame = if (completion is jac && completion.d and Int.MIN_VALUE != 0) {
            completion.apply { d -= Int.MIN_VALUE }
        } else jac(this, completion)
        var value = frame.b
        val key: String
        when (frame.d) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(value)
                key = "$voice/$locale/$index"
                d[key]?.let { return it }
                try {
                    frame.a = key
                    frame.d = 1
                    value = c.invoke(voice, locale, index, frame)
                    if (value === COROUTINE_SUSPENDED) return value
                } catch (error: CancellationException) {
                    throw error
                } catch (_: Exception) { return null }
            }
            1 -> key = frame.a!!
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
        val bytes = try {
            CoroutineResultAbi.throwOnFailure(value)
            value as ByteArray?
        } catch (error: CancellationException) { throw error }
          catch (_: Exception) { null }
        if (bytes == null) return null
        d[key] = bytes
        return bytes
    }

    fun V() {
        b++
        val player = f ?: return
        f = null
        try { player.stop() } catch (_: Throwable) {}
        try { player.release() } catch (_: Throwable) {}
    }
}

class fac(@JvmField val d: uqb, completion: lc3<*>?) : mc3(completion) {
    @JvmField var a = 0
    @JvmField var b = 0
    @JvmField var c: Any? = null
    @JvmField var e = 0
    override fun invokeSuspend(result: Any?): Any? { c = result; e = e or Int.MIN_VALUE; return d.A(null, this) }
}
class gac(@JvmField val c: uqb, completion: lc3<*>?) : mc3(completion) {
    @JvmField var a: MediaPlayer? = null
    @JvmField var b: Any? = null
    @JvmField var d = 0
    override fun invokeSuspend(result: Any?): Any? { b = result; d = d or Int.MIN_VALUE; return c.C(null, this) }
}
class jac(@JvmField val c: uqb, completion: lc3<*>?) : mc3(completion) {
    @JvmField var a: String? = null
    @JvmField var b: Any? = null
    @JvmField var d = 0
    override fun invokeSuspend(result: Any?): Any? { b = result; d = d or Int.MIN_VALUE; return c.E(null, null, 0, this) }
}
