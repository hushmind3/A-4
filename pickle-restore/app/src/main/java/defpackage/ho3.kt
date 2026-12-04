package defpackage

import kotlin.math.roundToInt

// Original ho3.java: Deepgram segment parser. Local JSON only.
class ho3 : a34 {
    companion object {
        @JvmField val a = ho3()
        @JvmField val b = w24.SEGMENTS
    }

    override fun a(): w24 = b
    override fun b(): String = """{"type":"CloseStream"}"""
    override fun c(): String = """{"type":"KeepAlive"}"""
    override fun d(): String? = null

    override fun parse(response: String?): List<u24> {
        val root = q96.b(response!!) ?: return emptyList()
        return when (root.h("type")?.e()) {
            "Results" -> {
                val text = root.h("channel")?.h("alternatives")?.b()
                    ?.firstOrNull()?.h("transcript")?.e() ?: ""
                val start = root.h("start")?.c()
                val duration = root.h("duration")?.c()
                val startMs = if (start != null && duration != null) (start * 1000.0).roundToInt() else null
                val endMs = if (start != null && duration != null) ((start + duration) * 1000.0).roundToInt() else null
                val events = ArrayList<u24>()
                if (root.h("is_final")?.f() == true) {
                    events.add(p24(startMs, endMs, text))
                    events.add(s24(""))
                } else {
                    events.add(s24(text))
                }
                if (endMs != null) events.add(t24(endMs))
                events
            }
            "Metadata" -> listOf(r24.a)
            else -> emptyList()
        }
    }
}
