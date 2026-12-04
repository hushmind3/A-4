package defpackage

// App-authored original src/sources/defpackage/k20.java.
class k20(@JvmField val a: Map<*, *>?) : m20 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is k20 && a!!.equals(other.a))
    override fun hashCode(): Int = a!!.hashCode()
    override fun toString(): String = "Loaded(card=$a)"
}
