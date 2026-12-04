package defpackage

/**
 * Original src/sources/defpackage/g6.java: coroutine switch.
 *
 * a7a case 29 hashes the secure program document (SHA-256 + release format).
 * Other g6 cases belong to unrelated flows and stay in the original corpus.
 */
class g6(
    @JvmField val b: Any?,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), q75 {

    @JvmField
    var c: Int = 0

    fun create(value: Any?, completion: lc3<*>?): lc3<*> = g6(b, completion, a)

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first, second as lc3<*>) as g6).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        CoroutineResultAbi.throwOnFailure(result)
        if (a != 29) throw IllegalStateException("g6 case $a is not restored")
        val program = b as f7a
        val bytes = program.a.toByteArray(rp1.a)
        return i7a.c(i7a.g(bytes))
    }
}
