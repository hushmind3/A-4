package defpackage

// Direct transcription of src/sources/defpackage/k7a.java.
class k7a(@JvmField val a: String?, @JvmField val b: String?) : m7a {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is k7a) return false
        return a!!.equals(other.a) && b!!.equals(other.b)
    }

    override fun hashCode(): Int = b!!.hashCode() + a!!.hashCode() * 31

    override fun toString(): String = "Failure(code=$a, message=$b)"
}
