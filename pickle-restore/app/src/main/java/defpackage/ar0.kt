package defpackage

/** Original BgmLibraryEntry (src/sources/defpackage/ar0.java). */
class ar0(name: String?, sha256: String?) {
    @JvmField val a: String = name!!
    @JvmField val b: String = sha256!!

    fun a(): t96 =
        t96(linkedMapOf("name" to u96(a), "sha256" to u96(b)))

    override fun equals(other: Any?): Boolean =
        this === other || (other is ar0 && a == other.a && b == other.b)

    override fun hashCode(): Int = a.hashCode() * 31 + b.hashCode()

    override fun toString(): String = "BgmLibraryEntry(name=$a, sha256=$b)"
}
