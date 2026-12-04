package defpackage

import java.util.HashMap

// App room-list projection e from src/sources/defpackage/une.java.
// Comparator bodies are e25 case 12 followed by xc0 case 3.
abstract class une {
    companion object {
        @JvmStatic
        fun e(list: List<*>?, muted: HashMap<*, *>?, pinned: HashMap<*, *>?, hidden: Set<*>): List<*>? {
            var visible = list
            if (hidden.isNotEmpty()) {
                val filtered = ArrayList<Any?>()
                for (item in visible!!) {
                    if (!hidden.contains((item as ui2).a.a)) filtered.add(item)
                }
                visible = filtered
            }
            if (muted!!.isEmpty() && pinned!!.isEmpty()) return visible
            val result = ArrayList<ui2>(visible!!.size)
            for (item in visible) {
                val row = item as ui2
                var info = row.a
                val mute = muted[info.a] as Boolean?
                if (mute != null) info = j72.a(info, mute, null, 32255)
                val pin = pinned!![info.a] as wi2?
                if (pin != null) {
                    val pinnedAt = if (pin.a) info.k ?: pin.b else null
                    info = j72.a(info, false, pinnedAt, 31743)
                }
                result.add(ui2(info, row.b, row.c))
            }
            return result.sortedWith(Comparator { first, second ->
                val primary = java.lang.Double.compare(
                    second.a.k ?: Double.NEGATIVE_INFINITY,
                    first.a.k ?: Double.NEGATIVE_INFINITY,
                )
                if (primary != 0) primary else java.lang.Double.compare(
                    second.b?.d ?: second.a.h ?: 0.0,
                    first.b?.d ?: first.a.h ?: 0.0,
                )
            })
        }
    }
}
