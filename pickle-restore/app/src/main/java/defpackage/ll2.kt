package defpackage

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInWindow

/** Original ll2.java / ll2.smali: attached photo bounds used for touch acceptance. */
class ll2 {
    @JvmField val a = LinkedHashMap<ml2, LayoutCoordinates>()

    fun a(point: Long): Boolean {
        val attached = a.values.filter { it.isAttached }
        if (attached.isEmpty()) return true
        val position = Offset(Float.fromBits((point shr 32).toInt()), Float.fromBits(point.toInt()))
        for (node in attached) {
            if (node.boundsInWindow(clipBounds = true).contains(position)) return true
        }
        return false
    }
}
