package defpackage

// Direct transcription of src/sources/defpackage/l7a.java.
class l7a(@JvmField val a: Map<*, *>?) : m7a {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        return other is l7a && a!!.equals(other.a)
    }

    override fun hashCode(): Int = a!!.hashCode()

    override fun toString(): String = "Success(data=$a)"
}
