package defpackage

// Constructor default propagation restored from yw2.smali.
class yw2(@JvmField val a: String, @JvmField val b: LinkedHashMap<String, hy2>,
    @JvmField val c: Set<*>, @JvmField val d: bd9, @JvmField val e: List<yw2>,
    @JvmField val f: qw2?, @JvmField val g: qw2?, @JvmField val h: lb9?,
    @JvmField val i: Map<*, *>, @JvmField val j: zc9?, @JvmField val k: nz7,
    @JvmField val l: Boolean, @JvmField val m: Boolean, @JvmField val n: yw2?) {
    @JvmField val o: yw2? = if (h == null) null else yw2(a,b,c,d,e,f,g,null,i,j,k,l,m,null)
    constructor(a: String,b: LinkedHashMap<String,hy2>,c: Set<*>,d: bd9,e: List<yw2>,
        f: qw2?,g: qw2?,h: lb9?,i: Map<*,*>,j: zc9?,k: nz7,l: Boolean,m: Boolean,mask: Int) :
        this(a,b,c,d,e,f,g,h,i,j,k,l,if (mask and 4096 != 0)
            l || e.any { it.m } || b.values.any {
                when (it) { is wx2 -> it.a.m; is ox2 -> it.a.a.values.any { dest -> dest.b.m }; else -> false }
            } else m,null)
    fun a(): Map<String, aw2> = b.values.filterIsInstance<ox2>().firstOrNull()?.a?.a ?: emptyMap()
    fun b(name: String): String? = when (val value = b[name]) {
        is fy2 -> value.a
        is gy2 -> value.a.a
        else -> null
    }
}
