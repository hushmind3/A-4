package defpackage

import kotlinx.coroutines.flow.MutableStateFlow

/** App parts of original zk7: overlay registry (12), callback captures
 * (10/11), and mirror observation filter (24). SDK methods stay in the
 * original reference; the former SDK pda consumers are no longer app code.
 */
class zk7 {
    @JvmField val a: Int
    @JvmField var b: Any? = null
    @JvmField var c: Any? = null

    constructor(kind: Int) {
        a = kind
        b = MutableStateFlow<Any?>(emptyMap<String, j98>())
        c = HashSet<Any?>()
    }
    constructor(kind: Int, unused: Boolean) { a = kind }
    constructor(room: String?, tables: Set<*>) { a = 24; b = tables; c = room }

    fun B(name: String?, values: Map<*, *>?): Boolean {
        val slot = ((b as v0b).value as Map<*, *>)[name] as j98? ?: return false
        slot.b.value = values
        slot.a.value = true
        return true
    }
    fun C(name: String): Boolean {
        val slot = ((b as v0b).value as Map<*, *>)[name] as j98? ?: return false
        return slot.a.value as Boolean
    }
    fun u(names: Set<*>) {
        val state = b as v0b
        val old = state.value as Map<*, *>
        val next = LinkedHashMap<Any?, j98>(maxOf((names.size / 0.75f + 1).toInt(), 16))
        for (name in names) {
            name as String?
            next[name] = old[name] as j98? ?: j98()
        }
        state.value = next
    }
    fun w(name: String): Boolean {
        val slot = ((b as v0b).value as Map<*, *>)[name] as j98? ?: return false
        slot.a.value = false
        return true
    }
}

/** Original j98.java, app overlay visibility and binding state. */
class j98 {
    @JvmField val a: v0b = MutableStateFlow<Any?>(false)
    @JvmField val b: v0b = MutableStateFlow<Any?>(emptyMap<Any?, Any?>())
}
