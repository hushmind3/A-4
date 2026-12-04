package defpackage

/**
 * Original: src/sources/defpackage/ca9.java (classes2.dex) and
 * apktool/smali_classes2/ca9.smali.
 *
 * JADX lost the enum modifier; the Smali static block shows the exact order
 * LOADING, LOADED, UNAVAILABLE. The a/b/c/d aliases are the original static
 * fields used by oa9.
 */
enum class ca9 {
    LOADING, LOADED, UNAVAILABLE;
    companion object {
        @JvmField val a: ca9 = LOADING
        @JvmField val b: ca9 = LOADED
        @JvmField val c: ca9 = UNAVAILABLE
        @JvmField val d: Array<ca9> = values()
    }
}
