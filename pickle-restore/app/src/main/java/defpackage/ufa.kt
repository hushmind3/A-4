package defpackage

// Original data contract: src/sources/defpackage/ufa.java.
data class ufa(@JvmField val a: Boolean) : gga {
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "RoomConnected(agentPresent=" + a + ")"
}
