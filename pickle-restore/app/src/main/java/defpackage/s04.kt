package defpackage

// Original: src/sources/defpackage/s04.java and smali_classes2/s04.smali.
class s04(@JvmField val c: c81, completion: mc3) : mc3(completion) {
    @JvmField var a = 0
    @JvmField var b: Any? = null
    @JvmField var d = 0

    override fun invokeSuspend(result: Any?): Any? {
        b = result
        d = d or Int.MIN_VALUE
        return c.b(this)
    }
}
