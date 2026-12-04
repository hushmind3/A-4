package defpackage

/** Original cx2.java: compiled onboarding step. */
class cx2(@JvmField val a: String?, @JvmField val b: bx2?, @JvmField val c: Boolean,
          @JvmField val d: f81?, @JvmField val e: Set<*>?) {
    override fun equals(other: Any?) = this === other || (other is cx2 && a == other.a && b == other.b && c == other.c && d == other.d && e == other.e)
    override fun hashCode() = ((((a?.hashCode() ?: 0) * 31 + (b?.hashCode() ?: 0)) * 31 + c.hashCode()) * 31 + (d?.hashCode() ?: 0)) * 31 + (e?.hashCode() ?: 0)
    override fun toString() = "CompiledOnboardingStep(component=$a, scene=$b, requiresSession=$c, callSurface=$d, markets=$e)"
}
