package defpackage

/** Typed native representation of app-owned uqb mode 6 from original source. */
class JaumMotionFrames(
    @JvmField val b: Int,
    @JvmField val c: FloatArray,
    @JvmField val d: FloatArray,
    @JvmField val e: FloatArray,
    @JvmField val f: FloatArray
) {
    /** Original uqb.B: cyclic interpolation indexes and fractional frame. */
    fun B(seconds: Double, fps: Float): MotionFrameSelection {
        var phase = (seconds * fps.toDouble()) % b.toDouble()
        if (phase < 0.0) phase += b.toDouble()
        val start = Math.min(phase.toInt(), b - 1)
        return MotionFrameSelection(start, (start + 1) % b, (phase - start).toFloat())
    }

    companion object {
        /** Original uqb.F, with je3.c replaced by its exact interpolation formula. */
        @JvmStatic fun F(clip: JaumMotionFrames, start: Int, end: Int, t: Float, component: Int): Float {
            val current = clip.c[start * 8 + component]
            val next = clip.c[end * 8 + component]
            return (next - current) * t + current
        }

        /** Original uqb.G: 5 components per eye frame. */
        @JvmStatic fun G(clip: JaumMotionFrames, start: Int, end: Int, t: Float, component: Int): Float {
            val current = clip.d[start * 5 + component]
            val next = clip.d[end * 5 + component]
            return (next - current) * t + current
        }
    }
}

/** The original generic ltb triple contains (start, next, alpha). */
data class MotionFrameSelection(@JvmField val a: Int, @JvmField val b: Int, @JvmField val c: Float) {
    override fun toString(): String = "($a, $b, $c)"
}
