package defpackage

// Original data contract: src/sources/defpackage/jha.java.
data class jha(@JvmField val a: Double) : kha {
    override fun toString(): String = "Retryable(retryAfter=" + a + ")"
}
