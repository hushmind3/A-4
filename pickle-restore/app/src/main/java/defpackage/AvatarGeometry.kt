package defpackage

// Original Float2 / Float3 / Float4 and glyph geometry.
data class uy4(@JvmField val a: Float, @JvmField val b: Float) {
    fun a(v: uy4) = uy4(a / v.a, b / v.b)
    fun b(v: uy4) = uy4(a - v.a, b - v.b)
    fun c(v: uy4) = uy4(a + v.a, b + v.b)
    fun d(scale: Float) = uy4(a * scale, b * scale)
    override fun toString() = "Float2(x=$a, y=$b)"
    companion object { @JvmField val c = uy4(0f, 0f) }
}
data class wy4(@JvmField val a: Float, @JvmField val b: Float, @JvmField val c: Float) {
    fun a(scale: Float) = wy4(a * scale, b * scale, c * scale)
    override fun toString() = "Float3(x=$a, y=$b, z=$c)"
    companion object { @JvmField val d = wy4(0f, 0f, 0f) }
}
data class xy4(@JvmField val a: Float, @JvmField val b: Float, @JvmField val c: Float, @JvmField val d: Float) {
    override fun toString() = "Float4(x=$a, y=$b, z=$c, w=$d)"
    companion object {
        @JvmField val e = xy4(0f, 0f, 0f, 0f)
        @JvmStatic fun a(v: xy4, mask: Int) = xy4(v.a, v.b, if (mask and 4 != 0) v.c else 0f, if (mask and 8 != 0) v.d else 0f)
    }
}
data class b56(@JvmField val a: ArrayList<uy4>, @JvmField val b: xy4, @JvmField val c: Float,
               @JvmField val d: uy4, @JvmField val e: uy4, @JvmField val f: Float, @JvmField val g: uy4) {
    fun a(point: uy4): Float {
        val offset = point.b(a[0])
        var distance = offset.b * offset.b + offset.a * offset.a
        var previous = a.lastIndex
        var sign = 1f
        for (index in a.indices) {
            val edge = a[previous].b(a[index])
            val delta = point.b(a[index])
            val t = ((delta.b * edge.b + delta.a * edge.a) / Math.max(edge.b * edge.b + edge.a * edge.a, 1e-12f)).coerceIn(0f, 1f)
            val closest = delta.b(edge.d(t))
            distance = Math.min(distance, closest.b * closest.b + closest.a * closest.a)
            val p = point.b >= a[index].b
            val q = point.b < a[previous].b
            val r = edge.a * delta.b > edge.b * delta.a
            if ((p && q && r) || (!p && !q && !r)) sign = -sign
            previous = index
        }
        return sign * Math.sqrt(distance.toDouble()).toFloat()
    }
    fun b(): xy4 {
        val size = Math.max(b.c - b.a, b.d - b.b) + 0.1f
        val half = size / 2f
        return xy4((b.a + b.c) / 2f - half, (b.b + b.d) / 2f + half, size, size / 128f)
    }
    override fun toString() = "JaumGlyphShape(outline=$a, bounds=$b, portraitScale=$c, portraitOffset=$d, eyeCenter=$e, eyeSpacing=$f, eyeSize=$g)"
}
class fy4 {
    @JvmField var a = 0L
    fun a(): Double {
        a -= 7046029254386353131L
        val x = (a xor (a ushr 30)) * -4658895280553007687L
        val y = (x xor (x ushr 27)) * -7723592293110705685L
        return ((y xor (y ushr 31)) ushr 11).toDouble() / 9.007199254740992E15
    }
}
enum class f56 {
    Idle, Pressed, Dragging;
    companion object {
        @JvmField val a = Idle
        @JvmField val b = Pressed
        @JvmField val c = Dragging
        @JvmField val d = values()
    }
}
