package defpackage

import androidx.compose.runtime.mutableIntStateOf

/**
 * Original: src/sources/defpackage/e96.java (classes.dex).
 *
 * e96 is an R8-merged holder. The app paths use three constructors:
 * `(Object, int)` for the profile preference holder, `(char, int)` as the
 * nullable cache slot in ez7, and `(int, byte)` case 21 for the Compose
 * mutable-int state stored in y07. The remaining constructors belong to
 * CameraX/Compose/MediaCodec library merges and are not ported.
 */
class e96 {
    @JvmField
    val a: Int

    @JvmField
    var b: Any?

    constructor(value: Any?, i: Int) {
        a = i
        b = value
    }

    @Suppress("UNUSED_PARAMETER")
    constructor(c: Char, i: Int) {
        a = i
        b = null
    }

    constructor(i: Int, marker: Byte) {
        a = i
        b = if (i == 21) mutableIntStateOf(0) else null
    }
}
