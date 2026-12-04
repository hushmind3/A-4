package defpackage

// Original data contract: src/sources/defpackage/zfa.java.
data class zfa(@JvmField val a: oha, @JvmField val b: Boolean, @JvmField val c: Boolean) : gga {
    override fun toString(): String = "SessionRequestSucceeded(purpose=" + a + ", updateRequired=" + b + ", motionPipeline=null, admissionRequired=" + c + ")"
    override fun hashCode(): Int = java.lang.Boolean.hashCode(c) + (a.hashCode() * 31 + java.lang.Boolean.hashCode(b)) * 961
}
