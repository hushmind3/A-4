package defpackage

/** Original k92.java, m92.java and n92.java: q92 mutation continuation frames. */
class k92(@JvmField val b: q92, completion: lc3<*>?) : mc3(completion) {
    @JvmField var a: Any? = null
    @JvmField var c: Int = 0
    override fun invokeSuspend(value: Any?): Any? {
        a = value
        c = c or Int.MIN_VALUE
        val method: suspend (String?, String?, String?, String?, List<*>?, Double) -> Any? = b::H
        @Suppress("UNCHECKED_CAST")
        val call = method as Function7<String?, String?, String?, String?, List<*>?, Double, lc3<Any?>, Any?>
        return call.invoke(null, null, null, null, null, 0.0, this)
    }
}

class m92(@JvmField val b: q92, completion: lc3<*>?) : mc3(completion) {
    @JvmField var a: Any? = null
    @JvmField var c: Int = 0
    override fun invokeSuspend(value: Any?): Any? {
        a = value
        c = c or Int.MIN_VALUE
        return b.J(this, null, false)
    }
}

class n92(@JvmField val b: q92, completion: lc3<*>?) : mc3(completion) {
    @JvmField var a: Any? = null
    @JvmField var c: Int = 0
    override fun invokeSuspend(value: Any?): Any? {
        a = value
        c = c or Int.MIN_VALUE
        return b.K(this, null, false)
    }
}
