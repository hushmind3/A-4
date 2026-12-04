package defpackage

import android.util.Log
import com.pickle.client.app.auth.b as AttestationController
import java.util.Locale
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlinx.coroutines.withTimeoutOrNull

// Both app enrollment branches from sv.java, corrected against sv.smali.
class sv(@JvmField val c: AttestationController?, completion: lc3<*>?, @JvmField val a: Int) :
    h9b(2, completion), q75 {
    @JvmField var b: Int = 0
    fun create(scope: Any?, completion: lc3<*>?): lc3<*> = sv(c, completion, if (a == 0) 0 else 1)
    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3?, second as lc3<*>?) as sv).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        var response = result
        if (a == 0) {
            when (b) {
                0 -> {
                    CoroutineResultAbi.throwOnFailure(result)
                    val owner = c!!
                    owner.s = false
                    if (owner.n == null) {
                        val cached = owner.d()
                        if (cached != null) return cached
                        if (owner.f() && owner.e(3600.0)) return u10.c
                    }
                    var pending = owner.n
                    if (pending == null) {
                        pending = qce.a(owner.i, null, null, sv(owner, null, 1), 3)
                        owner.n = pending
                    }
                    b = 1
                    response = if (pending == null) null else {
                        val selected = pending
                        // Original rv body: selected.await(), with the original 10-second bound.
                        val awaitPending: suspend ye3.() -> Any? = { selected.await() }
                        val timeout: suspend (Long, suspend ye3.() -> Any?) -> Any? = ::withTimeoutOrNull
                        @Suppress("UNCHECKED_CAST")
                        (timeout as Function3<Long, suspend ye3.() -> Any?, lc3<Any?>, Any?>)
                            .invoke(10000L, awaitPending, this)
                    }
                    if (response === suspended) return suspended
                }
                1 -> CoroutineResultAbi.throwOnFailure(result)
                else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            return response as u10? ?: u10.d
        }
        if (b != 0 && b != 1) throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        if (b == 0) CoroutineResultAbi.throwOnFailure(result)
        try {
            val owner = c!!
            val status: u10?
            if (b == 0 && owner.b.b == null) {
                status = u10.b
            } else {
                if (b == 0) {
                    owner.r = false
                    b = 1
                    val enroll: suspend () -> u10 = owner::a
                    response = enroll.startCoroutineUninterceptedOrReturn(this)
                    if (response === suspended) return suspended
                } else CoroutineResultAbi.throwOnFailure(result)
                status = response as u10?
                owner.p = if (status == u10.a) 0 else owner.p + 1
                owner.o = if (owner.r) null else Pair(status, owner.g.invoke())
            }
            Log.i("AppAttestationController", "app_key_enrollment outcome=" + status!!.name.lowercase(Locale.ROOT))
            owner.n = null
            return status
        } catch (failure: Throwable) {
            c!!.n = null
            throw failure
        }
    }
}
