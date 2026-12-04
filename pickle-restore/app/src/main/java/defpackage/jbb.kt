package defpackage

class jbb(@JvmField val a: String) : jcb {
    override fun a(): String = "mark_seen"
    override fun b(): Map<*, *> = mapOf("flag" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is jbb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "MarkSeen(flag=$a)"
}
