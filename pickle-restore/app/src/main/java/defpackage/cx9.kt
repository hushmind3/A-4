package defpackage

// Original cx9.java.
class cx9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is cx9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "ChatRoom(roomId=$b)"
}
