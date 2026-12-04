package defpackage

class uw2(@JvmField val a: jw2, @JvmField val b: qw2?, @JvmField val c: qw2?, @JvmField val d: qw2?, @JvmField val e: Boolean, @JvmField val f: qw2?, @JvmField val g: ArrayList<*>) {
    override fun equals(other: Any?): Boolean = this === other || (other is uw2 && a == other.a && b == other.b && c == other.c && d == other.d && e == other.e && f == other.f && g == other.g)
    override fun hashCode(): Int = ((((((a.hashCode()) * 31 + (b?.hashCode() ?: 0)) * 31 + (c?.hashCode() ?: 0)) * 31 + (d?.hashCode() ?: 0)) * 31 + java.lang.Boolean.hashCode(e)) * 31 + (f?.hashCode() ?: 0)) * 31 + g.hashCode()
    override fun toString(): String = "CompiledMenuRow(label=$a, iconAsset=$b, iconSystem=$c, checked=$d, destructive=$e, visible=$f, onTap=$g)"
}
