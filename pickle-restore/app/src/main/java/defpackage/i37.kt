package defpackage

// Original: src/sources/defpackage/i37.java — identity PhoneCode.
class i37(@JvmField val a: String, @JvmField val b: String) : k37 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is i37 && a == other.a && b == other.b)

    override fun hashCode(): Int = b.hashCode() + a.hashCode() * 31

    override fun toString(): String = "PhoneCode(pendingId=$a, code=$b)"
}
