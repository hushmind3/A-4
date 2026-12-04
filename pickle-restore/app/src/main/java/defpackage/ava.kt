package defpackage

import kotlin.Function2
/**
 * Original: src/sources/defpackage/ava.java, apktool/smali_classes2/ava.smali.
 *
 * App-owned synthetic suspend lambda for the outgoing / incoming friend
 * request operations started by jva.sendOutgoing() and jva.acceptIncoming().
 *
 * - case 0: POST the staged request through ys6.m and commit the returned
 *   msa batch unless the generation changed.
 * - case 1: accept the incoming request through ys6.n; the response is the
 *   pair (kcb result, msa batch).
 *
 * The original implements the R8 alias q75 (Function2<Any?, Any?, Any?>).
 * vb8 is Kotlin Pair (src/sources/defpackage/vb8.java has only a/b plus
 * equals/hashCode), so the pair fields are read as first/second.
 *
 * Omitted dependencies are the JADX-failed ys6.m / ys6.n bodies
 * (347/577 instruction units), which live outside this class.
 */
class ava(
    @JvmField val c: gua,
    @JvmField val d: Function2<Any?, Any?, Any?>,
    @JvmField val e: jva,
    @JvmField val f: Int,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), Function2<Any?, Any?, Any?> {

    @JvmField
    var b: Int = 0

    fun create(obj: Any?, continuation: lc3<*>?): lc3<*> =
        if (a == 0) {
            ava(c, d, e, f, continuation, 0)
        } else {
            ava(c, d, e, f, continuation, 1)
        }

    override fun invoke(obj: Any?, obj2: Any?): Any? {
        val scope = obj as ye3
        val continuation = obj2 as lc3<*>
        // The original switch has an empty case 0 break and one shared tail.
        return (create(scope, continuation) as ava).invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val generation = this.f
        val observer = this.d
        val transport = this.c
        val host = this.e
        var value = result

        if (a == 0) {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                b = 1
                value = jva.a0.m(transport, observer, host.c, this)
                if (value === suspended) return suspended
            } else if (b == 1) {
                CoroutineResultAbi.throwOnFailure(value)
            } else {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }

            val snapshot = value as msa?
            if (host.X != generation) return false
            host.V = null
            if (snapshot == null) {
                host.N(true)
                return false
            }
            if (snapshot != host.u) host.O(snapshot)
            return true
        }

        if (b == 0) {
            CoroutineResultAbi.throwOnFailure(value)
            b = 1
            value = jva.a0.n(transport, observer, host.c, this)
            if (value === suspended) return suspended
        } else if (b == 1) {
            CoroutineResultAbi.throwOnFailure(value)
        } else {
            throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }

        val pair = value as Pair<*, *>
        val returnValue = pair.first as kcb
        val snapshot = pair.second as msa?
        if (host.X != generation) return returnValue
        host.W = null
        if (snapshot == null) {
            host.N(true)
            return returnValue
        }
        host.Y = true
        if (snapshot != host.u) host.O(snapshot)
        return returnValue
    }
}
