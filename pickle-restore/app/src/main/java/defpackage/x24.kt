package defpackage

/** Original x24 (Held); preserves field names and the two-field value contract. */
class x24(@JvmField val a: String, @JvmField val b: Int) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is x24 && a == other.a && b == other.b)

    override fun hashCode(): Int = a.hashCode() * 31 + b

    override fun toString(): String = "Held(transcript=$a, coveredBytes=$b)"
}
