package defpackage

class qbb(@JvmField val a: String, @JvmField val b: String) : jcb {
    override fun a(): String = "profile_phone_request"
    override fun b(): Map<*, *> = linkedMapOf<String, v96>("phone" to u96(a)).apply { if (b.isNotEmpty()) put("carrier", u96(b)) }.toMap()
    override fun equals(other: Any?): Boolean = this === other || (other is qbb && a == other.a && b == other.b)
    override fun hashCode(): Int = (a.hashCode() * 31 + b.hashCode())
    override fun toString(): String = "ProfilePhoneRequest(phone=$a, carrier=$b)"
}
