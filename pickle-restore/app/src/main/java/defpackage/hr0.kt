package defpackage

/** Original BgmWidgetState value model (hr0.java). */
class hr0(
    @JvmField val a: Boolean,
    @JvmField val b: String?,
    @JvmField val c: Int,
    @JvmField val d: Boolean,
    @JvmField val e: String?,
    @JvmField val f: Int?,
    @JvmField val g: String?
) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is hr0 &&
            a == other.a && b == other.b && c == other.c && d == other.d &&
            e == other.e && f == other.f && g == other.g)

    override fun hashCode(): Int {
        var result = java.lang.Boolean.hashCode(a)
        result = result * 31 + (b?.hashCode() ?: 0)
        result = result * 31 + c
        result = result * 31 + java.lang.Boolean.hashCode(d)
        result = result * 31 + (e?.hashCode() ?: 0)
        result = result * 31 + (f?.hashCode() ?: 0)
        return result * 31 + (g?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "BgmWidgetState(playing=$a, track=$b, volume=$c, muted=$d, requestedTrack=$e, requestedBytes=$f, requestedSha256=$g)"
}
