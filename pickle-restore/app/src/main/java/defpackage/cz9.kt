package defpackage

import kotlin.Function3
class cz9(arity: Int, completion: lc3<*>?, @JvmField val a: Int) :
    h9b(arity, completion), Function3<Any?, Any?, Any?, Any?> {
    @JvmField var b: Int = 0
    @JvmField var c: aia? = null

    override fun invoke(first: Any?, second: Any?, third: Any?): Any? {
        val child = cz9(3, third as lc3<*>, if (a in 0..7) a else 8)
        child.c = first as aia
        return child.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        var obj = result
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        return when (a) {
            0 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val store = c!!.a.B0
                    c = null
                    b = 1
                    obj = store.w(this)
                    if (obj === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(obj)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                if (obj as Boolean) zx5.e else e2f.n("rejected")
            }
            1 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val store = c!!.a.B0
                    c = null
                    b = 1
                    obj = store.V(this)
                    if (obj === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(obj)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                k83.S(obj as kcb)
            }
            2, 3, 4, 5 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val controller = c!!.d
                    c = null
                    b = 1
                    obj = when (a) {
                        2 -> k83.r(controller, vab.a, null, this)
                        3 -> k83.r(controller, icb.a, null, this)
                        4 -> k83.r(controller, sbb.a, null, this)
                        else -> k83.r(controller, kbb.a, null, this)
                    }
                    if (obj === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(obj)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                obj
            }
            6, 7 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val controller = c!!.d
                    c = null
                    b = 1
                    obj = if (a == 6) r83.a(controller, lv8.a, this)
                          else r83.a(controller, lv8.b, this)
                    if (obj === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(obj)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                obj
            }
            else -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val controller = c!!.d
                    c = null
                    b = 1
                    obj = r83.c(controller, this)
                    if (obj === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(obj)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                nz9.i(obj as String?)
            }
        }
    }
}
