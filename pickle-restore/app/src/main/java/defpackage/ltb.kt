package defpackage

import java.io.Serializable

class ltb(@JvmField val a: Any?, @JvmField val b: Any?, @JvmField val c: Any?) : Serializable {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ltb) return false
        return java.util.Objects.equals(a, other.a) && java.util.Objects.equals(b, other.b) && java.util.Objects.equals(c, other.c)
    }

    override fun hashCode(): Int {
        val first = (a?.hashCode() ?: 0) * 31
        val second = (first + (b?.hashCode() ?: 0)) * 31
        return second + (c?.hashCode() ?: 0)
    }

    override fun toString(): String = "(" + a + ", " + b + ", " + c + ')'
}
