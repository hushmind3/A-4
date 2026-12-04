package defpackage

// src/sources/defpackage/os1.java + apktool/smali_classes2/os1.smali
// ChatArchivePhoto: non-null photo input, nullable origin, exact value methods.
class os1(
    @JvmField val a: pa2,
    @JvmField val b: nb2?
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is os1) return false
        return a == other.a && b!!.equals(other.b)
    }

    override fun hashCode(): Int = b!!.hashCode() + a.hashCode() * 31

    override fun toString(): String = "ChatArchivePhoto(photo=$a, origin=$b)"
}
