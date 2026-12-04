package defpackage

enum class w7 {
    SUCCEEDED, ACTIVE_SESSION, MODE_ACTIVE, REJECTED, TRANSIENT_FAILURE;
    companion object {
        @JvmField val a = SUCCEEDED
        @JvmField val b = ACTIVE_SESSION
        @JvmField val c = MODE_ACTIVE
        @JvmField val d = REJECTED
        @JvmField val e = TRANSIENT_FAILURE
        @JvmField val f = values()
    }
}
