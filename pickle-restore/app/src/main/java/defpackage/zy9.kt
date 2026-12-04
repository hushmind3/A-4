package defpackage

/** Original zy9.java: continuation state of nz9.c. */
class zy9(completion: lc3<*>?) : mc3(completion) {
    @JvmField var a: Any? = null
    @JvmField var b: Int = 0

    override fun invokeSuspend(value: Any?): Any? {
        a = value
        b = b or Int.MIN_VALUE
        return nz9.c(null, this)
    }
}
