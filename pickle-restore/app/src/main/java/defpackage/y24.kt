package defpackage

/**
 * Kotlin restoration of the streaming dictation text/audio coverage state.
 * Source and branch18 snapshot SHA: 1cf3d3322b915f3e1f545febaca1c82521372ec2.
 */
class y24(sampleRate: Int) {
    @JvmField val a: Double = (sampleRate.toDouble() * 2.0) / 1000.0
    @JvmField var e: Int = 0
    @JvmField var f: Int = 0
    @JvmField var g: Int = 0
    @JvmField var j: Boolean = false
    @JvmField var k: Boolean = false
    @JvmField var l: x24? = null
    @JvmField var b: w24 = w24.a
    @JvmField var c: String = ""
    @JvmField var d: String = ""
    @JvmField var h: v24 = v24()
    @JvmField var i: v24 = v24()

    fun a(position: Int, limit: Int): Int =
        Math.min(e + Math.floor(position.toDouble() * a).toInt(), limit)

    fun b(): String = DictationTextEvents.join(d, c, b == w24.b || j).trim()

    fun c(): v24 {
        val finalCoverage = h
        val partialCoverage = i
        return if ((finalCoverage.b - partialCoverage.b).toDouble() / a <= 3000.0) {
            partialCoverage
        } else {
            finalCoverage
        }
    }

    fun d() {
        val pending = l
        if (pending != null && k && Math.max(f, g) >= pending.b) {
            l = null
        }
    }
}
