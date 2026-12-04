package defpackage

/** Original BgmOffer value model (gr0.java). */
class gr0(track: String?, title: String?, @JvmField val c: Int) {
    @JvmField val a: String = track!!
    @JvmField val b: String = title!!

    override fun equals(other: Any?): Boolean =
        this === other || (other is gr0 && a == other.a && b == other.b && c == other.c)

    override fun hashCode(): Int =
        (a.hashCode() * 31 + b.hashCode()) * 31 + c

    override fun toString(): String =
        "BgmOffer(track=$a, title=$b, bytes=$c)"
}
