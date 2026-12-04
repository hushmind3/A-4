package defpackage

import kotlin.Function3
/** Original src/sources/defpackage/mz9.java; resume paths checked against mz9.smali. */
class mz9 : h9b, Function3<Any?, Any?, Any?, Any?> {
    @JvmField val a: Int
    @JvmField var b: Int = 0
    @JvmField var c: String? = null
    @JvmField var d: Map<*, *>? = null
    @JvmField var e: aia? = null

    constructor(owner: aia, completion: lc3<*>?, kind: Int) : super(3, completion) {
        a = kind
        e = owner
    }
    constructor(arity: Int, completion: lc3<*>?) : super(arity, completion) {
        a = 0
    }

    override fun invoke(first: Any?, second: Any?, third: Any?): Any? {
        val next = third as lc3<*>
        val child = when (a) {
            0 -> mz9(3, next).also { it.e = first as aia; it.d = second as Map<*, *> }
            1 -> mz9(e!!, next, 1).also { it.c = first as String; it.d = second as Map<*, *> }
            else -> mz9(e!!, next, 2).also { it.c = first as String; it.d = second as Map<*, *> }
        }
        return child.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        var obj = result
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        return when (a) {
            0 -> {
                if (b == 2) {
                    val output = c
                    CoroutineResultAbi.throwOnFailure(obj)
                    return nz9.i(output)
                }
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val id = nz9.k("user_id", requireNotNull(d) { "Missing action arguments" }) ?: return nz9.b
                    val host = e!!
                    val store = host.a.B0
                    e = host
                    d = null
                    b = 1
                    obj = store.y(id, "blocked", sua(id, 1, null), this)
                    if (obj === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(obj)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }

                val status = obj as String?
                if (status == null) {
                    val host = e!!
                    val state = host.a.r0
                    e = null
                    d = null
                    c = status
                    b = 2
                    val next = state.r(this)
                    if (next === suspended) return suspended
                }
                nz9.i(status)
            }
            1 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val id = c
                    val params = d
                    val service = e!!.a
                    c = null
                    d = null
                    b = 1
                    obj = service.y(id, params, this)
                    if (obj === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(obj)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                obj
            }
            else -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(obj)
                    val id = c
                    val params = d
                    val host = e!!.d
                    c = null
                    d = null
                    b = 1
                    obj = k83.D(host, id, params, null, this)
                    if (obj === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(obj)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                obj
            }
        }
    }
}
