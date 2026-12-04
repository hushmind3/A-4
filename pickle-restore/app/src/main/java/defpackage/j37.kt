package defpackage

// Original: src/sources/defpackage/j37.java — StytchSession request.
class j37(@JvmField val a: String) : k37 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is j37 && a == other.a)

    override fun hashCode(): Int = a.hashCode()

    override fun toString(): String = "StytchSession(sessionJwt=$a)"
}
