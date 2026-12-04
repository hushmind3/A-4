package defpackage

class bcb(@JvmField val a: String) : jcb {
    override fun a(): String = "vault_delete_login"
    override fun b(): Map<*, *> = mapOf("name" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is bcb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "VaultDeleteLogin(name=$a)"
}
