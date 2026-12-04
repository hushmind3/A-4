package defpackage

/** Original sa0.java / sa0.smali: upload namespace names, order and wire values. */
enum class sa0(@JvmField val a: String) {
    WORKSPACE("workspace"),
    BLOBS("blobs"),
    ISSUE_REPORTS("issue_reports");

    companion object b {
        @JvmField val c = WORKSPACE
        @JvmField val d = BLOBS
        @JvmField val e = ISSUE_REPORTS
        @JvmField val f = values()
        @JvmField val g = entries
    }
}
