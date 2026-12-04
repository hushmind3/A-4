package defpackage

// Original ww9.java.
class ww9(@JvmField val b: String?) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is ww9 && b == other.b)
    override fun hashCode(): Int = (b?.hashCode() ?: 0)
    override fun toString(): String = "CharacterProfile(section=$b)"
}
