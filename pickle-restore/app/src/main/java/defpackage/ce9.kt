package defpackage

import java.io.Serializable

/** Original src/sources/defpackage/ce9.java: failure wrapper used by secure results. */
class ce9(@JvmField val a: Throwable) : Serializable {
    init {
        a.javaClass
    }

    override fun equals(other: Any?): Boolean =
        other is ce9 && a == other.a

    override fun hashCode(): Int = a.hashCode()

    override fun toString(): String = "Failure($a)"
}
