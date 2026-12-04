package defpackage

/** Original d83.java: result and state fields for the app's action wrapper k83.J. */
class d83(completion: lc3<*>?) : mc3(completion) {
    @JvmField var a: Any? = null
    @JvmField var b = 0
    override fun invokeSuspend(value: Any?): Any? {
        a = value
        b = b or Int.MIN_VALUE
        return k83.J(null, this)
    }
}
