package defpackage

/** Original src/sources/defpackage/sfb.java: resume frame for ft7.o. */
class sfb(@JvmField val b: ft7, completion: mc3?) : mc3(completion) {
    @JvmField
    var a: Any? = null

    @JvmField
    var c: Int = 0

    override fun invokeSuspend(obj: Any?): Any? {
        a = obj
        c = c or Int.MIN_VALUE
        return b.o(false, this)
    }
}
