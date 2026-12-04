package defpackage

class obb(@JvmField val a: String, @JvmField val b: String) : jcb {
    override fun a(): String = "profile_link_update"
    override fun b(): Map<*, *> = mapOf("value" to u96(b))
    override fun equals(other: Any?): Boolean = this === other || (other is obb && a == other.a && b == other.b)
    override fun hashCode(): Int = (a.hashCode() * 31 + b.hashCode())
    override fun toString(): String = "ProfileLinkUpdate(linkKind=$a, value=$b)"
}
