package defpackage

/**
 * Kotlin restoration of the rejected message persistence result.
 * Source and branch18 snapshot SHA: 215c361baa57966dfe55d96dd2e1ce3cf6c9d9cb.
 */
class vl2(@JvmField val a: String) : wl2 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        return other is vl2 && a == other.a
    }

    override fun hashCode(): Int = a.hashCode()

    override fun toString(): String = "Rejected(reason=$a)"
}
