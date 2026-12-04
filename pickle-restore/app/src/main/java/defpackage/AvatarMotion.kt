package defpackage

import kotlin.math.*

// u36 / s36 / t36: activity crossfade and prop spring state.
data class u36(@JvmField val a: Float, @JvmField val b: Float,
               @JvmField val c: Float, @JvmField val d: Float,
               @JvmField val e: Float, @JvmField val f: Float,
               @JvmField val g: Float) {
    constructor() : this(0.22f, 0.5f, 0.62f, 0.55f, 0.16f, 0.24f, 0.72f)
    override fun toString() = "Transition(blend=$a, popResponse=$b, popDamping=$c, fromScale=$d, appear=$e, fade=$f, toScale=$g)"
}
class s36(@JvmField val a: String, @JvmField var b: Float)
class t36(@JvmField val a: String, @JvmField var c: Float, @JvmField var d: Float,
          @JvmField var e: Float, @JvmField var f: Float, mask: Int) {
    @JvmField var b = true
    @JvmField var g = 0f
    @JvmField var h = if (mask and 128 != 0) 0f else Float.POSITIVE_INFINITY
}
enum class e66(@JvmField val a: String) { None(""), Character("character"), User("user") }
