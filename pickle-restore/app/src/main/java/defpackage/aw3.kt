package defpackage

/**
 * Original src/sources/defpackage/aw3.java: coroutine switch.
 *
 * a7a case 26 validates the fetched secure program signature through j7a.
 * Other aw3 cases belong to unrelated flows and stay in the original corpus.
 */
class aw3(
    @JvmField val b: Any?,
    @JvmField val c: Any?,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), q75 {

    @JvmField
    var d: Int = 0

    constructor(b: Any?, completion: lc3<*>?, a: Int) : this(b, null, completion, a)

    fun create(value: Any?, completion: lc3<*>?): lc3<*> = aw3(b, c, completion, a)

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first, second as lc3<*>) as aw3).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        CoroutineResultAbi.throwOnFailure(result)
        if (a != 26) throw IllegalStateException("aw3 case $a is not restored")
        val program = b as f7a? ?: return null
        val manager = c as c7a
        val rejection = j7a.a(program, manager.a)
        if (rejection == null) return program
        android.util.Log.e("SecureExecutor", "secure program rejected: $rejection")
        return null
    }
}
