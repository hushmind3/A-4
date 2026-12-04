package defpackage

import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

/**
 * Original fz1.java four executable coroutine branches.
 * Direct Kotlin suspend implementation replaces the non-compiling obfuscated
 * h9b/ye3/lc3/k1f dispatch while retaining all state transitions and delays.
 */
class fz1(@JvmField val d: gz1, @JvmField val a: Int) {
    suspend operator fun invoke() {
        when (a) {
            0 -> {
                delay(1000L)
                if (currentCoroutineContext().isActive) d.d()
            }
            1 -> {
                d.e(15.0)
                if (currentCoroutineContext().isActive) {
                    d.h = null
                    d.f()
                }
            }
            2 -> {
                d.e(15.0)
                if (currentCoroutineContext().isActive) {
                    d.t = null
                    if (d.g().o == null) {
                        d.m = false
                        d.q.clear()
                        d.r()
                        d.e()
                    }
                }
            }
            else -> {
                delay(1000L)
                if (currentCoroutineContext().isActive) d.e()
            }
        }
    }
}
