package defpackage
class r14(d: Double, z: Boolean) : t14 {
    @JvmField val a = z
    @JvmField val b = d
    override fun equals(other: Any?): Boolean = this === other ||
        (other is r14 && a == other.a && java.lang.Double.compare(b, other.b) == 0)
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a) * 31 + java.lang.Double.hashCode(b)
    override fun toString(): String = "Unavailable(retryable=$a, retryAfterSeconds=$b)"
}
