package defpackage

import java.util.LinkedHashMap

/**
 * Original: src/sources/defpackage/ba9.java (classes2.dex) and
 * apktool/smali_classes2/ba9.smali.
 *
 * Per-portrait loading state: side -> ca9, plus the generation counter that
 * invalidates in-flight work.
 */
class ba9 {
    @JvmField
    val a: LinkedHashMap<Int, ca9> = LinkedHashMap()

    @JvmField
    var b: Int = 0
}
