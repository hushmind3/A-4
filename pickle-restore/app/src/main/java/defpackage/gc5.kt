package defpackage

import java.util.HashMap

// Source: src/sources/defpackage/gc5.java — activity result request registry.
class gc5(@Suppress("UNUSED_PARAMETER") variant: Int) {
    @JvmField val a: HashMap<String, ie9> = HashMap()

    fun a(requestCode: Int, activityId: String) {
        if (requestCode < 0) return
        val result = a.getOrPut(activityId) { ie9() }
        val previous = result.a[requestCode]
        result.a[requestCode] = (previous ?: 0) + 1
    }
}
