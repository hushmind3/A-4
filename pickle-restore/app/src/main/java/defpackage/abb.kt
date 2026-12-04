package defpackage

class abb(@JvmField val a: String) : jcb {
    override fun a(): String = "delete_scheduled_action"
    override fun b(): Map<*, *> = mapOf("name" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is abb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "DeleteScheduledAction(name=$a)"
}
