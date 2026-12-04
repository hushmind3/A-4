package defpackage

// Original data contract: src/sources/defpackage/mha.java.
data class mha(@JvmField val a: Boolean, @JvmField val b: Boolean) : nha {
    override fun toString(): String = "Succeeded(updateRequired=" + a + ", motionPipeline=null, admissionRequired=" + b + ")"
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a) * 961 + java.lang.Boolean.hashCode(b)
}
