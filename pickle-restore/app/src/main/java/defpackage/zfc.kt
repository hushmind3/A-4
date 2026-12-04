package defpackage

import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInWindow

// Source: src/sources/defpackage/zfc.java — viewport-visible area fraction.
class zfc {
    @JvmField var a: LayoutCoordinates? = null

    fun a(): Double {
        val node = a ?: return 0.0
        if (!node.isAttached) return 0.0
        val size = node.size
        val width = size.width.toDouble()
        val height = size.height.toDouble()
        if (width <= 0.0 || height <= 0.0) return 0.0
        val rect = node.boundsInWindow(clipBounds = true)
        val dx = (rect.right - rect.left).toDouble()
        val safeWidth = if (dx < 0.0) 0.0 else dx
        val dy = (rect.bottom - rect.top).toDouble()
        val safeHeight = if (dy >= 0.0) dy else 0.0
        return (safeWidth * safeHeight) / (width * height)
    }
}
