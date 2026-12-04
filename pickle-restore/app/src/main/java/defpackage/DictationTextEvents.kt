package defpackage

/** App-owned portions of x1f.b/c/e and b34 case 0. */
internal object DictationTextEvents {
    fun whitespace(cp: Int): Boolean = Character.isWhitespace(cp) || Character.isSpaceChar(cp)

    private fun spaceSeparated(cp: Int): Boolean =
        cp !in 3584 until 3840 && cp !in 4096 until 4256 &&
        cp !in 6016 until 6144 && cp !in 12288 until 12544 &&
        cp !in 13312 until 19904 && cp !in 19968 until 40960 &&
        cp !in 63744 until 64256 && cp !in 65280 until 65520

    fun join(incoming: String, accumulated: String, boundary: Boolean): String {
        if (!boundary || accumulated.isEmpty() || incoming.isEmpty()) return accumulated + incoming
        val left = accumulated.codePointBefore(accumulated.length)
        val right = incoming.codePointAt(0)
        return if (whitespace(left) || whitespace(right) || !spaceSeparated(left) || !spaceSeparated(right))
            accumulated + incoming else accumulated + " " + incoming
    }

    // Preserve event order, anchor updates, held replay and last terminal event.
    // PCM length is sampled per event, not once per response.
    fun accept(state: y24, events: List<*>, pcmLength: () -> Int, finishing: Boolean): w14? {
        var end: w14? = null
        for (raw in events) {
            val event = raw as u24?
            when (event) {
                is p24 -> {
                    val text = event.a!!
                    val limit = pcmLength()
                    val start = event.b?.let { state.a(it, limit) }
                    val stop = event.c?.let { state.a(it, limit) }
                    // Smali cond_46 skips coverage/replay updates for empty tokens.
                    if (state.b == w24.TOKENS && text.isEmpty()) continue
                    when (state.b) {
                        w24.SEGMENTS -> {
                            state.c = join(text, state.c, true)
                            if (stop != null) {
                                val anchor = v24(state.c, maxOf(state.h.b, stop), true)
                                state.h = anchor
                                state.i = anchor
                            }
                        }
                        w24.TOKENS -> if (text.isNotEmpty()) {
                            val boundary = state.j || whitespace(text.codePointAt(0)) ||
                                state.c.isEmpty() || whitespace(state.c.codePointBefore(state.c.length))
                            if (start != null) {
                                val anchor = v24(state.c, maxOf(state.h.b, start), boundary)
                                state.h = anchor
                                if (boundary) state.i = anchor
                            }
                            state.c = join(text, state.c, state.j)
                            state.j = false
                        }
                    }
                    (stop ?: start)?.let { state.f = maxOf(state.f, it) }
                    if (text.isNotEmpty()) state.k = true
                    state.d()
                }
                is s24 -> {
                    val text = event.a!!
                    state.d = text
                    if (text.isNotEmpty()) state.k = true
                    state.d()
                }
                is t24 -> {
                    state.g = maxOf(state.g, state.a(event.a, pcmLength()))
                    state.d()
                }
                is q24 -> {
                    state.f = maxOf(state.f, state.a(event.a, pcmLength()))
                    state.d()
                }
                is r24 -> if (finishing) {
                    state.l = null
                    end = w14("finished", true, true)
                }
                is o24 -> end = w14(event.a!!, event.b, false)
                else -> throw NoWhenBranchMatchedException()
            }
        }
        return end
    }
}
