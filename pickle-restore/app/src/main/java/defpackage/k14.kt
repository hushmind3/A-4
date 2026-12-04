package defpackage

import java.util.Arrays

/**
 * Original k14: PCM16 little-endian encoder with streaming linear resampling.
 * Preserves previous-frame sample/phase across chunk boundaries.
 */
class k14(@JvmField val a: Int) {
    @JvmField var b: Short = 0
    @JvmField var c: Double = 0.0
    @JvmField var d: Boolean = false

    fun a(sArr: ShortArray?, i: Int, i2: Int): ByteArray {
        if (i <= 0) return ByteArray(0)
        if (i2 == a) {
            val result = ByteArray(i * 2)
            var index = 0
            while (index < i) {
                val sample = sArr!![index].toInt()
                val offset = index * 2
                result[offset] = (sample and 255).toByte()
                result[offset + 1] = ((sample shr 8) and 255).toByte()
                index++
            }
            return result
        }

        val step = i2.toDouble() / a.toDouble()
        if (!d) {
            b = sArr!![0]
            c = 0.0
            d = true
        }

        val size = i.toDouble()
        val capacity = (size / step).toInt() + 2
        val buffer = ByteArray(capacity * 2)
        var phase = c
        var written = 0
        while (1.0 + phase < size && written + 1 < capacity) {
            val floor = Math.floor(phase).toInt()
            val fraction = phase - floor.toDouble()
            val preceding = if (floor < 0) b.toInt() else sArr!![floor].toInt()
            val next = sArr!![floor + 1].toInt()
            val interpolation = Math.round(
                (next - preceding).toDouble() * fraction + preceding.toDouble()
            ).toInt()
            val sample = interpolation.coerceIn(-32768, 32767)
            val offset = written * 2
            buffer[offset] = (sample and 255).toByte()
            buffer[offset + 1] = ((sample shr 8) and 255).toByte()
            phase += step
            written++
        }

        c = phase - size
        b = sArr!![i - 1]
        return Arrays.copyOf(buffer, written * 2)
    }
}
