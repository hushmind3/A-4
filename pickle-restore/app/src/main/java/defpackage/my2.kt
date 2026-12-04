package defpackage
class my2(@JvmField val a: ny2?, @JvmField val b: Map<*, *>, @JvmField val c: Map<*, *>,
    @JvmField val d: yw2, @JvmField val e: LinkedHashMap<*, *>, @JvmField val f: LinkedHashSet<*>,
    @JvmField val g: xw2?) {
    override fun equals(other: Any?): Boolean = this === other || (other is my2 && a == other.a && b == other.b &&
        c == other.c && d === other.d && e == other.e && f == other.f && g == other.g)
    override fun hashCode(): Int = listOf(a,b,c,d,e,f,g).fold(0) { acc,item -> acc*31+(item?.hashCode()?:0) }
    override fun toString(): String = "CompiledScreen(data=$a, lookups=$b, locals=$c, tree=$d, overlays=$e, navDestinations=$f, navLanding=$g)"
}
