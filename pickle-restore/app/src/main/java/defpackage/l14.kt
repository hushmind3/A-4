package defpackage

// Original l14.java: UI dictation lifecycle.
enum class l14 {
    IDLE, STARTING, DICTATING, TRANSCRIBING;
    companion object {
        @JvmField val a = IDLE
        @JvmField val b = STARTING
        @JvmField val c = DICTATING
        @JvmField val d = TRANSCRIBING
        @JvmField val e = values()
    }
}
