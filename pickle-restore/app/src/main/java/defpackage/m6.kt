package defpackage

import java.util.UUID
import okhttp3.Response

/**
 * Original src/sources/defpackage/m6.java is an R8-merged suspend lambda
 * dispatcher. The active tree instantiates only four cases:
 * - 0: s6.c response handler,
 * - 1: response-body detail decode,
 * - 10: x80 attachment UUID removal,
 * - 29: bundle entry compilation in insertion order (default branch below).
 */
class m6(
    @JvmField val b: Any?,
    @JvmField val c: Any?,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), q75 {
    constructor(response: Response, completion: lc3<*>?) : this(response, null, completion, 1)
    constructor(response: Response?, handler: Function1<Any?, Any?>?, completion: lc3<*>?, kind: Int)
        : this(response as Any?, handler as Any?, completion, kind)
    constructor(store: x80?, id: UUID?, completion: lc3<*>?, kind: Int)
        : this(store as Any?, id as Any?, completion, kind)
    constructor(entries: LinkedHashSet<*>?, bundle: sv2?, completion: lc3<*>?, kind: Int)
        : this(entries as Any?, bundle as Any?, completion, kind)
    constructor(bundle: sv2?, entry: en4?, completion: lc3<*>?, kind: Int)
        : this(bundle as Any?, entry as Any?, completion, kind)


    override fun invoke(first: Any?, second: Any?): Any? {
        first as ye3?
        return m6(b, c, second as lc3<*>?, a).invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        CoroutineResultAbi.throwOnFailure(result)
        return when (a) {
        0 -> {
            val response = b as Response
            val handler = c as Function1<Any?, Any?>
            response.use { handler.invoke(it) }
        }
        1 -> {
            val response = b as Response
            runCatching { q96.c(response.body!!.bytes())?.h("detail")?.e() }.getOrNull()
        }
        10 -> {
            val store = b as x80
            val id = c as UUID
            val kept = (store.c.value as Iterable<*>).filter { (it as ga0).a != id }
            store.c.value = kept
            store.s.remove(id)
            Unit
        }
        28 -> {
            (b as sv2).f.a(c as en4)
            Unit
        }
        else -> {
            val bundle = c as sv2
            for (entry in b as LinkedHashSet<*>) {
                bundle.f.a(entry as en4)
            }
            Unit
        }
        }
    }
}
