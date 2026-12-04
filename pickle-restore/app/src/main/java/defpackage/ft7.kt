package defpackage

import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn

/**
 * Original src/sources/defpackage/ft7.java, app-facing case 14 only.
 *
 * o10 constructs ft7(application, 14) and MainActivity only reads/clears c.
 * The case-14 constructor is the synthetic (Object, int) constructor; the
 * splash/theme setup performed later by ft7.u(kz6, jz6) is not reached by the
 * restored o10 subset and depends on unrestored kz6/jz6 types.
 */
class ft7 {
    @JvmField
    val a: Int

    @JvmField
    var b: Any? = null

    @JvmField
    var c: Any? = null

    @JvmField
    var d: Any? = null

    @JvmField
    var e: Any? = null

    /** Original ft7.java synthetic constructor (Object, int). */
    constructor(obj: Any?, i: Int) {
        a = i
        b = obj
    }

    /** Original ft7.o: choose a call endpoint and report whether it is l61. */
    fun o(z: Boolean, continuation: lc3<*>?): Any? {
        val frame = if (continuation is sfb) {
            val i = continuation.c
            if (i and Int.MIN_VALUE != 0) {
                continuation.c = i - Int.MIN_VALUE
                continuation
            } else {
                sfb(this, continuation as mc3?)
            }
        } else {
            sfb(this, continuation as mc3?)
        }
        val state = frame.a
        return when (frame.c) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(state)
                val list = c as List<u61>
                val chosen = if (z) {
                    list.firstOrNull { it.type == 4 }
                } else {
                    list.firstOrNull { it.identifier == (e as u61?)?.identifier }
                        ?: list.firstOrNull { it.type == 3 }
                        ?: list.firstOrNull { it.type == 2 }
                        ?: list.firstOrNull { it.type == 1 }
                }
                if (chosen == null) {
                    false
                } else {
                    val owner = b as n61
                    frame.c = 1
                    val request: suspend (u61) -> m61 = owner::requestEndpointChange
                    val result = request.startCoroutineUninterceptedOrReturn(chosen, frame)
                    if (result === COROUTINE_SUSPENDED) result else result is l61
                }
            }
            1 -> {
                CoroutineResultAbi.throwOnFailure(state)
                state is l61
            }
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
    }
}
