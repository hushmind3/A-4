package defpackage

// Original: src/sources/defpackage/h37.java. No synthesized defaults.
class h37(@JvmField val a: g37, @JvmField val b: String) : k37 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is h37 && a === other.a && b == other.b)

    override fun hashCode(): Int = a.hashCode() * 31 + b.hashCode()

    override fun toString(): String = "IdToken(provider=$a, idToken=$b)"
}
