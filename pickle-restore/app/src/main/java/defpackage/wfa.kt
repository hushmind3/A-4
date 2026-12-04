package defpackage

// Original data contract: src/sources/defpackage/wfa.java.
data class wfa(@JvmField val a: Boolean) : gga {
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "RoomDisconnected(removedByServer=" + a + ")"
}
