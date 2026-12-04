package defpackage

import java.util.Collections

// Direct transcription of src/sources/defpackage/yab.java.
class yab(@JvmField val a: String?) : jcb {
    override fun a(): String = "credit_ticket_use"
    override fun b(): Map<*, *> {
        val value = a
        if (value == null || value.isEmpty()) return emptyMap<Any?, Any?>()
        return Collections.singletonMap("catalog_id", u96(value))
    }
    override fun equals(other: Any?): Boolean = this === other || other is yab && a == other.a
    override fun hashCode(): Int = a?.hashCode() ?: 0
    override fun toString(): String = "CreditTicketUse(catalogId=$a)"
}
