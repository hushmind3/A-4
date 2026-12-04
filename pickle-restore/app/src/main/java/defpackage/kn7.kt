package defpackage

class kn7(@JvmField val c: jn7?, @JvmField val a: Double?, @JvmField val b: Double?) {
    override fun equals(other: Any?) = this === other || (other is kn7 && a == other.a && b == other.b && c == other.c)
    override fun hashCode(): Int = (((a?.hashCode() ?: 0)) * 31 + (b?.hashCode() ?: 0)) * 31 + (c?.hashCode() ?: 0)
    override fun toString() = "Phase(duration=$a, hold=$b, curve=$c)"
}
