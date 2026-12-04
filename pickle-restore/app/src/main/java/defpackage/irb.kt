package defpackage

import java.util.concurrent.atomic.AtomicBoolean

/**
 * Kotlin restoration of the LiveKit transcript state holder.
 * Source and branch18 snapshot SHA: 5ac0485fec7efd92f4afb52e3e079e3f3b69504b.
 */
class irb(@JvmField val a: ec3) {
    @JvmField var b: k11? = null
    @JvmField var e: String? = null
    @JvmField var f: String? = null
    @JvmField val c: AtomicBoolean = AtomicBoolean(false)
    @JvmField val d: Any = Any()
    @JvmField var g: StringBuilder = StringBuilder()

    companion object {
        @JvmField val h: Regex = Regex("<[^<>]*>")
        @JvmField val i: Regex = Regex(" (?:\\[(?:pause|long-pause|hum-tune|laugh|chuckle|giggle|cry|breath|inhale|exhale|read_book on|read_book off|fart|silent)\\]|\\[[a-z_]+=[^\\[\\]\\n]{1,120}\\])|(?:\\[(?:pause|long-pause|hum-tune|laugh|chuckle|giggle|cry|breath|inhale|exhale|read_book on|read_book off|fart|silent)\\]|\\[[a-z_]+=[^\\[\\]\\n]{1,120}\\]) |(?:\\[(?:pause|long-pause|hum-tune|laugh|chuckle|giggle|cry|breath|inhale|exhale|read_book on|read_book off|fart|silent)\\]|\\[[a-z_]+=[^\\[\\]\\n]{1,120}\\])")
        @JvmField val j: Regex = Regex("  +")
    }
}
