package defpackage

// Original: src/sources/defpackage/mda.java
// Names, wire values and ordinal order are preserved without defaults.
enum class mda(@JvmField val a: String) {
    PROD("prod"),
    DEV("dev"),
    ALPHA("alpha")
}
