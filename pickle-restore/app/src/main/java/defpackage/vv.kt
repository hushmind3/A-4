package defpackage

import com.pickle.client.app.auth.b as AttestationController
import com.pickle.client.app.auth.LoginSessionRequestError
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlinx.coroutines.withTimeoutOrNull

/** App-proof discriminator 0 from vv.smali; other merged roles remain in the original corpus. */
class vv(
    @JvmField val f: i20?,
    @JvmField val g: AttestationController?,
    @JvmField val X: b75?,
    @JvmField val c: String?,
    @JvmField val d: String?,
    @JvmField val Y: Long?,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), q75 {
    @JvmField var b: Int = 0
    @JvmField var e: Any? = null

    fun create(scope: Any?, completion: lc3<*>?): lc3<*> = vv(f, g, X, c, d, Y, completion, 0)
    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3?, second as lc3<*>?) as vv).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val owner = g!!
        val clock = owner.f
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        var phase = b
        var challengeResult: Any? = result
        var ticket: fc6? = null
        when (phase) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(result)
                if (f == i20.c || f == i20.d) {
                    b = 1
                    val pending = owner.n
                    if (pending != null) {
                        // Original rv discriminator 0 only awaits the existing Deferred.
                        val awaitPending: suspend ye3.() -> Any? = { pending.await() }
                        val timeout: suspend (Long, suspend ye3.() -> Any?) -> Any? = ::withTimeoutOrNull
                        @Suppress("UNCHECKED_CAST")
                        val waited = (timeout as Function3<Long, suspend ye3.() -> Any?, lc3<Any?>, Any?>)
                            .invoke(5000L, awaitPending, this)
                        if (waited === suspended)
                            return suspended
                    }
                }
            }
            1 -> CoroutineResultAbi.throwOnFailure(result)
            2 -> {
                try { CoroutineResultAbi.throwOnFailure(result) }
                catch (_: LoginSessionRequestError) { return null }
            }
            3 -> {
                ticket = e as fc6?
                try { CoroutineResultAbi.throwOnFailure(result) }
                catch (_: LoginSessionRequestError) { return null }
            }
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
        if (phase < 2) {
            if (!owner.f()) return null
            val publicKey = owner.j ?: return null
            val kind = f!!
            if (kind.b && X == null) return null
            if (kind == i20.f) {
                b = 2
                val challengeCall: suspend () -> String = owner::g
                challengeResult = try { challengeCall.startCoroutineUninterceptedOrReturn(this) }
                catch (_: LoginSessionRequestError) { return null }
                if (challengeResult === suspended) return suspended
                phase = 2
            } else if (kind == i20.e) {
                val suppliedKey = d
                val hasSuppliedKey = suppliedKey != null
                if (suppliedKey != null && suppliedKey != publicKey) {
                    val oldPoint = nxc.c(suppliedKey)
                    if (oldPoint != null) {
                        val newPoint = nxc.c(publicKey)
                        if (newPoint != null && oldPoint != newPoint) return null
                    }
                }
                var current = owner.b()
                if (current == null || (!hasSuppliedKey && current.a.isEmpty())) {
                    if (!hasSuppliedKey) return null
                    current = fc6("", clock.invoke(), 0, publicKey, 0L)
                }
                val requestKey = X?.invoke() as String?
                val nextCounter = maxOf(current.e + 1L,
                    maxOf((clock.invoke() * 1000.0).toLong(), (Y ?: 0L) + 1L))
                val nextTicket = fc6(current.a, current.b, current.c, current.d, nextCounter)
                val nextRecord = j2b.a(owner.l, nextTicket, null, 2)
                if (!owner.i(nextRecord)) owner.l = nextRecord
                val credential = c!!
                val suffix = if (requestKey != null) "\n$requestKey" else ""
                val message = "pickle-app-proof-v1\n${kind.a}\n\n$nextCounter\n$credential$suffix"
                val signature = owner.k(message.toByteArray(Charsets.UTF_8)) ?: return null
                return g20(signature, current.a, nextCounter, null, requestKey, 8)
            } else {
                ticket = owner.b() ?: return null
                if (owner.s) return null
                val now = clock.invoke()
                if (ticket.a.isEmpty() || !(ticket.b + ticket.c.toDouble() > now)) return null
                e = ticket
                b = 3
                val challengeCall: suspend () -> String = owner::g
                challengeResult = try { challengeCall.startCoroutineUninterceptedOrReturn(this) }
                catch (_: LoginSessionRequestError) { return null }
                if (challengeResult === suspended) return suspended
                phase = 3
            }
        }
        val kind = f!!
        if (phase == 2) {
            val challenge = challengeResult as String
            val credential = c!!
            val message = "pickle-app-proof-v1\n${kind.a}\n$challenge\n\n$credential"
            val signature = owner.k(message.toByteArray(Charsets.UTF_8)) ?: return null
            return g20(signature, owner.b()?.a ?: "", null, challenge, null, 20)
        }
        val requestKey = if (kind.b && X != null) X.invoke() as String? else null
        val challenge = challengeResult as String
        val credential = c!!
        val suffix = if (requestKey != null) "\n$requestKey" else ""
        val message = "pickle-app-proof-v1\n${kind.a}\n$challenge\n\n$credential$suffix"
        val signature = owner.k(message.toByteArray(Charsets.UTF_8)) ?: return null
        return g20(signature, ticket!!.a, null, challenge, requestKey, 4)
    }
}
