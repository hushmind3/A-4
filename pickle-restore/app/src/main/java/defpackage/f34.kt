package defpackage

/** Original f34 (SessionReport); Java Double.compare semantics are intentional. */
class f34(
    @JvmField val a: h24,
    @JvmField val b: Double,
    @JvmField val c: m24?
) {
    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is f34 && a == other.a &&
                java.lang.Double.compare(b, other.b) == 0 && c === other.c)

    override fun hashCode(): Int =
        ((a.hashCode() * 31 + java.lang.Double.hashCode(b)) * 31) + c!!.hashCode()

    override fun toString(): String =
        "SessionReport(grant=$a, streamSeconds=$b, outcome=$c)"
}
