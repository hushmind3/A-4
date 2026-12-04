package defpackage

// Original rx9.java.
class rx9(@JvmField val b: String, @JvmField val c: String?) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is rx9 && b == other.b && c == other.c)
    override fun hashCode(): Int = (b.hashCode()) * 31 + (c?.hashCode() ?: 0)
    override fun toString(): String = "Page(path=$b, title=$c)"
}
