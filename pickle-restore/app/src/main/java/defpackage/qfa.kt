package defpackage

// Original data contract: src/sources/defpackage/qfa.java.
data class qfa(@JvmField val a: Boolean) : gga {
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "NetworkPathChanged(satisfied=" + a + ")"
}
