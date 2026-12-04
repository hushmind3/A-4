package defpackage

import java.util.Locale

/** Original s32.java: type of an opened triple-backtick/tilde fence. */
enum class s32 {
    CARD, CODE;
    companion object {
        @JvmField val a = CARD
        @JvmField val b = CODE
    }
}

/** Original t32.java: stack element, intentionally without value-style equals. */
class t32(@JvmField val a: r32, @JvmField val b: s32)

/**
 * Source: original u32.java b(String), checked against u32.smali.
 * Only the app-owned markdown fence stack is extracted from mixed u32's
 * independent JSON-spread functions.
 */
class ChatMarkdownFenceTracker {
    @JvmField val a = ArrayList<t32>()

    fun b(line: String): s32? {
        val trimmed = line.trim()
        val marker = trimmed.firstOrNull() ?: return null
        if (marker != '`' && marker != '~') return null
        val count = trimmed.takeWhile { it == marker }.length
        if (count < 3) return null
        val info = trimmed.substring(count).trim().lowercase(Locale.ROOT)
        val fence = r32(marker, count, info)
        val top = a.lastOrNull()

        if (top != null) {
            val previous = top.a
            if (marker == previous.a && count >= previous.b && info.isEmpty()) {
                a.removeAt(a.lastIndex)
                return top.b
            }
            if (previous.c != "card" &&
                (info.isEmpty() || marker != previous.a || count < previous.b)) {
                return null
            }
        }

        val mode = if (info == "card" && top?.b != s32.b) s32.a else s32.b
        a.add(t32(fence, mode))
        return mode
    }
}
