package defpackage

import androidx.compose.runtime.mutableStateOf

// Source: src/sources/defpackage/pz5.java. No changes to state defaults.
class pz5 {
    @JvmField val a: lr7 = mutableStateOf<Any?>(null)
    @JvmField val b: LinkedHashMap<String, nz5> = LinkedHashMap()

    fun a(key: String, node: androidx.compose.ui.layout.LayoutCoordinates?, offset: Double) {
        val existing = b[key]
        if (existing != null) {
            existing.a = node
            existing.b = offset
        } else {
            val created = nz5()
            created.a = node
            created.b = offset
            b[key] = created
        }
    }
}
