package defpackage

import android.media.MediaDataSource

/** Original q4c(byte[]) role 1. */
class q4c(@JvmField val b: ByteArray) : MediaDataSource() {
    @JvmField val a = 1
    override fun close() { /* Original close has no body. */ }
    override fun getSize(): Long = b.size.toLong()
    override fun readAt(position: Long, target: ByteArray, offset: Int, size: Int): Int {
        if (position >= b.size) return -1
        val count = minOf(size.toLong(), b.size.toLong() - position).toInt()
        System.arraycopy(b, position.toInt(), target, offset, count)
        return count
    }
}
