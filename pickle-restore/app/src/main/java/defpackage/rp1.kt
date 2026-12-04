package defpackage

import java.nio.charset.Charset

/**
 * Original src/sources/defpackage/rp1.java: the app charset constants.
 * Static-init order and values follow the original <clinit>; the standalone
 * UTF-16 lookup between a and b was a discarded property in the original
 * bytecode and is kept so class initialisation performs the same lookups.
 */
object rp1 {
    @JvmField
    val a: Charset = Charset.forName("UTF-8")

    init {
        Charset.forName("UTF-16")
    }

    @JvmField
    val b: Charset = Charset.forName("UTF-16BE")

    @JvmField
    val c: Charset = Charset.forName("UTF-16LE")

    @JvmField
    val d: Charset = Charset.forName("US-ASCII")

    @JvmField
    val e: Charset = Charset.forName("ISO-8859-1")

    @JvmField
    @Volatile
    var f: Charset? = null

    @JvmField
    @Volatile
    var g: Charset? = null
}
