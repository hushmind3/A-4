package defpackage

// Original data contract: src/sources/defpackage/lfa.java.
data class lfa(@JvmField val a: Boolean) : gga {
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "AgentPresenceChanged(present=" + a + ")"
}
