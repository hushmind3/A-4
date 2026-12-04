package defpackage

/** Original sda.java: continuation state for session.a.authorizeRoom. */
class sda(@JvmField val c: com.pickle.client.protocol.session.a, completion: lc3<*>) : mc3(completion) {
    @JvmField var a: Long = 0L
    @JvmField var b: Any? = null
    @JvmField var d: Int = 0

    override fun invokeSuspend(value: Any?): Any? {
        b = value
        d = d or Int.MIN_VALUE
        return c.a(null, null, null, 0L, this)
    }
}
