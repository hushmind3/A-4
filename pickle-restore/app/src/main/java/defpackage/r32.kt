package defpackage

/**
 * Kotlin restoration of the chat markdown fence and speech-markup sanitizer model.
 * Source and branch18 snapshot SHA: 159acf855ed45b8f7239f4f7f48424331c061e0e.
 */
class r32(@JvmField val a: Char, @JvmField val b: Int, @JvmField val c: String?) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is r32) return false
        return a == other.a && b == other.b && c!!.equals(other.c)
    }

    override fun hashCode(): Int = c!!.hashCode() +
        (Integer.hashCode(b) + Character.hashCode(a) * 31) * 31

    override fun toString(): String = "ChatMarkdownFence(marker=$a, count=$b, info=$c)"

    companion object {
        @JvmField val d: Regex = Regex("</?bubble>")
        @JvmField val e: Regex = Regex("<[^<>]*>")
        @JvmField val f: Regex = Regex(" (?:\\[(?:pause|long-pause|hum-tune|laugh|chuckle|giggle|cry|breath|inhale|exhale|read_book on|read_book off|fart|silent)\\]|\\[[a-z_]+=[^\\[\\]\\n]{1,120}\\])|(?:\\[(?:pause|long-pause|hum-tune|laugh|chuckle|giggle|cry|breath|inhale|exhale|read_book on|read_book off|fart|silent)\\]|\\[[a-z_]+=[^\\[\\]\\n]{1,120}\\]) |(?:\\[(?:pause|long-pause|hum-tune|laugh|chuckle|giggle|cry|breath|inhale|exhale|read_book on|read_book off|fart|silent)\\]|\\[[a-z_]+=[^\\[\\]\\n]{1,120}\\])")
        @JvmField val g: Regex = Regex("  +")
        @JvmField val h: CharArray = charArrayOf(' ', '\t', '\r', '\n')
    }
}
