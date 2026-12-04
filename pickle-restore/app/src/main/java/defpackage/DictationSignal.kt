package defpackage

// Originals: a24.java, u14.java, v14.java and v14.smali.
class a24(@JvmField val a: ShortArray?, @JvmField val b: Int, @JvmField val c: Int)

class u14(@JvmField val a: ArrayList<Float>?, @JvmField val b: Int, @JvmField val c: Long) {
    override fun equals(other: Any?) = this === other || (other is u14 && a!!.equals(other.a) && b == other.b && c == other.c)
    override fun hashCode() = (a!!.hashCode() * 31 + b) * 31 + java.lang.Long.hashCode(c)
    override fun toString() = "Snapshot(units=$a, count=$b, closedAtNanos=$c)"
}

class v14 {
    @JvmField val a = Any()
    @JvmField var b = ArrayList<Float>()
    @JvmField var c = 0
    @JvmField var d = 0L
    @JvmField var e = 0f
    @JvmField var f = 0
    @JvmField var g = 0L
    @JvmField var h = 0L
    @JvmField var i = -1L
    @JvmField var j: u14? = null

    fun a(level: Float, now: Long) {
        b.add(level)
        if (b.size > 256) b.subList(0, b.size - 256).clear()
        c++
        d = now
        h++
    }

    fun b(samples: ShortArray, count: Int, rate: Int) {
        if (count <= 0) return
        var sum = 0.0
        for (n in 0 until count) {
            val sample = samples[n].toDouble() / 32768.0
            sum += sample * sample
        }
        val rms = Math.sqrt(sum / count).toFloat()
        val window = maxOf(1, (rate.toDouble() * 0.05).toInt())
        val now = System.nanoTime()
        synchronized(a) {
            e = Math.max(e, rms)
            f += count
            while (f >= window) {
                f -= window
                val level = if (e <= 0f) 0f else ((Math.log10(e.toDouble()).toFloat() * 20f - (-45f)) / 35f).coerceIn(0f, 1f)
                a(level, now)
                e = 0f
            }
        }
    }
}
