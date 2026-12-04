package defpackage

import okio.ByteString.Companion.toByteString
import kotlinx.coroutines.Job
import kotlinx.coroutines.CompletableDeferred
import kotlin.random.Random
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

/**
 * Original k34 streaming dictation controller. d's lost branches recovered
 * from Smali, including held transcript selection and stale-generation rejection.
 * SDK aliases and separately obfuscated callback bodies are not replaced by stubs.
 */
class k34(scope: ye3, @JvmField val b: suspend (String?) -> t14?, @JvmField val c: lx1, @JvmField val d: s53) {
    @JvmField val a: ye3 = scope
    @JvmField val e: (Any?) -> Any? = c34(0, scope)
    @JvmField var f: x14? = null
    @JvmField var g: x14? = null
    @JvmField val h = qda()
    @JvmField var i = 0
    @JvmField var j: e34? = null
    @JvmField var k: y24? = null
    @JvmField var l: h24? = null
    @JvmField var m: a34? = null
    @JvmField var n: z24? = null
    @JvmField var o: Job? = null
    @JvmField var p: Job? = null
    @JvmField val q = o35(A)
    @JvmField var r = false
    @JvmField var s = false
    @JvmField var t = false
    @JvmField var u = false
    @JvmField var v = ""
    @JvmField var w = ""
    @JvmField var x: CompletableDeferred<Unit>? = null
    @JvmField var y: Job? = null
    @JvmField var z = d34(null, 127)

    fun a(samples: ShortArray?, count: Int, rate: Int) {
        val generation = synchronized(h.a) {
            val encoder = h.h
            if (!h.e || h.f || encoder == null) null
            else {
                val bytes = encoder.a(samples, count, rate)
                val remaining = h.d - h.c
                if (bytes.size >= remaining) {
                    val size = maxOf(0, remaining - remaining % 2)
                    h.a(h.c + size)
                    System.arraycopy(bytes, 0, h.b, h.c, size)
                    h.c += size
                    h.f = true
                    h.g
                } else {
                    h.a(h.c + bytes.size)
                    System.arraycopy(bytes, 0, h.b, h.c, bytes.size)
                    h.c += bytes.size
                    null
                }
            }
        }
        if (generation != null) a.launch {
            // Original db case 26: compare buffer generation under its lock.
            if (j != null && generation == synchronized(h.a) { h.g } && !s && !r) {
                s = true
                g?.invoke(v)
            }
        }
    }

    fun b(link: z24) {
        y?.cancel(null)
        val state = k
        val lag = if (state != null) maxOf(0, h.b() - state.f).toDouble() / state.a else 0.0
        // Original ua0 case 3: lag is milliseconds, plus 3000ms idle allowance.
        y = a.launch {
            delay((lag + 3000.0).toLong())
            if (isActive && link === n) {
                val stable = j(link)
                c(m24.FAILED)
                v = "final_idle"
                if (stable) q.a = 0
                h(0.0)
            }
        }
    }

    fun c(outcome: m24) {
        o?.cancel(null)
        o = null
        y?.cancel(null)
        y = null
        val link = n as a3b?
        var opened = false
        var elapsed = 0.0
        if (link != null) {
            opened = link.f > 0.0
            elapsed = if (opened) (System.nanoTime().toDouble() / 1.0E9) - link.f else 0.0
            if (!link.k) {
                link.k = true
                link.j?.close(1000, null)
                link.j?.cancel()
                link.j = null
            }
            n = null
        }
        m = null
        z.c += elapsed * 1000.0
        val grant = l
        if (grant != null) {
            l = null
            if (opened) c.invoke(f34(grant, elapsed, outcome))
        }
    }

    suspend fun d(): l34 = g34(this).finish()

    fun e(link: z24): Boolean {
        val state = k ?: return false
        val stream = link as a3b
        if (!stream.d) return false
        val position = stream.c
        val bytes = synchronized(h.a) {
            if (position >= h.c) byteArrayOf() else h.b.copyOfRange(position, h.c)
        }
        if (bytes.isEmpty()) return false
        val chunkSize = maxOf(2, (state.a * 500.0).toInt())
        var offset = 0
        while (offset < bytes.size) {
            val end = minOf(offset + chunkSize, bytes.size)
            val chunk = bytes.copyOfRange(offset, end)
            val socket = stream.j
            if (socket != null && !stream.k && !socket.send(chunk.toByteString()) && !stream.k) {
                stream.reportSendFailure()
            }
            offset = end
        }
        stream.c += bytes.size
        stream.g = (System.nanoTime().toDouble() / 1.0E9)
        return true
    }

    fun f(link: z24, end: w14) {
        if (link !== n) return
        if (end.c) {
            u = true
            c(m24.COMPLETED)
            x?.complete(Unit)
            x = null
            return
        }
        val stable = j(link)
        c(m24.FAILED)
        v = end.a
        if (end.b) {
            if (stable) q.a = 0
            h(0.0)
            return
        }
        t = true
        x?.complete(Unit)
        x = null
        if (s || r) return
        s = true
        g?.invoke(v)
    }

    fun g() {
        val state = k ?: return
        val text = state.l?.a ?: state.b()
        if (text == w) return
        w = text
        f?.invoke(text)
    }

    fun h(delay: Double) {
        l(o35.b(q, Random.nextDouble() * 0.4 + 0.8, delay, 0.0, 4))
    }

    fun i(link: z24, parser: a34) {
        o?.cancel(null)
        o = null
        e(link)
        val stream = link as a3b
        stream.e = true
        stream.c(parser.b()!!)
        b(link)
    }

    fun k(grant: h24, connection: n24, replay: Boolean) {
        val generation = i
        val parser: a34 = if (grant.b == g24.DEEPGRAM) ho3.a else wf(connection.c)
        val link = e.invoke(connection) as z24
        n = link
        l = grant
        m = parser
        val stream = link as a3b
        stream.h = { message -> acceptStreamMessage(link, parser, message) }
        stream.i = { end -> f(link, end) }
        a.launch { h34(link, generation, this@k34, parser, replay).run() }
    }

    // App-owned b34 case 0 and cd3 case 4.
    private fun acceptStreamMessage(link: z24, parser: a34, message: String) {
        if (link !== n) return
        val events = parser.parse(message)
        val state = k ?: return
        val stream = link as a3b
        if (stream.e) b(link)
        val end = DictationTextEvents.accept(state, events!!, { h.b() }, stream.e)
        g()
        if (end != null) f(link, end)
    }

    fun l(delay: Double) {
        val session = j ?: return
        val generation = i
        p?.cancel(null)
        p = a.launch { i34(delay, generation, this@k34, session).run(this) }
    }

    fun m() {
        i++
        p?.cancel(null)
        p = null
        synchronized(h.a) {
            h.b = byteArrayOf()
            h.c = 0
            h.e = false
            h.f = false
            h.h = null
        }
        k = null
        j = null
        x?.complete(Unit)
        x = null
    }

    suspend fun n(delay: Double) = j34(this).awaitFinal(delay)

    companion object {
        @JvmField val A = listOf(0.5, 1.0, 2.0, 4.0, 8.0)
        @JvmStatic fun j(link: z24): Boolean {
            val stream = link as a3b
            return stream.f > 0.0 && (System.nanoTime().toDouble() / 1.0E9) - stream.f >= 10.0
        }
    }
}
