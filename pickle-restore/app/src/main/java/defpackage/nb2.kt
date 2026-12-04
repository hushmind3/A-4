package defpackage

// src/sources/defpackage/nb2.java + apktool/smali_classes2/nb2.smali
// ChatPhotoOrigin: constructor (at,senderName,isUser); original mask-free overload.
class nb2(
    @JvmField val b: Double,
    @JvmField val c: String?,
    @JvmField val a: Boolean
) {
    constructor(at: Double) : this(at, null, false)

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is nb2) return false
        return a == other.a &&
            java.lang.Double.compare(b, other.b) == 0 &&
            c == other.c
    }

    override fun hashCode(): Int =
        (java.lang.Boolean.hashCode(a) * 31 + java.lang.Double.hashCode(b)) * 31 +
            (c?.hashCode() ?: 0)

    override fun toString(): String =
        "ChatPhotoOrigin(isUser=$a, at=$b, senderName=$c)"
}
