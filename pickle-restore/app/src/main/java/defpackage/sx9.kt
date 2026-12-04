package defpackage

// Original sx9.java.
class sx9(@JvmField val b: String, @JvmField val c: String?) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is sx9 && b == other.b && c == other.c)
    override fun hashCode(): Int = (b.hashCode()) * 31 + (c?.hashCode() ?: 0)
    override fun toString(): String = "PageDetail(path=$b, title=$c)"
}
