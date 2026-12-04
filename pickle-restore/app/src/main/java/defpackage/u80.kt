package defpackage

// Direct transcription of src/sources/defpackage/u80.java.
class u80(@JvmField val a: Boolean, @JvmField val b: Boolean) {
    companion object {
        @JvmStatic fun a(value: u80, first: Boolean, second: Boolean, mask: Int): u80 =
            u80(if (mask and 1 != 0) value.a else first, if (mask and 2 != 0) value.b else second)
    }
    override fun equals(other: Any?): Boolean = this === other || other is u80 && a == other.a && b == other.b
    override fun hashCode(): Int = java.lang.Boolean.hashCode(b) + java.lang.Boolean.hashCode(a) * 31
    override fun toString(): String = "Presentation(photoPicker=$a, filesPicker=$b)"
}
