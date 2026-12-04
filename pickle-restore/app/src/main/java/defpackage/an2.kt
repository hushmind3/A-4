package defpackage

import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn

/**
 * Original src/sources/defpackage/an2.java: coroutine that resets the surface
 * fade Animatable. Case 0 animates with the shared spring spec; case 1 snaps
 * immediately. ep (surface disposal) constructs case 1.
 */
class an2(
    @JvmField val c: dn2,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), q75 {
    @JvmField
    var b = 0

    fun create(value: Any?, completion: lc3<*>?): lc3<*> = an2(c, completion, a)

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first, second as lc3<*>) as an2).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        if (b == 1) {
            CoroutineResultAbi.throwOnFailure(result)
            return Unit
        }
        if (b != 0) throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        CoroutineResultAbi.throwOnFailure(result)
        b = 1
        val block: suspend () -> Unit = when (a) {
            0 -> suspend { c.a.animateTo(0.0f, x62.b.a()) }
            1 -> suspend { c.a.snapTo(0.0f) }
            else -> throw IllegalStateException("an2 case $a is not restored")
        }
        @Suppress("UNCHECKED_CAST")
        val outcome = block.startCoroutineUninterceptedOrReturn(
            this as kotlin.coroutines.Continuation<Unit>
        )
        return if (outcome === COROUTINE_SUSPENDED) outcome else Unit
    }
}
