package defpackage

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * Original jq1.java plus the two iq1.java coroutine paths.
 * All state transitions and delays are preserved using official kotlinx.coroutines.
 * Synthetic ye3/b75/v0b/wza are mapped to CoroutineScope/function/StateFlow/Job.
 */
class jq1(
    @JvmField val a: CoroutineScope,
    @JvmField val b: () -> hq1
) {
    @JvmField val c = MutableStateFlow(fq1(false, false, null, false, false))
    @JvmField val d: StateFlow<fq1> = c
    @JvmField var e: eq1? = null
    @JvmField var f: Boolean = false
    @JvmField var g: Job? = null
    @JvmField var h: Job? = null

    fun a(): fq1 = c.value

    /** Original jq1.b: activity replacement followed by minimum-hold reconciliation. */
    fun b(activity: eq1?) {
        c.value = fq1.a(a(), false, false, activity, false, a().e || activity is cq1, 11)
        h?.cancel()
        h = null
        h = a.launch {
            delay((b().b * 1000.0).toLong())
            h = null
            if (e != a().c) b(e)
        }
    }

    /** Original jq1.c and iq1 mode 1: delay appearance and handle ownership changes. */
    fun c(input: gq1) {
        e = input.b
        f = input.c
        val presented = input.a
        if (!presented || (a().a && input.c != a().d)) {
            g?.cancel()
            g = null
            h?.cancel()
            h = null
            c.value = fq1.a(a(), false, false, null, false, false, 14)
        }
        if (!presented) return
        if (a().a) {
            if (h != null || e == a().c) return
            b(e)
            return
        }
        if (g != null) return
        g = a.launch {
            delay((b().a * 1000.0).toLong())
            g = null
            c.value = fq1.a(a(), true, true, null, f, false, 20)
            b(e)
        }
    }
}
