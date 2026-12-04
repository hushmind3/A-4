package defpackage

// Original: src/sources/defpackage/s61.java and apktool/smali_classes2/s61.smali.
class s61(@JvmField val f: t61, completion: mc3) : mc3(completion) {
    @JvmField var a: String? = null
    @JvmField var b = false
    @JvmField var c = 0
    @JvmField var d = 0
    @JvmField var e: Any? = null
    @JvmField var g = 0

    override fun invokeSuspend(result: Any?): Any? {
        e = result
        g = g or Int.MIN_VALUE
        return f.g(this, null, false)
    }
}
