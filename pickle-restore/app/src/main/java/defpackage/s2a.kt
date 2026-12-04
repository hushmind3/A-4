package defpackage

// Original: src/sources/defpackage/s2a.java; unreadable sealed session.
class s2a : t2a {
    companion object { @JvmField val a = s2a() }

    override fun equals(other: Any?): Boolean = this === other || other is s2a

    override fun hashCode(): Int = 227845521

    override fun toString(): String = "Unreadable"
}
