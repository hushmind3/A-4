package defpackage

// Original qy9.java.
class qy9(@JvmField val b: String, @JvmField val c: String, @JvmField val d: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is qy9 && b == other.b && c == other.c && d == other.d)
    override fun hashCode(): Int = ((b.hashCode()) * 31 + c.hashCode()) * 31 + d.hashCode()
    override fun toString(): String = "Widget(path=$b, title=$c, origin=$d)"
}
