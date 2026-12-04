package defpackage

/** Original BGM IndexEntry (src/sources/defpackage/br0.java). */
class br0(sha256: String?, file: String?) {
    @JvmField val a: String = sha256!!
    @JvmField val b: String = file!!

    override fun equals(other: Any?): Boolean =
        this === other || (other is br0 && a == other.a && b == other.b)

    override fun hashCode(): Int = a.hashCode() * 31 + b.hashCode()

    override fun toString(): String = "IndexEntry(sha256=$a, file=$b)"
}
