package defpackage

// Original data contract: src/sources/defpackage/cga.java.
data class cga(@JvmField val a: fia) : gga {
    override fun toString(): String = "TimerFired(timer=" + a + ")"
}
