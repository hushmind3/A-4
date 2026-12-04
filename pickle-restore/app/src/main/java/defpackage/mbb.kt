package defpackage

class mbb(@JvmField val a: Boolean) : jcb {
    override fun a(): String = "onboarding_consents"
    override fun b(): Map<*, *> = mapOf("terms" to p96(true), "privacy" to p96(true), "marketing" to p96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is mbb && a == other.a)
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "OnboardingConsents(marketing=$a)"
}
