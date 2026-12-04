package defpackage

class fbb(@JvmField val a: String) : jcb {
    override fun a(): String = "invite_code_use"
    override fun b(): Map<*, *> = mapOf("code" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is fbb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "InviteCodeUse(code=$a)"
}
