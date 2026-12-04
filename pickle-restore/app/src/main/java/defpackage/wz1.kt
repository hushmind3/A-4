package defpackage

// Direct transcription of src/sources/defpackage/wz1.java.
class wz1(@JvmField val a: pa2?, @JvmField val b: String) {
    override fun equals(other: Any?): Boolean = this === other || other is wz1 && a!!.equals(other.a) && b == other.b
    override fun hashCode(): Int = b.hashCode() + a!!.hashCode() * 31
    override fun toString(): String = "ChatFileViewerTarget(file=$a, entryId=$b)"
}
