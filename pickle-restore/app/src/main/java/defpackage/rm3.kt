package defpackage

import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn

/** Original rm3 role 17, smali/rm3.smali pswitch_b, and l1 role 17.
 * App renderer texture preloading; DataStore's SDK roles are not ported.
 */
class rm3(@JvmField val d: v56, completion: lc3<*>?, @JvmField val a: Int)
    : h9b(2, completion), q75 {
    @JvmField var b = 0
    @JvmField var c: Any? = null
    @JvmField var e: Any? = null

    fun create(scope: Any?, completion: lc3<*>?): lc3<*> = rm3(d, completion, a)
    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3?, second as lc3<*>?) as rm3).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val iterator: Iterator<a56>
        var resumedGlyph: a56? = null
        var value = result
        when (b) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(value)
                iterator = a56.entries.iterator()
            }
            1 -> {
                resumedGlyph = c as a56
                @Suppress("UNCHECKED_CAST")
                val saved = e as Iterator<a56>
                iterator = saved
                CoroutineResultAbi.throwOnFailure(value)
            }
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
        while (true) {
            val glyph: a56
            if (resumedGlyph != null) {
                glyph = resumedGlyph
                resumedGlyph = null
            } else {
                if (!iterator.hasNext()) return Unit
                glyph = iterator.next()
                if (d.u.contains(glyph)) continue
                val deferred = d.n(glyph)
                e = iterator
                c = glyph
                b = 1
                value = (deferred::await).startCoroutineUninterceptedOrReturn(this)
                if (value === COROUTINE_SUSPENDED) return value
            }
            val field = value as s46
            d.b.post {
                if (d.z) {
                    d.j()
                    if (!d.n.containsKey(glyph)) d.p(glyph, field)
                }
            }
        }
    }
}
