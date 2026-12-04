package defpackage
import kotlinx.serialization.json.JsonElement
class xx3(@JvmField val a: JsonElement, @JvmField val b: JsonElement, @JvmField val c: JsonElement,
    @JvmField val d: JsonElement, @JvmField val e: Map<*, *>, @JvmField val f: Map<*, *>,
    @JvmField val g: JsonElement?, @JvmField val h: Map<*, *>, @JvmField val i: Map<*, *>,
    @JvmField val j: f7a?, @JvmField val k: JsonElement?, @JvmField val l: JsonElement?, @JvmField val m: String?) {
    companion object {
        @JvmStatic fun a(old: xx3, d: JsonElement?, g: JsonElement?, j: f7a?, mask: Int): xx3 =
            xx3(old.a, old.b, old.c, if (mask and 8 != 0) old.d else requireNotNull(d), old.e, old.f,
                if (mask and 64 != 0) old.g else g, old.h, old.i, if (mask and 512 != 0) old.j else j,
                old.k, old.l, old.m)
    }
    override fun equals(other: Any?): Boolean = this === other || (other is xx3 && a == other.a && b == other.b &&
        c == other.c && d == other.d && e == other.e && f == other.f && g == other.g && h == other.h &&
        i == other.i && j == other.j && k == other.k && l == other.l && m == other.m)
    override fun hashCode(): Int = listOf(a,b,c,d,e,f,g,h,i,j,k,l,m).fold(0) { acc, item -> acc * 31 + (item?.hashCode() ?: 0) }
}
