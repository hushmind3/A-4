package defpackage

class rbb(@JvmField val a: String, @JvmField val b: String) : jcb {
    override fun a(): String = "profile_phone_verify"
    override fun b(): Map<*, *> = mapOf("code" to u96(a), "phone" to u96(b))
    override fun equals(other: Any?): Boolean = this === other || (other is rbb && a == other.a && b == other.b)
    override fun hashCode(): Int = (a.hashCode() * 31 + b.hashCode())
    override fun toString(): String = "ProfilePhoneVerify(code=$a, phone=$b)"
}
