package defpackage

// Original oha.java: enum names, ordinals and optimized field aliases.
enum class oha {
    CONNECT, NUDGE;
    companion object {
        @JvmField val a = CONNECT
        @JvmField val b = NUDGE
        @JvmField val c = values()
    }
}
