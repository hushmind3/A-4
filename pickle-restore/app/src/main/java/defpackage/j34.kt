package defpackage

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.withTimeoutOrNull

/** Original k34.n / j34 continuation and p91 case 3. */
class j34(@JvmField val c: k34) {
    suspend fun awaitFinal(delay: Double) {
        val pending = CompletableDeferred<Unit>()
        c.x = pending
        withTimeoutOrNull((delay * 1000.0).toLong()) { pending.await() }
        if (c.x === pending) c.x = null
    }
}
