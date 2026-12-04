package defpackage

/** Original e34 (Session); retains nullable language hint. */
class e34(@JvmField val a: Int, @JvmField val b: String?) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is e34 && a == other.a && b == other.b)

    override fun hashCode(): Int = a * 31 + (b?.hashCode() ?: 0)

    override fun toString(): String = "Session(sampleRate=$a, languageHint=$b)"
}
