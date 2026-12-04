package defpackage

class ccb(@JvmField val a: String) : jcb {
    override fun a(): String = "vault_delete_payment_card"
    override fun b(): Map<*, *> = mapOf("name" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is ccb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "VaultDeletePaymentCard(name=$a)"
}
