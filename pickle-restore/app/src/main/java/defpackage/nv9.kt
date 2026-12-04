package defpackage

import java.util.LinkedHashMap
import java.util.concurrent.CancellationException
import kotlin.Function3
import kotlinx.serialization.json.JsonObject

/** Original nv9.java; status scan and coroutine result flow checked against nv9.smali. */
class nv9(
    @JvmField val c: ov9,
    @JvmField val d: wv9,
    @JvmField val e: Int,
    @JvmField val f: Function3<Any?, Any?, Any?, Any?>,
    @JvmField val g: ny2,
    @JvmField val X: LinkedHashMap<*, *>,
    completion: lc3<*>?
) : h9b(2, completion), q75 {

    @JvmField var a: Int = 0
    @JvmField var b: Any? = null

    fun create(scope: Any?, continuation: lc3<*>?): lc3<*> {
        val child = nv9(c, d, e, f, g, X, continuation)
        child.b = scope
        return child
    }

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3, second as lc3<*>) as nv9).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val owner = c
        val metrics = owner.b
        var parsed: Any? = null
        try {
            if (a == 0) {
                CoroutineResultAbi.throwOnFailure(result)
                val action = f
                val id = g.a
                b = null
                a = 1
                val pending = action.invoke(id, X, this)
                if (pending === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) return kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
                parsed = pending as JsonObject
            } else {
                if (a != 1) {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                parsed = result as JsonObject
            }
        } catch (error: Throwable) {
            parsed = CoroutineResultAbi.failure(error)
        }

        val thrown = CoroutineResultAbi.exceptionOrNull(parsed)
        if (thrown != null) {
            if (thrown is CancellationException) throw thrown
            parsed = null
        }
        val body = parsed as JsonObject?
        var increment = false
        if (metrics.n.a() > 0.0) {
            val nodes = metrics.g.c as ArrayList<*>
            if (nodes.isEmpty()) {
                increment = true
            } else {
                var index = 0
                var foundBlocking = false
                while (index < nodes.size) {
                    var state = nodes[index++] as f16
                    if (state.a == c16.a) {
                        val nested = state.k
                        if (nested != null) state = nested
                        val data = state.b
                        if (state.d == 0 && data != null && (data.f!!.invoke() as Boolean)) {
                            foundBlocking = true
                            break
                        }
                    }
                }
                if (!foundBlocking) increment = true
            }
        }

        val generation = e
        val holder = d
        if (body == null) {
            owner.i = System.nanoTime()
            val old = holder.b.value
            val isVisible = if (generation != old.g) old.e else true
            val count = if (increment) old.f + 1 else old.f
            holder.b.value = vv9.a(old, null, false, 0, false, isVisible, count, 0, 71)
        } else {
            val current = holder.e() as JsonObject?
            val merge = if (current != null) mv9.b(current, body) else null
            val old = holder.b.value
            val count = if (increment) old.f + 1 else old.f
            if (merge == null || generation != old.g) {
                holder.b.value = vv9.a(old, null, false, 0, false, false, count, 0, 87)
            } else {
                holder.b.value = vv9.a(old, merge, false, 0, false, false, count, 0, 86)
            }
        }
        return Unit
    }
}
