package defpackage

class zbb(@JvmField val a: String, @JvmField val b: Boolean) : jcb {
    override fun a(): String = "toggle_scheduled_action"
    override fun b(): Map<*, *> = mapOf("name" to u96(a), "paused" to p96(b))
    override fun equals(other: Any?): Boolean = this === other || (other is zbb && a == other.a && b == other.b)
    override fun hashCode(): Int = (a.hashCode() * 31 + java.lang.Boolean.hashCode(b))
    override fun toString(): String = "ToggleScheduledAction(name=$a, paused=$b)"
}
