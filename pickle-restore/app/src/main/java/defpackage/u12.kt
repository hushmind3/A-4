package defpackage

// Direct transcription of src/sources/defpackage/u12.java.
class u12(@JvmField val a: String, @JvmField val b: Int) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is u12) return false
        return a == other.a && b == other.b
    }

    override fun hashCode(): Int = b.hashCode() + a.hashCode() * 31

    override fun toString(): String = "ChatLiftedPhoto(id=$a, index=$b)"
}
