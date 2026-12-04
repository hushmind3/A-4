package defpackage

import java.util.Collections

// Direct transcription of src/sources/defpackage/xab.java.
class xab(@JvmField val a: Boolean) : jcb {
    override fun a(): String = "credit_ticket_auto_use"
    override fun b(): Map<*, *> = Collections.singletonMap("on", p96(a))
    override fun equals(other: Any?): Boolean = this === other || other is xab && a == other.a
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "CreditTicketAutoUse(on=$a)"
}
