package defpackage

import java.util.HashMap
import java.util.HashSet
import java.util.LinkedHashMap
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Original: src/sources/defpackage/hr1.java (classes.dex).
 *
 * hr1 is an R8 merge. The app-facing constructor `hr1(ye3)` backs the
 * dictation session's presence/counter source; the Media3/CameraX constructors
 * and their GL/render methods are library code and are not ported.
 */
class hr1(scope: ye3) {
    @JvmField
    val b: ye3 = scope

    @JvmField
    var a: Boolean = false

    @JvmField
    var c: Any? = null

    @JvmField
    val d: v0b = MutableStateFlow<Any?>(0L)

    @JvmField
    val e: StateFlow<Any?> = d.asStateFlow()

    @JvmField
    val f: mk4 = mk4(1)

    @JvmField
    val g: HashMap<Any?, Any?> = HashMap()

    @JvmField
    val X: HashMap<Any?, Any?> = HashMap()

    @JvmField
    val Y: LinkedHashMap<Any?, Any?> = LinkedHashMap()

    @JvmField
    val Z: HashSet<Any?> = HashSet()

    /** Original hr1.a: bump the counter state. */
    fun a() {
        d.value = (d.value as Number).toLong() + 1L
    }

    /** Original hr1.c: current counter for a kind, or 0. */
    fun c(str: String): Int {
        val value = X[str] as? Int
        return value ?: 0
    }
}
