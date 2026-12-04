package defpackage

class vbb(@JvmField val a: String, @JvmField val b: String) : jcb {
    override fun a(): String = "region_waitlist_join"
    override fun b(): Map<*, *> = mapOf("phone" to u96(a), "region" to u96(b))
    override fun equals(other: Any?): Boolean = this === other || (other is vbb && a == other.a && b == other.b)
    override fun hashCode(): Int = (a.hashCode() * 31 + b.hashCode())
    override fun toString(): String = "RegionWaitlistJoin(phone=$a, region=$b)"
}
