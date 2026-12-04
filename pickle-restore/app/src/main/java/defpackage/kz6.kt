package defpackage

// Direct transcription of src/sources/defpackage/kz6.java.
class kz6(
    @JvmField val a: String?,
    @JvmField val b: String?,
    @JvmField val c: Int?,
    @JvmField val d: List<*>?,
    @JvmField val e: Int?,
    @JvmField val f: String?,
    @JvmField val g: String?,
    @JvmField val h: String?,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is kz6) return false
        return a!!.equals(other.a) && b!!.equals(other.b) && c == other.c &&
            d == other.d && e == other.e && f == other.f && g == other.g && h == other.h
    }

    override fun hashCode(): Int {
        var result = a!!.hashCode() * 31 + b!!.hashCode()
        result = result * 31 + (c?.hashCode() ?: 0)
        result = result * 31 + (d?.hashCode() ?: 0)
        result = result * 31 + (e?.hashCode() ?: 0)
        result = result * 31 + (f?.hashCode() ?: 0)
        result = result * 31 + (g?.hashCode() ?: 0)
        return result * 31 + (h?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "LoadingSplashSnapshot(bodyKind=$a, identity=$b, catalogVersion=$c, blinkBand=$d, " +
            "blinkSteps=$e, jaumGlyph=$f, jaumMaterial=$g, jaumColorGlyph=$h)"
}
