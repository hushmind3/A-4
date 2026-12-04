package defpackage

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

import java.util.HashSet
import java.util.LinkedHashMap
import java.util.ListIterator

/**
 * Original: src/sources/defpackage/gz1.java
 * Conversation/message state, event handling, and state projection transcription.
 */
class gz1(
    @JvmField val a: CoroutineScope,
    initialRoom: String,
    owner: () -> hq1
) {
    @JvmField val b: MutableStateFlow<dz1> = MutableStateFlow(dz1(initialRoom, null, 4194302))
    @JvmField val c: StateFlow<dz1> = b
    @JvmField val d: jq1 = jq1(a, owner)
    @JvmField val e: suspend (Double) -> Unit = { seconds ->
        delay((kotlin.math.max(seconds, 0.0) * 1000.0).toLong())
    }
    @JvmField var f: List<cz1> = emptyList()
    @JvmField var g: Boolean = false
    @JvmField var h: Job? = null
    @JvmField var i: sm2? = null
    @JvmField var j: q92? = null
    @JvmField var k: ie3? = null
    @JvmField var l: Int = 200
    @JvmField var m: Boolean = false
    @JvmField var n: Pair<Int, q32>? = null
    @JvmField var o: String? = null
    @JvmField var p: Job? = null
    @JvmField val q: HashSet<String> = HashSet()
    @JvmField var r: Boolean = false
    @JvmField var s: Job? = null
    @JvmField var t: Job? = null

    fun a(event: rz1) {
        if (event is pz1) {
            m = false
            c()
            if (event.a) {
                q.clear()
                r()
                p(dz1.a(g(), null, null, null, null, null, false, false, null, 0, 0, 0,
                    null, false, false, null, true, null, if (g) g().r else null,
                    null, null, false, null, 3964927))
                g = true
                b()
                return
            }
            g = false
            if (g().o != null) {
                p(dz1.a(g(), null, null, null, null, null, false, false, null, 0, 0, 0,
                    null, false, false, null, false, null, null, null, null, false, null, 4063231))
                return
            }
            if (q.isEmpty()) {
                p(dz1.a(g(), null, null, null, null, null, false, false, null, 0, 0, 0,
                    null, false, false, null, false, null, null, null, null, false, null, 3964927))
            } else {
                r = true
                s = a.launch { fz1(this@gz1, 3)() }
            }
            return
        }

        if (event is kz1) {
            b()
            val text = event.b ?: ""
            val progress: eq1? = when (event.a) {
                "thinking" -> if (event.c) dq1.a else bq1.a
                "tool" -> cq1(text)
                "retrying" -> aq1(text)
                else -> null
            }
            p(dz1.a(g(), null, null, null, null, null, false, false, null, 0, 0, 0,
                null, false, false, null, false, null, progress, null, null, false, null, 4063231))
            return
        }

        if (event is oz1) {
            c()
            m = false
            val previous = n
            val builder = if (previous == null || previous.first != event.a)
                q32() else previous.second
            val index = event.a
            n = Pair(index, builder)
            val before = g()
            val trailing = builder.c
            val pending = builder.b
            val incoming = builder.a
            incoming.append(event.b)
            var cutoff = incoming.lastIndexOf("<")
            if (cutoff < 0 || incoming.indexOf(">", cutoff) >= 0) cutoff = incoming.length
            if (cutoff > 0) {
                val converted = incoming.substring(0, cutoff)
                pending.append(r32.e.replace(converted, ""))
                incoming.delete(0, cutoff)
            }

            var end = pending.length
            var lastSeen = 0
            val matches = r32.f.findAll(pending).iterator()
            while (true) {
                if (!matches.hasNext()) {
                    // Original gz1.java: the fallback runs only on iterator exhaustion,
                    // not after a terminal regex match that breaks the loop.
                    val open = pending.lastIndexOf("[")
                    if (open >= lastSeen && pending.indexOf("]", open) < 0 &&
                        pending.indexOf("\n", open) < 0) {
                        end = if (open <= lastSeen) open
                        else if (pending[open - 1] == ' ') open - 1 else open
                    } else if (end > lastSeen && pending[end - 1] == ' ') {
                        end -= 1
                    }
                    break
                }
                val match = matches.next()
                val next = match.range.last + 1
                if (next == end) {
                    val group = match.value
                    if (group.isEmpty()) throw NoSuchElementException("Char sequence is empty.")
                    // The original skips the lastSeen update for space-prefixed matches.
                    if (group[0] == ' ') continue
                    if (group.last() != ' ') {
                        end = match.range.first
                        break
                    }
                }
                lastSeen = next
            }
            if (end > 0) {
                val section = pending.substring(0, end)
                q32.a(trailing, r32.f.replace(section, ""))
                pending.delete(0, end)
            }
            val visible = StringBuilder(trailing)
            q32.a(visible, r32.f.replace(pending.toString() + incoming, ""))
            p(dz1.a(before, null, null, null, null, null, false, false, null, 0, 0, 0,
                null, false, false, ez1(index, visible.toString().trim()),
                false, null, null, null, null, false, null, 4145151))
            return
        }

        if (event is lz1) {
            val already = f.any { java.util.Objects.equals(it.a, event.b) }
            val messageKind = event.e
            val id = requireNotNull(event.b) { "Assistant event missing id" }
            if (java.util.Objects.equals(messageKind, "chat") && !already) {
                q.add(id)
                r()
            }
            if (g().o == null) return
            val inputText = requireNotNull(event.c) { "Assistant event missing text" }
            val output = if (java.util.Objects.equals(messageKind, "chat")) fle.a(inputText) else {
                val raw = VoiceMarkupSanitizer.strip(inputText)
                if (!raw.contains("  ")) raw.trim()
                else r32.g.replace(raw, " ").trim()
            }
            if (output.isEmpty() && requireNotNull(event.f).isEmpty() && requireNotNull(event.g).isEmpty() && requireNotNull(event.h).isEmpty()) {
                d()
                return
            }
            if (already) {
                d()
                return
            }
            o = id
            p?.cancel(null)
            p = a.launch { fz1(this@gz1, 0)() }
            return
        }

        if (event !is mz1) {
            if (event is nz1) {
                if (java.util.Objects.equals(g().s?.a, event.a)) f()
                return
            }
            if (event is qz1) return
            throw NoWhenBranchMatchedException()
        }

        val message = requireNotNull(event.a) { "Partial assistant event missing item" }
        if (f.any { java.util.Objects.equals(it.a, message.b) }) return
        if (g().s != null && java.util.Objects.equals(i, message)) {
            h?.cancel(null)
            h = a.launch { fz1(this@gz1, 1)() }
            return
        }
        val parsed = fle.d(message) ?: return
        h?.cancel(null)
        h = a.launch { fz1(this@gz1, 1)() }
        val existing = g().s
        if (existing != null && java.util.Objects.equals(existing.a, parsed.a)) {
            val oldCount = existing.n?.size ?: 0
            if (oldCount >= (parsed.n?.size ?: 0)) return
        }
        val live = cz1.a(parsed, null, null, null, null, null, null, null, null, null,
            g72.LIVE, null, null, -1, 29)
        i = message
        p(dz1.a(g(), null, null, null, null, ArrayList(f).apply { add(live) }, false, false, null,
            0, 0, 0, null, false, false, null, false, null, null, live, null, false,
            null, 3932143))
        n()
    }

    fun b() {
        t?.cancel(null)
        t = a.launch { fz1(this@gz1, 2)() }
    }

    fun c() {
        r = false
        s?.cancel(null)
        s = null
    }

    fun d() {
        n = null
        o = null
        p?.cancel(null)
        p = null
        if (g().o != null) {
            p(dz1.a(g(), null, null, null, null, null, false, false, null,
                0, 0, 0, null, false, false, null, false, null, null, null, null,
                false, null, 4177919))
        }
    }

    fun e() {
        c()
        t?.cancel(null)
        t = null
        g = false
        p(dz1.a(g(), null, null, null, null, null, false, false, null,
            0, 0, 0, null, false, false, null, false, null, null, null, null,
            false, null, 3964927))
    }

    fun f() {
        h?.cancel(null)
        h = null
        i = null
        if (g().s == null) return
        p(dz1.a(g(), null, null, null, null, f, false, false, null,
            0, 0, 0, null, false, false, null, false, null, null, null, null,
            false, null, 3932143))
        n()
    }

    fun g(): dz1 = b.value

    fun h(): cz1? {
        val iter = f.listIterator(f.size)
        while (iter.hasPrevious()) {
            val item = iter.previous()
            if (item.b()) return item
        }
        return null
    }

    fun i(): String {
        val context = g().c
        if (context != null && context.b == "character_direct" && !context.i) {
            val address = context.d?.f?.takeIf { it.isNotEmpty() }
            if (address != null) return address
        }
        return g().a
    }

    fun j(): j72? = g().c

    fun k(): Boolean {
        val context = g().c
        if (context != null) return context.b == "character"
        val state = g()
        return state.d == null || state.b == null || java.util.Objects.equals(state.b, state.d)
    }

    fun l(room: String, selected: Boolean) {
        if (room != g().b || g().m == selected) return
        p(dz1.a(g(), null, null, null, null, null, false, false, null,
            0, 0, 0, null, selected, false, null, false, null, null, null, null,
            false, null, 4190207))
        n()
    }

    fun m(selected: Boolean) {
        if (g().n == selected) return
        p(dz1.a(g(), null, null, null, null, null, false, false, null,
            0, 0, 0, null, false, selected, null, false, null, null, null, null,
            false, null, 4186111))
        n()
    }

    fun n() {
        val state = g()
        val messages = state.e
        val context = state.c
        val type = context?.b ?: if (k()) "character" else ""
        val closed = context?.i ?: false
        val lastSequence = state.k
        val duration = state.l
        val hidden = state.m
        val reveal = state.n
        val supported = type == "direct" || type == "character" || type == "character_direct"
        val projection: Map<String, Any?> = if (closed || !supported) {
            emptyMap<String, Any?>()
        } else {
            val map = LinkedHashMap<String, Any?>()
            for (message in messages as List<cz1>) {
                if (message.b() && message.b == bz1.USER &&
                    !java.util.Objects.equals(message.f, false) && java.util.Objects.equals(message.I, "pending")) {
                    map[message.a] = if (reveal && !hidden) hy1.a else iy1.a
                }
            }
            val reverse = (messages as List<cz1>).listIterator(messages.size)
            var newest: cz1? = null
            var older: cz1? = null
            while (reverse.hasPrevious()) {
                val message = reverse.previous()
                if (!message.b()) continue
                if (message.b != bz1.USER || java.util.Objects.equals(message.f, false)) break
                if (newest == null) newest = message
                else {
                    val sequence = message.i
                    if ((sequence ?: Int.MAX_VALUE) <= lastSequence) {
                        older = message
                        break
                    }
                }
            }
            if (newest != null) {
                val seq = newest.i
                val status = newest.I
                if (!java.util.Objects.equals(status, "failed")) {
                    when {
                        java.util.Objects.equals(status, "pending") ->
                            map[newest.a] = if (reveal && !hidden) hy1.a else iy1.a
                        seq == null || seq > lastSequence -> map[newest.a] = gy1.a
                        else -> map[newest.a] = jy1(duration)
                    }
                    if (seq != null) map[older!!.a] = jy1(duration)
                } else if (seq != null && duration != null &&
                    duration > newest.d && older != null) {
                    map[older.a] = jy1(duration)
                }
            }
            map
        }
        if (projection == state.t) return
        p(dz1.a(g(), null, null, null, null, null, false, false, null,
            0, 0, 0, null, false, false, null, false, null, null, null,
            projection, false, null, 3670015))
    }

    fun o(value: String) {
        if (java.util.Objects.equals(g().v, value)) return
        p(dz1.a(g(), null, null, null, null, null, false, false, null,
            0, 0, 0, null, false, false, null, false, null, null, null,
            null, false, value, 2097151))
    }

    fun p(next: dz1) {
        val old = b.value
        b.value = next
        if (old.p == next.p && java.util.Objects.equals(old.q, next.q) && java.util.Objects.equals(old.r, next.r)) {
            if (java.util.Objects.equals(old.c?.i, next.c?.i)) return
        }
        val current = g()
        val allow = current.q ?: (current.c?.i ?: false)
        d.c(gq1(current.p, current.r, allow))
    }

    fun q(event: e72) {
        val database = j ?: return
        val room = g().b ?: return
        k?.j()
        k = database.t(zk7(room, s92.c), event, h82(database, room, l, 1), y1(this, 26))
    }

    fun r() {
        val hasPending = q.isNotEmpty()
        if (g().u != hasPending) {
            p(dz1.a(g(), null, null, null, null, null, false, false, null,
                0, 0, 0, null, false, false, null, false, null, null, null, null,
                hasPending, null, 3145727))
        }
    }

    fun s() {
        k?.j()
        k = null
        j = null
        f = emptyList()
        i = null
        h?.cancel(null)
        h = null
        g = false
        d()
        q.clear()
        c()
        t?.cancel(null)
        t = null
        m = false
        p(dz1(g().a, g().v, 2097150))
    }

    fun t(room: j72) {
        if (room.a != g().b || java.util.Objects.equals(g().c, room)) return
        p(dz1.a(g(), null, null, room, null, null, false, false, null,
            0, 0, 0, null, false, false, null, false, null, null, null, null,
            false, null, 4194299))
        n()
    }
}
