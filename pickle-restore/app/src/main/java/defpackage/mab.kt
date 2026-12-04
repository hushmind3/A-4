package defpackage

class mab(@JvmField val a: String, @JvmField val b: Boolean, @JvmField val c: Boolean) : jcb {
    override fun a(): String = "account_market_update"
    override fun b(): Map<*, *> = linkedMapOf<String, v96>("market" to u96(a)).apply {
        if (b) put("consents", t96(mapOf("terms" to p96(true), "privacy" to p96(true), "marketing" to p96(c))))
    }.toMap()
    override fun equals(other: Any?): Boolean = this === other || (other is mab && a == other.a && b == other.b && c == other.c)
    override fun hashCode(): Int = ((a.hashCode() * 31 + java.lang.Boolean.hashCode(b)) * 31 + java.lang.Boolean.hashCode(c))
    override fun toString(): String = "AccountMarketUpdate(market=$a, consents=$b, marketing=$c)"
}
