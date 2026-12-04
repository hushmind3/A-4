package defpackage

// Original s43.java: enum names, ordinals and optimized field aliases.
enum class s43 {
    WAITING, SETTLED, TURN_FAILED;
    companion object {
        @JvmField val a = WAITING
        @JvmField val b = SETTLED
        @JvmField val c = TURN_FAILED
        @JvmField val d = values()
    }
}
