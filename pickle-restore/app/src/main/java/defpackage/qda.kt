package defpackage

import java.util.Arrays

/**
 * Original qda PCM buffer and completion state.
 * Synchronization is on the exposed lock, as in the original Java class.
 */
class qda {
    @JvmField val a: Any = Any()
    @JvmField var b: ByteArray = byteArrayOf()
    @JvmField var c: Int = 0
    @JvmField var d: Int = 0
    @JvmField var e: Boolean = false
    @JvmField var f: Boolean = false
    @JvmField var g: Int = 0
    @JvmField var h: k14? = null

    fun a(i: Int) {
        val existing = b
        if (i <= existing.size) return
        var length = existing.size
        if (length < 1024) length = 1024
        while (length < i) {
            length *= 2
        }
        b = Arrays.copyOf(b, minOf(length, maxOf(i, d)))
    }

    fun b(): Int = synchronized(a) { c }
}
