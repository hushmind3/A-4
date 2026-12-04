package defpackage

class en7(@JvmField val a: vm7?, @JvmField val b: Map<String,jn7>, @JvmField val c: Map<String,Double>, @JvmField val d: String?, @JvmField val e: String?, @JvmField val f: List<kn7>, @JvmField val g: String?, @JvmField val h: String?) {
    fun a()=e=="disable"
    fun b()=e=="freeze" || a()
    companion object {
        @JvmField val i=linkedMapOf("top_leading" to a28(0.0,0.0),"top" to a28(0.5,0.0),"top_trailing" to a28(1.0,0.0),
            "leading" to a28(0.0,0.5),"center" to a28(0.5,0.5),"trailing" to a28(1.0,0.5),
            "bottom_leading" to a28(0.0,1.0),"bottom" to a28(0.5,1.0),"bottom_trailing" to a28(1.0,1.0))
    }
    override fun equals(other: Any?) = this === other || (other is en7 && a == other.a && b == other.b && c == other.c && d == other.d && e == other.e && f == other.f && g == other.g && h == other.h)
    override fun hashCode(): Int = ((((((((a?.hashCode() ?: 0)) * 31 + b.hashCode()) * 31 + c.hashCode()) * 31 + (d?.hashCode() ?: 0)) * 31 + (e?.hashCode() ?: 0)) * 31 + f.hashCode()) * 31 + (g?.hashCode() ?: 0)) * 31 + (h?.hashCode() ?: 0)
    override fun toString() = "Atom(kind=$a, curves=$b, scalars=$c, haptic=$d, reduceMotion=$e, phases=$f, transitionAnchor=$g, transitionShape=$h)"
}
