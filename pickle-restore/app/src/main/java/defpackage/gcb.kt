package defpackage

class gcb(@JvmField val a: String, @JvmField val b: String, @JvmField val c: String, @JvmField val d: String, @JvmField val e: String, @JvmField val f: String, @JvmField val g: String, @JvmField val h: String, @JvmField val i: String) : jcb {
    override fun a(): String = "vault_put_payment_card"
    override fun b(): Map<*, *> = mapOf("name" to u96(a), "label" to u96(b), "cardholder" to u96(c), "number" to u96(d), "expiry" to u96(e), "exp_month" to u96(f), "exp_year" to u96(g), "cvc" to u96(h), "postal" to u96(i))
    override fun equals(other: Any?): Boolean = this === other || (other is gcb && a == other.a && b == other.b && c == other.c && d == other.d && e == other.e && f == other.f && g == other.g && h == other.h && i == other.i)
    override fun hashCode(): Int = ((((((((a.hashCode() * 31 + b.hashCode()) * 31 + c.hashCode()) * 31 + d.hashCode()) * 31 + e.hashCode()) * 31 + f.hashCode()) * 31 + g.hashCode()) * 31 + h.hashCode()) * 31 + i.hashCode())
    override fun toString(): String = "VaultPutPaymentCard(name=$a, label=$b, cardholder=$c, number=$d, expiry=$e, expMonth=$f, expYear=$g, cvc=$h, postal=$i)"
}
