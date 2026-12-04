package defpackage

// Exact enum ordinals and aliases from src/sources/defpackage/wa9.java.
enum class wa9 {
    SUPERSEDED,
    NOT_SUPERSEDED,
    UNKNOWN;
    companion object {
        @JvmField val a: wa9 = SUPERSEDED
        @JvmField val b: wa9 = NOT_SUPERSEDED
        @JvmField val c: wa9 = UNKNOWN
        @JvmField val d = values()
    }
}
