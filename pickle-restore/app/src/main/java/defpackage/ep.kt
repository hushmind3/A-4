package defpackage

import androidx.compose.runtime.DisposableEffectResult

/**
 * Original src/sources/defpackage/ep.java: disposal callback. lx1 constructs
 * case 6 when the chat surface leaves composition, cancelling its jobs and
 * snapping the fade animation back to zero.
 */
class ep(
    @JvmField val a: Int,
    @JvmField val b: Any?,
    @JvmField val c: Any?,
) : DisposableEffectResult {
    override fun dispose() {
        when (a) {
            6 -> {
                val controller = b as c62
                controller.x = null
                controller.w?.cancel(null)
                controller.w = null
                controller.J?.cancel(null)
                controller.J = null
                val surface = controller.o
                if (surface != null) {
                    qce.f(controller.b!!, null, null, an2(surface.a, null, 1), 3)
                }
                val renderer = c as zl3
                if (renderer.b === controller) renderer.b = null
            }
            else -> throw IllegalStateException("ep case $a is not restored")
        }
    }
}
