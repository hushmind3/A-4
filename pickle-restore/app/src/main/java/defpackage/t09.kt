package defpackage

/**
 * Original src/sources/defpackage/t09.java and apktool/smali_classes2/t09.smali.
 * JADX failed to rebuild the enum modifier; the Smali <clinit> fixes the order
 * to Declared, Card, Push, DrawerRoot.
 *
 * Omitted: the synthetic static `b` field (an unused instance of the R8-merged
 * class z86; only ma.smali reads it via getClass() before calling z86.l, and no
 * active caller reaches it). The synthetic R8 `X`/`g` enum metadata is emitted
 * by the Kotlin compiler.
 */
enum class t09(@JvmField val a: String) {
    Declared("declared"),
    Card("card"),
    Push("push"),
    DrawerRoot("drawerRoot"),
}
