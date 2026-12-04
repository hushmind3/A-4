package defpackage

import kotlinx.serialization.json.JsonElement

/** Original ea.java app roles 6/7: handoff data and close command callbacks.
 * Typed app constructors exclude the merged SDK constructors from this port.
 */
class ea private constructor(@JvmField val a: Int, @JvmField var c: Any?,
                             @JvmField val d: Any?, completion: lc3<*>?) : h9b(1, completion), Function1<Any?, Any?> {
    @JvmField var b = 0

    constructor(host: c53, completion: lc3<*>?, role: Int) : this(role, null, host, completion)
    constructor(host: tz9, route: String?, completion: lc3<*>?, role: Int) : this(role, host, route, completion)

    fun create(completion: lc3<*>?): lc3<*> = if (a == 6) ea(d as c53, completion, 6)
        else ea(c as tz9, d as String?, completion, 7)

    override fun invoke(value: Any?): Any? = (create(value as lc3<*>?) as ea).invokeSuspend(Unit)

    override fun invokeSuspend(value: Any?): Any? {
        if (a == 6) {
            val result: Any?
            when (b) {
                0 -> {
                    CoroutineResultAbi.throwOnFailure(value)
                    c = q96.a
                    b = 1
                    result = k83.D(d as c53, "handoffs", emptyMap<String, Any?>(), null, this)
                    if (result === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) return result
                }
                1 -> {
                    val decoder = c as q96?
                    CoroutineResultAbi.throwOnFailure(value)
                    decoder!!.javaClass
                    result = value
                }
                else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            return q96.a(result as JsonElement)
        }
        when (b) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(value)
                b = 1
                val result = tz9.J(c as tz9, "close", d as String?, null, null, null, null, null, this, 124)
                if (result === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) return result
            }
            1 -> CoroutineResultAbi.throwOnFailure(value)
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
        return Unit
    }
}
