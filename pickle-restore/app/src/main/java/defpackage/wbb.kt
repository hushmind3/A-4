package defpackage

class wbb(@JvmField val a: String) : jcb {
    override fun a(): String = "request_handoff"
    override fun b(): Map<*, *> = mapOf("name" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is wbb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "RequestHandoff(name=$a)"
}
