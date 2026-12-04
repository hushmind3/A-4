package defpackage

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

/** Original i34.invokeSuspend, recovered from apktool/smali_classes2/i34.smali. */
class i34(@JvmField val c: Double, @JvmField val d: Int, @JvmField val e: k34,
          @JvmField val f: e34) {
    suspend fun run(scope: CoroutineScope) {
        if (c > 0.0) delay((c * 1000.0).toLong())
        if (!scope.isActive || d != e.i || e.n != null) return
        if (!(e.d.invoke() as Boolean)) return
        val grantResult = e.b(f.b)
        if (!scope.isActive || d != e.i || e.n != null) return Unit
        when {
            grantResult is q14 -> {
                val grant = grantResult.a!!
                val connection = if (grant.b != g24.NATIVE && grant.e == f.a) grant.f else null
                if (connection == null) {
                    e.v = "regrant_native"
                    e.h(0.0)
                } else {
                    e.z.d++
                    e.k(grant, connection, true)
                }
            }
            grantResult == p14.a -> {
                e.v = "credits_exhausted"
                terminal()
            }
            grantResult is s14 -> {
                e.v = grantResult.a
                terminal()
            }
            grantResult is r14 -> {
                e.v = "regrant_unavailable"
                if (grantResult.a) e.h(grantResult.b) else terminal()
            }
            else -> throw NoWhenBranchMatchedException()
        }
        return Unit
    }
    private fun terminal() {
        e.t = true
        e.x?.complete(Unit)
        e.x = null
        if (!e.s && !e.r) {
            e.s = true
            e.g?.invoke(e.v)
        }
    }
}
