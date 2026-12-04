package defpackage

/** Original q69.java Compose floating rect, Smali-confirmed packed center coordinates. */
class q69(
    @JvmField val a: Float,
    @JvmField val b: Float,
    @JvmField val c: Float,
    @JvmField val d: Float
) {
    companion object {
        @JvmField val e = q69(0f, 0f, 0f, 0f)
        @JvmStatic fun b(source: q69, left: Float, top: Float, right: Float, mask: Int): q69 =
            q69(if (mask and 1 != 0) source.a else left, source.b,
                if (mask and 4 != 0) source.c else top,
                if (mask and 8 != 0) source.d else right)

        private fun pack(x: Float, y: Float): Long =
            (java.lang.Float.floatToRawIntBits(x).toLong() shl 32) or
                (java.lang.Float.floatToRawIntBits(y).toLong() and 0xffffffffL)

        private fun format(value: Float): String {
            if (value.isNaN()) return "NaN"
            if (value.isInfinite()) return if (value < 0) "-Infinity" else "Infinity"
            val scaled = value * 10f
            var rounded = scaled.toInt()
            if (scaled - rounded >= 0.5f) rounded++
            return (rounded / 10f).toString()
        }
    }

    fun a(point: Long): Boolean {
        val x = Float.fromBits((point shr 32).toInt())
        val y = Float.fromBits(point.toInt())
        return x >= a && x < c && y >= b && y < d
    }
    fun c(): Long = pack(c, d)
    fun d(): Long = pack(((c - a) / 2f) + a, ((d - b) / 2f) + b)
    fun e(): Long = pack(c - a, d - b)
    fun f(): Long = pack(a, b)
    fun g(other: q69): q69 = q69(maxOf(a, other.a), maxOf(b, other.b), minOf(c, other.c), minOf(d, other.d))
    fun h(): Boolean = a >= c || b >= d
    fun i(other: q69): Boolean = a < other.c && other.a < c && b < other.d && other.b < d
    fun j(x: Float, y: Float): q69 = q69(a + x, b + y, c + x, d + y)
    fun k(packed: Long): q69 = j(Float.fromBits((packed shr 32).toInt()), Float.fromBits(packed.toInt()))

    override fun equals(other: Any?): Boolean = this === other || other is q69 &&
        java.lang.Float.compare(a, other.a) == 0 && java.lang.Float.compare(b, other.b) == 0 &&
        java.lang.Float.compare(c, other.c) == 0 && java.lang.Float.compare(d, other.d) == 0

    override fun hashCode(): Int {
        var result = java.lang.Float.hashCode(a)
        result = result * 31 + java.lang.Float.hashCode(b)
        result = result * 31 + java.lang.Float.hashCode(c)
        return result * 31 + java.lang.Float.hashCode(d)
    }
    override fun toString(): String = "Rect.fromLTRB(" + format(a) + ", " + format(b) + ", " + format(c) + ", " + format(d) + ")"
}
