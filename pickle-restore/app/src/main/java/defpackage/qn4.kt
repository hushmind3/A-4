package defpackage

/** Original: src/sources/defpackage/qn4.java */
class qn4(
    @JvmField val a: wn4,
    @JvmField val b: Double
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is qn4) return false
        return a.equals(other.a) && java.lang.Double.compare(b, other.b) == 0
    }

    override fun hashCode(): Int =
        java.lang.Double.hashCode(b) + (a.hashCode() * 31)

    override fun toString(): String =
        "EstablishmentStatusPoll(reading=" + a + ", pollAfter=" + b + ")"
}
