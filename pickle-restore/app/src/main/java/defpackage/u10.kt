package defpackage

enum class u10 {
    ENROLLED, UNAVAILABLE, REJECTED, TRANSIENT_FAILURE;
    companion object {
        @JvmField val a = ENROLLED
        @JvmField val b = UNAVAILABLE
        @JvmField val c = REJECTED
        @JvmField val d = TRANSIENT_FAILURE
        @JvmField val e = values()
    }
}
