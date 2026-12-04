package defpackage

// Direct transcription of src/sources/defpackage/i72.java.
class i72(@JvmField val a: Int, @JvmField val b: String?) {
    override fun equals(other: Any?): Boolean = this === other || other is i72 && a == other.a && b == other.b
    override fun hashCode(): Int = a.hashCode() * 31 + (b?.hashCode() ?: 0)
    override fun toString(): String = "ChatMirrorReadReceipt(seq=$a, logEpoch=$b)"
}
