package defpackage

// Original: src/sources/defpackage/r2a.java; sealed session recovered.
class r2a(@JvmField val a: s26?) : t2a {
    override fun equals(other: Any?): Boolean =
        this === other || (other is r2a && a!!.equals(other.a))

    override fun hashCode(): Int = a!!.hashCode()

    override fun toString(): String = "Held(session=$a)"
}
