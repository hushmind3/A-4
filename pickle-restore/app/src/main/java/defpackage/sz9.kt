package defpackage

// Source: src/sources/defpackage/sz9.java — voice/presentation size variant.
enum class sz9 {
    MEDIUM, LARGE;

    companion object {
        @JvmField val a = MEDIUM
        @JvmField val b = LARGE
        @JvmField val c: Array<sz9> = values()
    }
}
