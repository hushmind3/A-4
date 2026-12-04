package defpackage

class dcb(@JvmField val a: String) : jcb {
    override fun a(): String = "vault_delete_phone"
    override fun b(): Map<*, *> = mapOf("name" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is dcb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "VaultDeletePhone(name=$a)"
}
