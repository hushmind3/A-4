package defpackage

// Constructor argument order is (deadline:Double, slow:Double?); original fields are a=slow, b=deadline.
data class dfa(@JvmField val b: Double, @JvmField val a: Double?) : kfa {
    override fun hashCode(): Int = (a?.hashCode() ?: 0) * 31 + b.hashCode()
    override fun toString(): String = "RearmEstablishmentTimers(slow=" + a + ", deadline=" + b + ")"
}
