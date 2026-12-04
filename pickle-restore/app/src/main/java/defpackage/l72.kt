package defpackage

// Original data contract: src/sources/defpackage/l72.java.
data class l72(@JvmField val a: String, @JvmField val b: List<String>) {
    override fun toString(): String = "Migration(identifier=" + a + ", statements=" + b + ")"
}
