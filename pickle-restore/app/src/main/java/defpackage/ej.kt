package defpackage

import java.util.HashMap
import java.util.HashSet
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * App roles of src/sources/defpackage/ej.java: fields, constructor, d and g.
 * The R8-merged AnchoredDraggableState implementation is library-owned.
 * Other app methods are still in the original corpus; no substitute bodies.
 */
class ej {
    @JvmField var a: Any? = emptyList<Any?>()
    @JvmField var b: Any? = HashMap<Any?, Any?>()
    @JvmField var c: Any? = HashMap<Any?, Any?>()
    @JvmField var d: Any? = HashSet<Any?>()
    @JvmField var e: Any? = MutableStateFlow<Any?>(a)
    @JvmField var f: Any? = e
    @JvmField var g: Any? = MutableStateFlow<Any?>(0)
    @JvmField var h: Any? = g
    @JvmField var i: Any? = MutableStateFlow<Any?>(false)
    @JvmField var j: Any? = i
    @JvmField var k: Any? = null
    @JvmField var l: Any? = null
    @JvmField var m: Any? = null

    fun d(room: String): ui2? {
        val projected = une.e(a as List<*>?, b as HashMap<*, *>?, c as HashMap<*, *>?, emptySet<Any?>())
        for (item in projected!!) {
            val row = item as ui2
            if (row.a.a == room) return row
        }
        return null
    }

    @Suppress("UNCHECKED_CAST")
    fun g() {
        val projected = une.e(a as List<*>?, b as HashMap<*, *>?, c as HashMap<*, *>?, d as HashSet<*>)
        (e as MutableStateFlow<Any?>).value = projected
        val callback = l as Function1<Any?, Any?>?
        if (callback != null) callback.invoke(projected)
        val counted = ArrayList<ui2>()
        for (item in projected!!) {
            val row = item as ui2
            val info = row.a
            if (c72.a.contains(info.b) && !info.j) counted.add(row)
        }
        var unread = 0
        for (row in counted) unread += row.c
        val unreadFlow = g as MutableStateFlow<Any?>
        if ((unreadFlow.value as Number).toInt() != unread) unreadFlow.value = unread
        var extraUnread = false
        if (projected.isNotEmpty()) {
            for (item in projected) {
                if ((item as ui2).a.o) {
                    extraUnread = true
                    break
                }
            }
        }
        val extraFlow = i as MutableStateFlow<Any?>
        if (extraFlow.value as Boolean != extraUnread) extraFlow.value = extraUnread
    }
}
