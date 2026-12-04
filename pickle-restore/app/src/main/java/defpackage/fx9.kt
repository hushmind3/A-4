package defpackage

// Original fx9.java.
class fx9(@JvmField val b: String, @JvmField val c: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is fx9 && b == other.b && c == other.c)
    override fun hashCode(): Int = (b.hashCode()) * 31 + c.hashCode()
    override fun toString(): String = "ConnectionDetail(source=$b, label=$c)"
}
