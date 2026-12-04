package defpackage

// Original data contract: src/sources/defpackage/eha.java.
data class eha(@JvmField val a: List<*>, @JvmField val b: List<*>, @JvmField val c: Double, @JvmField val d: Double, @JvmField val e: Double, @JvmField val f: Double, @JvmField val g: Double) {
    override fun toString(): String = "SessionLifecycleTuning(sessionRequestLadder=" + a + ", establishmentPollLadder=" + b + ", establishmentSlow=" + c + ", establishmentDeadline=" + d + ", ladderResetStable=" + e + ", offlineProbe=" + f + ", serverDelayCap=" + g + ")"
}
