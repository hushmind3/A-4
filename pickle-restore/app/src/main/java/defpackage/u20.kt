package defpackage

// Source: src/sources/defpackage/u20.java, corrected from
// apktool/smali_classes2/u20.smali (JADX enum reconstruction failed).
// The source enum order, spelling and wire values are preserved.
enum class u20(@JvmField val a: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    companion object {
        @JvmField val c: u20 = SYSTEM
        @JvmField val d: Array<u20> = arrayOf(SYSTEM, LIGHT, DARK)
    }
}
