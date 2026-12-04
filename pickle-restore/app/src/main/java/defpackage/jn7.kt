package defpackage

class jn7(@JvmField val a: aue, @JvmField val b: Double?, @JvmField val c: Boolean, @JvmField val d: Boolean) {
    fun a(): Double?=when(val curve=a) { is in7 -> curve.g; is fn7 -> curve.d; is hn7,is gn7 -> null; else -> throw NoWhenBranchMatchedException() }
    fun b(time: Double,duration: Double?): Double=when(val curve=a) {
        is in7 -> { val limit=duration ?: curve.g; if(limit<=0) 1.0 else cse.b(curve.c,curve.d,curve.e,curve.f,time/limit) }
        is fn7 -> {
            val limit=duration ?: curve.d
            if(limit<=0) 1.0 else when(curve.c) {
                "linear" -> (time/limit).coerceIn(0.0,1.0)
                "in" -> cse.b(0.42,0.0,1.0,1.0,time/limit)
                "out" -> cse.b(0.0,0.0,0.58,1.0,time/limit)
                else -> cse.b(0.42,0.0,0.58,1.0,time/limit)
            }
        }
        is hn7 -> { val w=2*Math.PI/curve.c; val k=w*w; cse.j(1.0,k,kotlin.math.sqrt(k)*2*curve.d,0.0,time) }
        is gn7 -> cse.j(curve.c,curve.d,curve.e,curve.f,time)
        else -> throw NoWhenBranchMatchedException()
    }
    fun c(duration: Double?): Double=when(val curve=a) {
        is in7,is fn7 -> duration ?: a() ?: 0.0
        is hn7 -> { val w=2*Math.PI/curve.c; val k=w*w; cse.i(1.0,k,kotlin.math.sqrt(k)*2*curve.d) }
        is gn7 -> cse.i(curve.c,curve.d,curve.e)
        else -> throw NoWhenBranchMatchedException()
    }
    override fun equals(other: Any?) = this === other || (other is jn7 && a == other.a && b == other.b && c == other.c && d == other.d)
    override fun hashCode(): Int = (((a.hashCode()) * 31 + (b?.hashCode() ?: 0)) * 31 + java.lang.Boolean.hashCode(c)) * 31 + java.lang.Boolean.hashCode(d)
    override fun toString() = "Curve(kind=$a, delay=$b, repeatForever=$c, autoreverse=$d)"
}
