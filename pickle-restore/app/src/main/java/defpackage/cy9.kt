package defpackage

// Original cy9.java.
class cy9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is cy9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "RoomInfo(roomId=$b)"
}
