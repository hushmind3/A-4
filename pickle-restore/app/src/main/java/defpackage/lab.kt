package defpackage

class lab(@JvmField val a: Boolean?, @JvmField val b: Boolean, @JvmField val c: String, @JvmField val d: String?, @JvmField val e: Boolean?) : jcb {
    override fun a(): String = "account_consents"
    override fun b(): Map<*, *> = linkedMapOf<String, v96>("source" to u96(c)).apply {
        a?.let { put("location_terms", p96(it)) }
        e?.let { put("model_training", p96(it)) }
        if (b) put("legal_updates", p96(true))
        d?.let { put("reconsent_kinds", o96(listOf(u96(it)))) }
    }.toMap()
    override fun equals(other: Any?): Boolean = this === other || (other is lab && a == other.a && b == other.b && c == other.c && d == other.d && e == other.e)
    override fun hashCode(): Int = (((((a?.hashCode() ?: 0) * 31 + java.lang.Boolean.hashCode(b)) * 31 + c.hashCode()) * 31 + (d?.hashCode() ?: 0)) * 31 + (e?.hashCode() ?: 0))
    override fun toString(): String = "AccountConsents(locationTerms=$a, legalUpdates=$b, source=$c, reconsentKind=$d, modelTraining=$e)"
}
