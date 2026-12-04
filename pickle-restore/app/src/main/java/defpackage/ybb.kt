package defpackage

class ybb(@JvmField val b: String, @JvmField val a: Int, @JvmField val c: Boolean) : jcb {
    override fun a(): String = "start_focus_session"
    override fun b(): Map<*, *> = mapOf("minutes" to s96(a.toDouble()), "title" to u96(b), "block_apps" to p96(c))
    override fun equals(other: Any?): Boolean = this === other || (other is ybb && a == other.a && b == other.b && c == other.c)
    override fun hashCode(): Int = ((a.hashCode() * 31 + b.hashCode()) * 31 + java.lang.Boolean.hashCode(c))
    override fun toString(): String = "StartFocusSession(minutes=$a, title=$b, blockApps=$c)"
}
