package defpackage

class gob(@JvmField val a: Double, @JvmField val b: Double, @JvmField val c: Double, @JvmField val d: Double, @JvmField val e: gob?) : hob {
    companion object { @JvmStatic fun a(light: gob,dark: gob)=gob(light.a,light.b,light.c,light.d,dark) }
    override fun equals(other: Any?) = this === other || (other is gob && java.lang.Double.compare(a,other.a) == 0 && java.lang.Double.compare(b,other.b) == 0 && java.lang.Double.compare(c,other.c) == 0 && java.lang.Double.compare(d,other.d) == 0 && e == other.e)
    override fun hashCode(): Int = ((((a.hashCode()) * 31 + b.hashCode()) * 31 + c.hashCode()) * 31 + d.hashCode()) * 31 + (e?.hashCode() ?: 0)
    override fun toString() = "Rgba(red=$a, green=$b, blue=$c, alpha=$d, dark=$e)"
}
