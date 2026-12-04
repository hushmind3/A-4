package defpackage

/**
 * Original src/sources/defpackage/jx1.java: a chat composer draft.
 * equals/hashCode/toString keep the exact original data-class formulas.
 */
class jx1(
    @JvmField val a: String,
    @JvmField val b: df2?,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is jx1) {
            return false
        }
        return a == other.a && b == other.b
    }

    override fun hashCode(): Int {
        val textHash = a.hashCode() * 31
        return textHash + (b?.hashCode() ?: 0)
    }

    override fun toString(): String = "ChatComposerDraft(text=$a, reply=$b)"
}
