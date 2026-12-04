package defpackage

// Original wf.java, app-owned Soniox parser branch (v96 constructor).
// R8 merged unrelated Tink and PlayCore classes into wf; use official SDKs for those.
class wf(firstMessage: v96?) : a34 {
    @JvmField val a: Int = 4
    @JvmField val b: String? = firstMessage?.i()

    override fun a(): w24 = w24.TOKENS
    override fun b(): String = ""
    override fun c(): String = """{"type":"keepalive"}"""
    override fun d(): String? = b

    override fun parse(response: String?): List<u24> {
        val root = q96.b(response!!) ?: return emptyList()
        val error = root.h("error_code")?.c()?.toInt()
        if (error != null) {
            val message = root.h("error_message")?.e() ?: ""
            return listOf(o24("soniox $error $message", error in we9.a))
        }

        val events = ArrayList<u24>()
        val interim = StringBuilder()
        val tokens = root.h("tokens")?.b()
        for (token in tokens.orEmpty()) {
            val text = token.h("text")?.e() ?: continue
            if (text == "<end>" || text == "<fin>") continue
            if (token.h("is_final")?.f() == true) {
                events.add(p24(token.h("start_ms")?.c()?.toInt(), token.h("end_ms")?.c()?.toInt(), text))
            } else {
                interim.append(text)
            }
        }
        if (tokens != null) events.add(s24(interim.toString()))
        root.h("total_audio_proc_ms")?.c()?.let { events.add(t24(it.toInt())) }
        root.h("final_audio_proc_ms")?.c()?.let { events.add(q24(it.toInt())) }
        if (root.h("finished")?.f() == true) events.add(r24.a)
        return events
    }
}
