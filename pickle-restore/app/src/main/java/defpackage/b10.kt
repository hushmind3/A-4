package defpackage

/**
 * Original b10.java and smali_classes2/b10.smali.
 * The two account/attachment callbacks retain their own continuation frame.
 */
class b10(
    @JvmField val f: Any?,
    completion: lc3<*>?,
    @JvmField val a: Int
) : h9b(4, completion), s75 {
    @JvmField var b: Int = 0
    @JvmField var c: String? = null
    @JvmField var d: Int = 0
    @JvmField var e: Any? = null

    override fun invoke(first: Any?, second: Any?, third: Any?, fourth: Any?): Any? {
        val id = first as String?
        val frame: b10
        if (a == 0) {
            val detail = second as String?
            val index = (third as Number).toInt()
            val completion = fourth as lc3<*>?
            frame = b10(f as o10?, completion, 0)
            frame.c = id
            frame.e = detail
            frame.d = index
        } else {
            val index = (second as Number).toInt()
            val payload = third as Map<*, *>?
            val completion = fourth as lc3<*>?
            frame = b10(f as tz9?, completion, 1)
            frame.c = id
            frame.d = index
            frame.e = payload
        }
        return frame.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val id = c
        val index = d
        if (a == 0) {
            val detail = e as String?
            when (b) {
                0 -> {
                    CoroutineResultAbi.throwOnFailure(result)
                    val target = f as o10?
                    c = null
                    e = null
                    d = index
                    b = 1
                    // Preserve the original static field read before dispatch.
                    val originalRegistry = o10.X1
                    return target!!.e(id, detail, index, this)
                }
                1 -> {
                    CoroutineResultAbi.throwOnFailure(result)
                    return result
                }
            }
        } else {
            val payload = e as Map<*, *>?
            when (b) {
                0 -> {
                    CoroutineResultAbi.throwOnFailure(result)
                    val target = f as tz9?
                    c = null
                    e = null
                    d = index
                    b = 1
                    return target!!.H(id, index, payload, this)
                }
                1 -> {
                    CoroutineResultAbi.throwOnFailure(result)
                    return result
                }
            }
        }
        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        return null
    }
}
