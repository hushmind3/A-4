package defpackage

class gx2(@JvmField val b: qw2, @JvmField val a: en7) {
    override fun equals(other: Any?) = this === other || (other is gx2 && a == other.a && b == other.b)
    override fun hashCode(): Int = (a.hashCode()) * 31 + b.hashCode()
    override fun toString() = "CompiledPressMotion(atom=$a, active=$b)"
}
