package defpackage

import kotlin.Function3
class hz9(arity: Int, completion: lc3<*>?, @JvmField val a: Int) :
    h9b(arity, completion), Function3<Any?, Any?, Any?, Any?> {
    @JvmField var b: e2f? = null
    @JvmField var c: Int = 0
    @JvmField var d: aia? = null

    override fun invoke(first: Any?, second: Any?, third: Any?): Any? {
        val continuation = third as lc3<*>
        val newInstance = hz9(3, continuation, when(a) { 0 -> 0; 1 -> 1; 2 -> 2; else -> 3 })
        newInstance.d = first as aia
        return newInstance.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val owner = d
        var obj = result
        val marker: e2f?
        when (a) {
            0 -> {
                if (c == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val found = zx5.d
                    val controller = owner!!.d
                    d = null
                    b = found
                    c = 1
                    obj = k83.e(controller, this)
                    if (obj === suspended) return suspended
                    marker = found
                } else {
                    if (c != 1) { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                    marker = b
                    CoroutineResultAbi.throwOnFailure(obj)
                }
            }
            1 -> {
                if (c == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val found = zx5.d
                    val controller = owner!!.d
                    d = null
                    b = found
                    c = 1
                    obj = k83.d(controller, ubb.a, this)
                    if (obj === suspended) return suspended
                    marker = found
                } else {
                    if (c != 1) { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                    marker = b
                    CoroutineResultAbi.throwOnFailure(obj)
                }
            }
            2 -> {
                if (c == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val found = zx5.d
                    val controller = owner!!.d
                    d = null
                    b = found
                    c = 1
                    obj = k83.d(controller, ibb.a, this)
                    if (obj === suspended) return suspended
                    marker = found
                } else {
                    if (c != 1) { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                    marker = b
                    CoroutineResultAbi.throwOnFailure(obj)
                }
            }
            else -> {
                if (c == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val found = zx5.d
                    val controller = owner!!.d
                    d = null
                    b = found
                    c = 1
                    obj = k83.d(controller, hbb.a, this)
                    if (obj === suspended) return suspended
                    marker = found
                } else {
                    if (c != 1) { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                    marker = b
                    CoroutineResultAbi.throwOnFailure(obj)
                }
            }
        }
        marker!!
        return e2f.x(obj as Boolean)
    }
}
