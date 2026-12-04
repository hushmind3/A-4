package defpackage

/**
 * Three-list batch persisted by the chat sync transaction.
 */
public final class en2 {
    @JvmField
    public val a: List<*>

    @JvmField
    public val b: List<*>

    @JvmField
    public val c: List<*>

    public constructor(list: List<*>, list2: List<*>, list3: List<*>) {
        this.a = list
        this.b = list2
        this.c = list3
    }

    public constructor(list: List<*>?, list2: List<*>?, list3: List<*>?, mask: Int) : this(
        if (mask and 1 != 0) emptyList<Any?>() else list!!,
        if (mask and 2 != 0) emptyList<Any?>() else list2!!,
        if (mask and 4 != 0) emptyList<Any?>() else list3!!,
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is en2) {
            return false
        }
        return java.util.Objects.equals(this.a, other.a) &&
            java.util.Objects.equals(this.b, other.b) &&
            java.util.Objects.equals(this.c, other.c)
    }

    override fun hashCode(): Int {
        val first = this.a.hashCode() * 31
        val second = (this.b.hashCode() + first) * 31
        return this.c.hashCode() + second
    }

    override fun toString(): String =
        "ChatSyncBatch(items=$a, reactions=$b, cardStates=$c)"
}
