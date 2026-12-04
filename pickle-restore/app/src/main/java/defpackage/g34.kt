package defpackage

/** Original k34.d / g34 continuation, checked against k34.smali. */
class g34(@JvmField val d: k34) {
    suspend fun finish(): l34 = with(d) {
        if (j == null || r) return l34.c
        val generation = i
        r = true
        synchronized(h.a) { h.e = false }
        val start = System.nanoTime().toDouble() / 1.0E9
        val transcript = k
        val lag = if (transcript != null) {
            val pos = transcript.c().b
            maxOf(0, h.b() - (pos - transcript.c().b % 2)).toDouble() / transcript.a
        } else 0.0
        val link = n
        if (link != null) {
            val parser = m
            if ((link as a3b).d && parser != null) i(link, parser)
        } else if (!t) l(0.0)
        if (!t) {
            n(lag / 1000.0 + 15.0)
            if (generation != i) return l34.c
        }
        z.f = (System.nanoTime().toDouble() / 1.0E9 - start) * 1000.0
        val state = k
        val text = state?.l?.a ?: state?.b() ?: ""
        val result = l34(text, u)
        c(if (u) m24.COMPLETED else m24.FAILED)
        if (u) z.b = "completed"
        else {
            z.b = "failed"
            z.g = v.ifEmpty { "final_wait" }
        }
        m()
        result
    }
}
