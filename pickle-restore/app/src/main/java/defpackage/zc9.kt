package defpackage

class zc9(@JvmField val a: en7, @JvmField val b: jn7?, @JvmField val c: xre?, @JvmField val d: xre?, @JvmField val e: String?, @JvmField val f: qw2?, @JvmField val g: dn7?, @JvmField val h: en7?, @JvmField val i: yc9?, @JvmField val j: yc9?, @JvmField val k: qw2?, @JvmField val l: Boolean, @JvmField val m: Boolean) {
    constructor(a: en7,b: jn7?,c: xre?,d: xre?,f: qw2?,g: dn7?,h: en7?,i: yc9?,j: yc9?,k: qw2?,l: Boolean,m: Boolean,mask: Int):
        this(a,b,c,d,null,if(mask and 32!=0) null else f,if(mask and 64!=0) null else g,
            if(mask and 128!=0) null else h,if(mask and 256!=0) null else i,if(mask and 512!=0) null else j,
            if(mask and 1024!=0) null else k,if(mask and 2048!=0) false else l,if(mask and 4096!=0) true else m)
    companion object {
        @JvmStatic fun a(old: zc9,name: String?)=zc9(old.a,old.b,old.c,old.d,name,old.f,old.g,old.h,old.i,old.j,old.k,old.l,old.m)
    }
    override fun equals(other: Any?) = this === other || (other is zc9 && a == other.a && b == other.b && c == other.c && d == other.d && e == other.e && f == other.f && g == other.g && h == other.h && i == other.i && j == other.j && k == other.k && l == other.l && m == other.m)
    override fun hashCode(): Int = ((((((((((((a.hashCode()) * 31 + (b?.hashCode() ?: 0)) * 31 + (c?.hashCode() ?: 0)) * 31 + (d?.hashCode() ?: 0)) * 31 + (e?.hashCode() ?: 0)) * 31 + (f?.hashCode() ?: 0)) * 31 + (g?.hashCode() ?: 0)) * 31 + (h?.hashCode() ?: 0)) * 31 + (i?.hashCode() ?: 0)) * 31 + (j?.hashCode() ?: 0)) * 31 + (k?.hashCode() ?: 0)) * 31 + java.lang.Boolean.hashCode(l)) * 31 + java.lang.Boolean.hashCode(m)
    override fun toString() = "ResolvedMotion(atom=$a, curve=$b, duration=$c, delay=$d, phaseResetLocal=$e, animateOn=$f, transition=$g, transitionAtom=$h, exitTransition=$i, enterTransition=$j, transitionAnchor=$k, hapticOnChange=$l, playsAtomHaptic=$m)"
}
