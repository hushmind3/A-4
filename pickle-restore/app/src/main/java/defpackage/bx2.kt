package defpackage

/** Original bx2.java: compiled onboarding scene. */
class bx2(name: String?, @JvmField val b: String?, @JvmField val c: Boolean) {
    @JvmField val a = name!!
    override fun equals(other: Any?) = this === other || (other is bx2 && a == other.a && b!!.equals(other.b) && c == other.c)
    override fun hashCode() = (a.hashCode() * 31 + b!!.hashCode()) * 31 + c.hashCode()
    override fun toString() = "CompiledOnboardingScene(name=$a, component=$b, requiresSession=$c)"
}
