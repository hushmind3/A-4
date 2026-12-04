package defpackage

/** Original wab.java / wab.smali; Java omitted the first three map writes. */
class wab(@JvmField val c: String?, @JvmField val d: String?, @JvmField val a: Boolean?, @JvmField val b: Boolean?) : jcb {
    override fun a() = "credit_settings"
    override fun b(): Map<String, v96> = buildMap {
        a?.let { put("credit_auto_use", p96(it)) }
        b?.let { put("ticket_auto_use", p96(it)) }
        c?.let { put("auto_use_order", u96(it)) }
        d?.let { put("ticket_order", u96(it)) }
    }
    override fun equals(other: Any?) = this === other || (other is wab && a == other.a && b == other.b && c == other.c && d == other.d)
    override fun hashCode(): Int = (((a?.hashCode() ?: 0) * 31 + (b?.hashCode() ?: 0)) * 31 + (c?.hashCode() ?: 0)) * 31 + (d?.hashCode() ?: 0)
    override fun toString() = "CreditSettings(creditAutoUse=$a, ticketAutoUse=$b, autoUseOrder=$c, ticketOrder=$d)"
}
