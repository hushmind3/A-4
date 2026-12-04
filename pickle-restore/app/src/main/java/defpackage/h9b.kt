package defpackage

import kotlin.coroutines.Continuation

/** Original h9b.java FunctionBase arity, on top of mc3 -> xo0 coroutine ABI. */
abstract class h9b(
    private val arity: Int,
    completion: Continuation<*>?
) : mc3(completion) {
    fun getArity(): Int = arity

    override fun toString(): String =
        if (getCompletion() != null) super.toString()
        else "Function$arity(${this::class.java.name})"
}
