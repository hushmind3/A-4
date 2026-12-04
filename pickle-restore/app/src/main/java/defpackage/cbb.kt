package defpackage

class cbb(@JvmField val a: String) : jcb {
    override fun a(): String = "end_phone_call"
    override fun b(): Map<*, *> = mapOf("call_id" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is cbb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "EndPhoneCall(callId=$a)"
}
