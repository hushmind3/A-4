package defpackage

// Original on4.java: enum names, ordinals and optimized field aliases.
enum class on4 {
    NORMAL, SLOW, FAILED;
    companion object {
        @JvmField val a = NORMAL
        @JvmField val b = SLOW
        @JvmField val c = FAILED
        @JvmField val d = values()
    }
}
