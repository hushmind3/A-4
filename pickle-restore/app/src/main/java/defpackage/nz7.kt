package defpackage

class nz7(@JvmField val a: Boolean, @JvmField val b: Boolean, @JvmField val c: Boolean, @JvmField val d: Set<*>) {
    override fun equals(other: Any?): Boolean = this === other || (other is nz7 && a == other.a && b == other.b && c == other.c && d == other.d)
    override fun hashCode(): Int = (((java.lang.Boolean.hashCode(a)) * 31 + java.lang.Boolean.hashCode(b)) * 31 + java.lang.Boolean.hashCode(c)) * 31 + d.hashCode()
    override fun toString(): String = "NodeLoadingFlags(boned=$a, inert=$b, inertBoundary=$c, renderHeads=$d)"
}
