package defpackage

/**
 * Original task status enum sh5.java / smali_classes2/sh5.smali.
 * The generated Java decompile lost the enum members; Smali retains every ordinal.
 */
enum class sh5(@JvmField val a: String) {
    PLANNED("planned"),
    RUNNING("running"),
    WAITING("waiting"),
    DONE("done"),
    FAILED("failed"),
    INTERRUPTED("interrupted"),
    CANCELED("canceled");

    companion object {
        @JvmField val c = PLANNED
        @JvmField val d = RUNNING
        @JvmField val e = WAITING
        @JvmField val g: List<sh5> = entries
        @JvmField val b = e2f(27)
    }
}
