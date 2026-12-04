package defpackage

// Direct transcription of src/sources/defpackage/eb2.java.
class eb2(
    @JvmField val a: Double, @JvmField val b: Double, @JvmField val c: Double,
    @JvmField val d: Double, @JvmField val e: Double, @JvmField val f: Double,
) {
    companion object {
        @JvmStatic
        fun a(value: eb2, a: Double, b: Double, c: Double, d: Double, f: Double, mask: Int): eb2 =
            eb2(if (mask and 1 != 0) value.a else a, if (mask and 2 != 0) value.b else b,
                if (mask and 4 != 0) value.c else c, if (mask and 8 != 0) value.d else d,
                value.e, if (mask and 32 != 0) value.f else f)
    }

    fun b(other: eb2, ratio: Double): eb2 = eb2(
        (other.a - a) * ratio + a, (other.b - b) * ratio + b,
        (other.c - c) * ratio + c, (other.d - d) * ratio + d,
        (other.e - e) * ratio + e, (other.f - f) * ratio + f,
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is eb2) return false
        return java.lang.Double.compare(a, other.a) == 0 && java.lang.Double.compare(b, other.b) == 0 &&
            java.lang.Double.compare(c, other.c) == 0 && java.lang.Double.compare(d, other.d) == 0 &&
            java.lang.Double.compare(e, other.e) == 0 && java.lang.Double.compare(f, other.f) == 0
    }
    override fun hashCode(): Int =
        ((((a.hashCode() * 31 + b.hashCode()) * 31 + c.hashCode()) * 31 + d.hashCode()) * 31 + e.hashCode()) * 31 + f.hashCode()
    override fun toString(): String =
        "ChatPhotoCardPose(centerX=$a, centerY=$b, width=$c, height=$d, rotationDegrees=$e, cornerRadius=$f)"
}
