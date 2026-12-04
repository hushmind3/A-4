package defpackage

/** Original c83.java: both discriminators invoke the captured callback once. */
class c83(@JvmField val b: b75, completion: lc3<*>?, @JvmField val a: Int) : h9b(2, completion), q75 {
    fun create(value: Any?, completion: lc3<*>?): lc3<*> = c83(b, completion, if (a == 0) 0 else 1)
    override fun invoke(first: Any?, second: Any?): Any? {
        (create(first as ye3?, second as lc3<*>?) as c83).invokeSuspend(Unit)
        return Unit
    }
    override fun invokeSuspend(value: Any?): Any? {
        CoroutineResultAbi.throwOnFailure(value)
        b.invoke()
        return Unit
    }
}
