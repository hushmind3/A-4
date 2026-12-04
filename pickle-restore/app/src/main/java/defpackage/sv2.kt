package defpackage
import kotlinx.serialization.json.JsonElement
// Original bundle model, with restored app cache. Unrestored original renderer types retained.
class sv2(@JvmField val a: ey3, @JvmField val b: gi0, @JvmField val c: k21,
    @JvmField val d: LinkedHashMap<String, wx3>, @JvmField val e: zx3?, @JvmField val f: m81,
    @JvmField val g: ArrayList<*>, @JvmField val h: Set<*>, @JvmField val i: LinkedHashMap<*, *>,
    @JvmField val j: String?, @JvmField val k: Map<*, *>, @JvmField val l: Map<*, *>,
    @JvmField val m: String?, @JvmField val n: Map<*, *>, @JvmField val o: Map<*, *>,
    @JvmField val p: Map<*, *>, @JvmField val q: String, @JvmField val r: f7a?,
    @JvmField val s: rv0?, @JvmField val t: JsonElement?) {
    fun a(name: String): Boolean = f.containsDefinition(name)
    fun b(name: String): my2? = f.cached(dn4(name)) as my2?
    override fun equals(other: Any?): Boolean = this === other || (other is sv2 && a === other.a && b === other.b &&
        c === other.c && d == other.d && e == other.e && f === other.f && g == other.g && h == other.h &&
        i == other.i && j == other.j && k == other.k && l == other.l && m == other.m && n == other.n &&
        o == other.o && p == other.p && q == other.q && r == other.r && s == other.s && t == other.t)
    override fun hashCode(): Int = listOf(a,b,c,d,e,f,g,h,i,j,k,l,m,n,o,p,q,r,s,t)
        .fold(0) { acc,item -> acc*31+(item?.hashCode()?:0) }
    override fun toString(): String = "CompiledBundle(tier=$a, tokens=$b, motion=$c, routes=$d, shell=$e, entries=$f, overlayItems=$g, overlayDefinitionNames=$h, onboardingSteps=$i, onboardingBackdropComponent=$j, images=$k, videos=$l, assetsBaseUrl=$m, samples=$n, stageObjects=$o, stageObjectAssets=$p, language=$q, secureProgram=$r, blockedWords=$s, keyTransferCover=$t)"
}
