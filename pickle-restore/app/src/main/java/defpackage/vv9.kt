package defpackage

class vv9(@JvmField val a: Any?, @JvmField val b: Boolean, @JvmField val c: Int,
    @JvmField val d: Boolean, @JvmField val e: Boolean, @JvmField val f: Int, @JvmField val g: Int) {
    companion object {
        @JvmStatic fun a(old: vv9, a: Any?, b: Boolean, c: Int, d: Boolean, e: Boolean, f: Int, g: Int, mask: Int) =
            vv9(if(mask and 1 != 0) old.a else a, if(mask and 2 != 0) old.b else b,
                if(mask and 4 != 0) old.c else c, if(mask and 8 != 0) old.d else d,
                if(mask and 16 != 0) old.e else e, if(mask and 32 != 0) old.f else f,
                if(mask and 64 != 0) old.g else g)
    }
    override fun equals(other: Any?) = this === other || (other is vv9 && a==other.a && b==other.b && c==other.c && d==other.d && e==other.e && f==other.f && g==other.g)
    override fun hashCode(): Int = ((((((a?.hashCode()?:0)*31+java.lang.Boolean.hashCode(b))*31+c)*31+java.lang.Boolean.hashCode(d))*31+java.lang.Boolean.hashCode(e))*31+f)*31+g
    override fun toString() = "State(data=$a, failed=$b, reloadCount=$c, loadingMore=$d, nextPageFailed=$e, nextPageRevealCount=$f, dataGeneration=$g)"
}
