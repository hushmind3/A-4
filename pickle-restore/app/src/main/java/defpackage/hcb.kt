package defpackage

class hcb(@JvmField val a: String, @JvmField val b: String, @JvmField val c: String) : jcb {
    override fun a(): String = "vault_put_phone"
    override fun b(): Map<*, *> = mapOf("name" to u96(a), "label" to u96(b), "number" to u96(c))
    override fun equals(other: Any?): Boolean = this === other || (other is hcb && a == other.a && b == other.b && c == other.c)
    override fun hashCode(): Int = ((a.hashCode() * 31 + b.hashCode()) * 31 + c.hashCode())
    override fun toString(): String = "VaultPutPhone(name=$a, label=$b, number=$c)"
}
