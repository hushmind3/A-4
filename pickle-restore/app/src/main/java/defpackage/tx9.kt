package defpackage

// Original tx9.java.
class tx9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is tx9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "PeerCharacterProfile(userId=$b)"
}
