package defpackage

import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.compositionLocalWithComputedDefaultOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.colorspace.ColorSpaces

/** Original zb5.java / yb5 discriminator 0; SDK color/local internals use public Compose APIs. */
object zb5 {
    @JvmField val a: ProvidableCompositionLocal<Color> = compositionLocalWithComputedDefaultOf {
        Color(rdc.b(Color.Black.value.toLong(), Color.White.value.toLong()).toULong())
    }

    @JvmStatic fun a(value: hob?, base: Long): Long {
        val source = value!!
        if (source !is gob) {
            if (source is fob) {
                val color = Color(base.toULong())
                return color.copy(alpha = color.alpha * source.a.toFloat()).value.toLong()
            }
            throw NoWhenBranchMatchedException()
        }
        val dark = source.e
        val color = if (dark != null && rdc.a()) dark else source
        return Color(color.a.toFloat(), color.b.toFloat(), color.c.toFloat(), color.d.toFloat(),
            ColorSpaces.Srgb).value.toLong()
    }
}
