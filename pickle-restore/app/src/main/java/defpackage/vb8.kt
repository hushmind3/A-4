package defpackage

import java.io.Serializable

/** Original: src/sources/defpackage/vb8.java (classes2.dex). */
class vb8(
    @JvmField val a: Any?,
    @JvmField val b: Any?,
) : Serializable {

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is vb8) return false
        return a == other.a && b == other.b
    }

    override fun hashCode(): Int {
        val first = a?.hashCode() ?: 0
        val second = b?.hashCode() ?: 0
        return first * 31 + second
    }

    override fun toString(): String = "($a, $b)"
}
