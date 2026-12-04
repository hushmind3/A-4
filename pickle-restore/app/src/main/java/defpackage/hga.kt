package defpackage

// Original data contract: src/sources/defpackage/hga.java.
data class hga(@JvmField val a: Boolean, @JvmField val b: Boolean) {
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a) * 31 + java.lang.Boolean.hashCode(b)
    override fun toString(): String = "RoomConnection(connected=" + a + ", agentPresent=" + b + ")"
}
