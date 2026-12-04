package defpackage

import java.io.Serializable

/** Original src/sources/defpackage/ee9.java: success/failure envelope. */
class ee9(@JvmField val a: Any?) : Serializable {
    companion object {
        @JvmStatic
        fun a(obj: Any?): Throwable? = (obj as? ce9)?.a

        @JvmStatic
        fun b(obj: Any?): Int = obj?.hashCode() ?: 0
    }

    override fun equals(other: Any?): Boolean =
        other is ee9 && a == other.a

    override fun hashCode(): Int = b(a)

    override fun toString(): String =
        if (a is ce9) a.toString() else "Success($a)"
}
