package defpackage

/** Original src/sources/defpackage/r00.java: resume frame for o10.e. */
class r00(@JvmField val c: o10, completion: mc3?) : mc3(completion) {
    @JvmField
    var a: Int = 0

    @JvmField
    var b: Any? = null

    @JvmField
    var d: Int = 0

    override fun invokeSuspend(obj: Any?): Any? {
        b = obj
        d = d or Int.MIN_VALUE
        return c.e(null, null, 0, this)
    }
}
