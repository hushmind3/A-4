package defpackage

class yc9(@JvmField val a: qw2?, @JvmField val b: en7) {
    override fun equals(other: Any?) = this === other || (other is yc9 && a == other.a && b == other.b)
    override fun hashCode(): Int = ((a?.hashCode() ?: 0)) * 31 + b.hashCode()
    override fun toString() = "DirectionalTransition(when=$a, atom=$b)"
}
