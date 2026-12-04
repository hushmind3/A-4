package defpackage

/** Original r92.java static initializer and r92.smali: ChatMirrorStoreError categories. */
enum class r92 {
    SCHEMA_SUPERSEDED,
    SUSPENDED,
    CLOSED;

    companion object {
        @JvmField val a: r92 = SCHEMA_SUPERSEDED
        @JvmField val b: r92 = SUSPENDED
        @JvmField val c: r92 = CLOSED
        @JvmField val d: Array<r92> = values()
    }
}
