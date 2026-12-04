package defpackage

// Original o35.java: app-owned retry ladder; other R8-merged constructors are retained.
class o35 {
    @JvmField var a: Int
    @JvmField val b: List<*>
    constructor(list: List<*>) {
        a = 0
        b = list
        require(list.isNotEmpty()) { "retry ladder needs at least one rung" }
    }
    constructor(i: Int, list: List<*>) { a = i; b = list }
    constructor() { a = 1; b = listOf(null) }
    constructor(list: ArrayList<*>) { a = 0; b = list }
    fun a(d: Double, d2: Double, d3: Double): Double {
        val rung = (b[Math.min(a, b.size - 1)] as Number).toDouble()
        a++
        val retryAfter = if (d2 > 0.0) (d + 0.2) * Math.min(d2, d3) else 0.0
        return Math.max(rung * d, retryAfter)
    }
    companion object {
        @JvmStatic fun b(value: o35, d: Double, d2: Double, d3: Double, mask: Int): Double =
            value.a(d, if (mask and 2 != 0) 0.0 else d2, if (mask and 4 != 0) 300.0 else d3)
    }
}
