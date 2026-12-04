package defpackage

import java.io.Serializable

/** Original kab.java synchronized lazy initializer, preserving retry and null values. */
class kab(initializer: b75) : rh6, Serializable {
    private object Uninitialized : Serializable
    @JvmField var a: b75? = initializer
    @Volatile @JvmField var b: Any? = Uninitialized
    @JvmField val c: Any = this

    override fun d(): Boolean = b !== Uninitialized

    override fun getValue(): Any? {
            val current = b
            if (current !== Uninitialized) return current
            synchronized(c) {
                val inner = b
                if (inner !== Uninitialized) return inner
                val produced = requireNotNull(a).invoke()
                b = produced
                a = null
                return produced
            }
    }

    override fun toString(): String =
        if (d()) java.lang.String.valueOf(getValue()) else "Lazy value not initialized yet."
}
