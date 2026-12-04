package defpackage

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.spring

/**
 * Original src/sources/defpackage/o22.java: spring specification parameters
 * (damping ratio, stiffness). Original a() called the official spring().
 */
class o22(
    @JvmField val a: Double,
    @JvmField val b: Double,
) {
    @JvmField
    val c: Double = Math.pow(6.283185307179586 / a, 2.0)

    fun a(): AnimationSpec<Float> = spring(b.toFloat(), c.toFloat())
}
