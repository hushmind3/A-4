package defpackage

// Direct transcription of src/sources/defpackage/mo2.java.
class mo2(@JvmField val a: String?, @JvmField val b: String?, @JvmField val c: String?) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is mo2) return false
        return a!!.equals(other.a) && b == other.b && c == other.c
    }
    override fun hashCode(): Int = (a!!.hashCode() * 31 + (b?.hashCode() ?: 0)) * 31 + (c?.hashCode() ?: 0)
    override fun toString(): String = "ChatWriteResult(status=$a, error=$b, message=$c)"
}
