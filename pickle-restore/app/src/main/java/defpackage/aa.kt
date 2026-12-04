package defpackage

import kotlin.Function1
/** Kotlin transcription of src/sources/defpackage/aa.java. */
class aa(
    @JvmField val d: q75,
    @JvmField val e: String,
    completion: lc3<*>?,
    @JvmField val a: Int
) : h9b(1, completion), Function1<Any?, Any?> {

    @JvmField var b: e2f? = null
    @JvmField var c: Int = 0

    fun create(next: lc3<*>?): lc3<*> = when (a) {
        0 -> aa(d, e, next, 0)
        1 -> aa(d, e, next, 1)
        2 -> aa(d, e, next, 2)
        else -> aa(d, e, next, 3)
    }

    override fun invoke(argument: Any?): Any? =
        (create(argument as lc3<*>?) as aa).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        var value = result
        when (a) {
            0 -> {
                val marker: e2f?
                if (c == 0) {
                    CoroutineResultAbi.throwOnFailure(value)
                    val current = zx5.d
                    b = current
                    c = 1
                    val response = d.invoke(e, this)
                    if (response === suspended) return suspended
                    value = response
                    marker = current
                } else {
                    if (c != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    marker = b
                    CoroutineResultAbi.throwOnFailure(value)
                }
                val bool = value as Boolean
                marker!!
                return e2f.x(bool)
            }
            1 -> {
                val marker: e2f?
                if (c == 0) {
                    CoroutineResultAbi.throwOnFailure(value)
                    val current = zx5.d
                    b = current
                    c = 1
                    val response = d.invoke(e, this)
                    if (response === suspended) return suspended
                    value = response
                    marker = current
                } else {
                    if (c != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    marker = b
                    CoroutineResultAbi.throwOnFailure(value)
                }
                val bool = value as Boolean
                marker!!
                return e2f.x(bool)
            }
            2 -> {
                val marker: e2f?
                if (c == 0) {
                    CoroutineResultAbi.throwOnFailure(value)
                    val current = zx5.d
                    b = current
                    c = 1
                    val response = d.invoke(e, this)
                    if (response === suspended) return suspended
                    value = response
                    marker = current
                } else {
                    if (c != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    marker = b
                    CoroutineResultAbi.throwOnFailure(value)
                }
                val bool = value as Boolean
                marker!!
                return e2f.x(bool)
            }
            else -> {
                val marker: e2f?
                if (c == 0) {
                    CoroutineResultAbi.throwOnFailure(value)
                    val current = zx5.d
                    b = current
                    c = 1
                    val response = d.invoke(e, this)
                    if (response === suspended) return suspended
                    value = response
                    marker = current
                } else {
                    if (c != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    marker = b
                    CoroutineResultAbi.throwOnFailure(value)
                }
                val bool = value as Boolean
                marker!!
                return e2f.x(bool)
            }
        }
    }
}
