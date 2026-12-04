package defpackage

// src/sources/defpackage/f72.java + apktool/smali_classes2/f72.smali
// ChatMirrorMessageRow: exact five fields, constructor and value methods.
class f72(
    @JvmField val a: Long,
    @JvmField val b: g72?,
    @JvmField val c: String?,
    @JvmField val d: String?,
    @JvmField val e: sm2?
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is f72) return false
        return a == other.a &&
            b === other.b &&
            c == other.c &&
            d == other.d &&
            e!!.equals(other.e)
    }

    override fun hashCode(): Int {
        var result = (b!!.hashCode() + java.lang.Long.hashCode(a) * 31) * 31
        result = (result + (c?.hashCode() ?: 0)) * 31
        result = (result + (d?.hashCode() ?: 0)) * 31
        return result + e!!.hashCode()
    }

    override fun toString(): String =
        "ChatMirrorMessageRow(localOrder=$a, origin=$b, sendState=$c, sendError=$d, message=$e)"
}
