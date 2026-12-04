package defpackage

/**
 * Original d34 (Outcome), preserving the synthetic default-parameter bitmask
 * constructor and mutable stream statistics.
 */
class d34(str: String?, mask: Int) {
    @JvmField val a: String? = if ((mask and 1) != 0) "" else str
    @JvmField var b: String = ""
    @JvmField var c: Double = 0.0
    @JvmField var d: Int = 0
    @JvmField var e: Double = 0.0
    @JvmField var f: Double = 0.0
    @JvmField var g: String = ""

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is d34 && a!!.equals(other.a) && b == other.b &&
                java.lang.Double.compare(c, other.c) == 0 && d == other.d &&
                java.lang.Double.compare(e, other.e) == 0 &&
                java.lang.Double.compare(f, other.f) == 0 && g == other.g)

    override fun hashCode(): Int {
        var result = a!!.hashCode() * 31
        result = (b.hashCode() + result) * 31
        result = (java.lang.Double.hashCode(c) + result) * 31
        result = (d + result) * 31
        result = (java.lang.Double.hashCode(e) + result) * 31
        result = (java.lang.Double.hashCode(f) + result) * 31
        return result + g.hashCode()
    }

    override fun toString(): String =
        "Outcome(provider=$a, outcome=$b, streamMs=$c, reconnects=$d, replayedMs=$e, finalWaitMs=$f, error=$g)"
}
