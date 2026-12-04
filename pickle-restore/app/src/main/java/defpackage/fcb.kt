package defpackage

class fcb(@JvmField val a: String, @JvmField val b: String, @JvmField val c: String, @JvmField val d: String) : jcb {
    override fun a(): String = "vault_put_login"
    override fun b(): Map<*, *> = mapOf("name" to u96(a), "username" to u96(b), "password" to u96(c), "totp" to u96(d))
    override fun equals(other: Any?): Boolean = this === other || (other is fcb && a == other.a && b == other.b && c == other.c && d == other.d)
    override fun hashCode(): Int = (((a.hashCode() * 31 + b.hashCode()) * 31 + c.hashCode()) * 31 + d.hashCode())
    override fun toString(): String = "VaultPutLogin(name=$a, username=$b, password=$c, totp=$d)"
}
