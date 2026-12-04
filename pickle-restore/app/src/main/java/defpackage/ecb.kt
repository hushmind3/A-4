package defpackage

class ecb(@JvmField val a: String, @JvmField val b: String, @JvmField val c: String, @JvmField val d: String, @JvmField val e: String, @JvmField val f: String, @JvmField val g: String, @JvmField val h: String, @JvmField val i: String) : jcb {
    override fun a(): String = "vault_put_address"
    override fun b(): Map<*, *> = mapOf("name" to u96(a), "label" to u96(b), "recipient" to u96(c), "line1" to u96(d), "line2" to u96(e), "city" to u96(f), "state" to u96(g), "postal_code" to u96(h), "country" to u96(i))
    override fun equals(other: Any?): Boolean = this === other || (other is ecb && a == other.a && b == other.b && c == other.c && d == other.d && e == other.e && f == other.f && g == other.g && h == other.h && i == other.i)
    override fun hashCode(): Int = ((((((((a.hashCode() * 31 + b.hashCode()) * 31 + c.hashCode()) * 31 + d.hashCode()) * 31 + e.hashCode()) * 31 + f.hashCode()) * 31 + g.hashCode()) * 31 + h.hashCode()) * 31 + i.hashCode())
    override fun toString(): String = "VaultPutAddress(name=$a, label=$b, recipient=$c, line1=$d, line2=$e, city=$f, state=$g, postalCode=$h, country=$i)"
}
