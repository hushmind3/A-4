package defpackage

// Original: src/sources/defpackage/v47.java. No synthesized defaults.
// Original constructor does not explicitly reject null reference values.
class v47(
    @JvmField val a: s26?,
    @JvmField val b: fc9?,
    @JvmField val c: Double
) : x47 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is v47 &&
            a!!.equals(other.a) && b == other.b &&
            java.lang.Double.compare(c, other.c) == 0)

    override fun hashCode(): Int =
        (a!!.hashCode() * 31 + (b?.hashCode() ?: 0)) * 31 +
            java.lang.Double.hashCode(c)

    override fun toString(): String = "Issued(session=$a, requestKey=$b, sentAt=$c)"
}
