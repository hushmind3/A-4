package defpackage

// Direct transcription of src/sources/defpackage/wi2.java.
class wi2(@JvmField val b: Double, @JvmField val a: Boolean) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is wi2) return false
        return a == other.a && java.lang.Double.compare(b, other.b) == 0
    }
    override fun hashCode(): Int = java.lang.Double.hashCode(b) + java.lang.Boolean.hashCode(a) * 31
    override fun toString(): String = "ChatRoomPendingPin(pinned=$a, at=$b)"
}
