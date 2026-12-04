package defpackage

import kotlin.Function3
class jz9(arity: Int, completion: lc3<*>?, @JvmField val a: Int) :
    h9b(arity, completion), Function3<Any?, Any?, Any?, Any?> {
    @JvmField var b: e2f? = null
    @JvmField var c: Int = 0
    @JvmField var d: aia? = null
    @JvmField var e: Map<*, *>? = null

    override fun invoke(first: Any?, second: Any?, third: Any?): Any? {
        val child = jz9(3, third as lc3<*>, if (a == 0) 0 else 1)
        child.d = first as aia
        child.e = second as Map<*, *>
        return child.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        var obj = result
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val marker: e2f?
        if (a == 0) {
            if (c == 0) {
                CoroutineResultAbi.throwOnFailure(obj)
                val key = nz9.k("flag", requireNotNull(e) { "Missing action arguments" })
                if (key == null) return nz9.b
                val flags = d!!.a.k0.f["seen_flags"] as Set<*>?
                if (flags == null || !flags.contains(key)) return nz9.b
                val current = zx5.d
                val host = d!!.d
                d = null
                e = null
                b = current
                c = 1
                obj = k83.n(host, key, this)
                if (obj === suspended) return suspended
                marker = current
            } else {
                if (c != 1) { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                marker = b
                CoroutineResultAbi.throwOnFailure(obj)
            }
            marker!!
            return e2f.x(obj as Boolean)
        }
        if (c == 0) {
            CoroutineResultAbi.throwOnFailure(obj)
            var key = nz9.k("combo_id", requireNotNull(e) { "Missing action arguments" })
            if (key != null) {
                if (key.isEmpty()) key = null
                if (key != null) {
                    val current = zx5.d
                    val host = d!!.d
                    val combo = xbb(key)
                    d = null
                    e = null
                    b = current
                    c = 1
                    obj = k83.d(host, combo, this)
                    if (obj === suspended) return suspended
                    marker = current
                } else return nz9.b
            } else return nz9.b
        } else {
            if (c != 1) { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
            marker = b
            CoroutineResultAbi.throwOnFailure(obj)
        }
        marker!!
        return e2f.x(obj as Boolean)
    }
}
