package defpackage

enum class e72 {
    SYNCHRONOUS, DEFERRED;
    companion object {
        @JvmField val a=SYNCHRONOUS
        @JvmField val b=DEFERRED
        @JvmField val c=values()
    }
}
