package defpackage

// Original data contract: src/sources/defpackage/nfa.java.
data class nfa(@JvmField val a: Boolean) : gga {
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "EnteredForeground(roomConnected=" + a + ")"
}
