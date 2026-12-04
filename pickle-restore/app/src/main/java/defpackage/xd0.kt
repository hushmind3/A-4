package defpackage

import kotlinx.coroutines.flow.MutableStateFlow

/** Original xd0.java: app transition tracker and case-3 pair of observable slots.
 * The merged Firebase, Places and media SDK roles remain reference-only.
 */
class xd0 {
    @JvmField var a = 0L
    @JvmField var b: Any? = null
    @JvmField var c: Any? = null

    /** Original case 3, used by hz5's default tracker holder. */
    constructor(@Suppress("UNUSED_PARAMETER") kind: Int) {
        b = MutableStateFlow<Any?>(null)
        c = MutableStateFlow<Any?>(null)
    }

    constructor(revision: Long, values: Map<*, *>) {
        a = revision
        b = values
    }

    /** Original i: retain only animations newer than the captured revision. */
    @Suppress("UNCHECKED_CAST")
    fun i(name: String, animation: s2c) {
        if (animation.c <= a) return
        val updates = c as HashMap<String, s2c>? ?: HashMap<String, s2c>(2).also { c = it }
        updates[name] = animation
    }
}
