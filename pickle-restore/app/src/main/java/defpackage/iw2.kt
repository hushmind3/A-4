package defpackage

class iw2(@JvmField val a: qw2, @JvmField val b: qw2, @JvmField val c: qw2) : qw2() {
    override fun equals(other: Any?): Boolean = this === other || (other is iw2 && a == other.a && b == other.b && c == other.c)
    override fun hashCode(): Int = ((a.hashCode()) * 31 + b.hashCode()) * 31 + c.hashCode()
    override fun toString(): String = "Conditional(condition=$a, then=$b, otherwise=$c)"
}
