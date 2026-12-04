package defpackage

class acb(@JvmField val a: String) : jcb {
    override fun a(): String = "vault_delete_address"
    override fun b(): Map<*, *> = mapOf("name" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is acb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "VaultDeleteAddress(name=$a)"
}
