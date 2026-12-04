package defpackage

// Exact enum ordinals and aliases from src/sources/defpackage/fia.java.
enum class fia {
    SESSION_RETRY,
    ESTABLISHMENT_POLL,
    ESTABLISHMENT_SLOW,
    ESTABLISHMENT_DEADLINE,
    LADDER_RESET,
    REMOVAL_REASON_DEADLINE;
    companion object {
        @JvmField val a: fia = SESSION_RETRY
        @JvmField val b: fia = ESTABLISHMENT_POLL
        @JvmField val c: fia = ESTABLISHMENT_SLOW
        @JvmField val d: fia = ESTABLISHMENT_DEADLINE
        @JvmField val e: fia = LADDER_RESET
        @JvmField val f: fia = REMOVAL_REASON_DEADLINE
        @JvmField val g = values()
    }
}
