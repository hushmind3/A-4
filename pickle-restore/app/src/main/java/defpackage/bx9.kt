package defpackage

// Original bx9.java.
class bx9(@JvmField val b: String, @JvmField val c: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is bx9 && b == other.b && c == other.c)
    override fun hashCode(): Int = (b.hashCode()) * 31 + c.hashCode()
    override fun toString(): String = "ChatArchive(tab=$b, roomId=$c)"
}
