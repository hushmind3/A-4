package defpackage

/**
 * Chat sync batch item wrapping one assistant message.
 */
public final class jn2(
    @JvmField
    public val a: sm2,
) : ln2 {
    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        return other is jn2 && java.util.Objects.equals(this.a, other.a)
    }

    override fun hashCode(): Int = this.a.hashCode()

    override fun toString(): String = "Item(message=$a)"
}
