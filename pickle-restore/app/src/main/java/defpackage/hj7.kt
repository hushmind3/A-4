package defpackage

enum class hj7 {
    ABSENT, MUTED, LIVE;
    companion object {
        @JvmField val a = ABSENT
        @JvmField val b = MUTED
        @JvmField val c = LIVE
        @JvmField val d = values()
    }
}
