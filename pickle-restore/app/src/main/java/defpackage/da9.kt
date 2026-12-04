package defpackage

/**
 * Original: src/sources/defpackage/da9.java (classes2.dex) and
 * apktool/smali_classes2/da9.smali.
 *
 * Portrait cache variant key: image key plus side/dimension. equals,
 * hashCode and toString follow the Java bodies exactly.
 */
class da9(
    @JvmField val a: String,
    @JvmField val b: Int,
) {
    override fun equals(obj: Any?): Boolean {
        if (this === obj) return true
        if (obj !is da9) return false
        return a.equals(obj.a) && b == obj.b
    }

    override fun hashCode(): Int = a.hashCode() * 31 + b.hashCode()

    override fun toString(): String = "Variant(key=" + a + ", side=" + b + ")"
}
