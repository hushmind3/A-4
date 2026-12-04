package defpackage

class ebb(@JvmField val a: String) : jcb {
    override fun a(): String = "invite_code_claim"
    override fun b(): Map<*, *> = mapOf("code" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is ebb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "InviteCodeClaim(code=$a)"
}
