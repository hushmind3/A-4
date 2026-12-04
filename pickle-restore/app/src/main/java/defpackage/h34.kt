package defpackage

import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
/** Original stream opening and replay preparation, h34.java. */
class h34(@JvmField val b: z24, @JvmField val c: Int, @JvmField val d: k34,
          @JvmField val e: a34, @JvmField val f: Boolean)
    /* native suspend body; no decompiled SDK state-machine superclass */ {
    suspend fun run() {
        val stream = b as a3b
        val value = stream.b(8.0)
        if (c != d.i || b !== d.n) {
            if (!stream.k) {
                stream.k = true
                stream.j?.close(1000, null)
                stream.j?.cancel()
                stream.j = null
            }
            return
        }
        if (value != null) {
            d.f(b, value)
            return Unit
        }
        e.d()?.let { stream.c(it) }
        stream.d = true
        d.v = ""
        val text = d.k
        if (text != null) {
            val format = e.a()!!
            val old = text.b()
            if (text.l == null && old.isNotEmpty()) text.l = x24(old, maxOf(text.f, text.g))
            val anchor = text.c()
            val position = text.c().b.let { it - it % 2 }
            val current = v24(anchor.a, position, anchor.c)
            text.b = format
            text.c = anchor.a
            text.d = ""
            text.e = position
            text.f = position
            text.g = position
            text.j = anchor.c
            text.k = false
            text.h = current
            text.i = current
            stream.c = position
            if (f) d.z.e += maxOf(0, d.h.b() - position).toDouble() / text.a
        }
        d.g()
        if (d.r) {
            d.i(b, e)
            return Unit
        }
        d.e(b)
        d.o?.cancel(null)
        // Original mn.s/case 26: flush every 100ms; keepalive after >3s idle.
        d.o = d.a.launch {
            while (isActive) {
                delay(100L)
                if (!isActive || b !== d.n) break
                if (!d.e(b) && System.nanoTime().toDouble() / 1.0E9 - stream.g > 3.0) {
                    stream.c(e.c()!!)
                    stream.g = System.nanoTime().toDouble() / 1.0E9
                }
            }
        }
        return Unit
    }
}
