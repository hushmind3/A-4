package defpackage

class lb9(@JvmField val a: qw2, @JvmField val b: String, @JvmField val c: String?, @JvmField val d: hb9?, @JvmField val e: qw2?) {
    override fun equals(other: Any?): Boolean = this === other || (other is lb9 && a == other.a && b == other.b && c == other.c && d == other.d && e == other.e)
    override fun hashCode(): Int = ((((a.hashCode()) * 31 + b.hashCode()) * 31 + (c?.hashCode() ?: 0)) * 31 + (d?.hashCode() ?: 0)) * 31 + (e?.hashCode() ?: 0)
    override fun toString(): String = "RepeatSpec(source=$a, itemName=$b, idField=$c, filter=$d, where=$e)"
}
