package defpackage

/**
 * Original y87.java ordered map builder. b() irreversibly freezes the map,
 * returning the canonical frozen empty instance when it has no entries.
 */
class y87(capacity: Int = 8) : LinkedHashMap<Any?, Any?>(capacity) {
    @JvmField var A1: Boolean = false

    companion object {
        @JvmField val B1: y87 = y87(0).apply { A1 = true }
    }

    fun c() {
        if (A1) throw UnsupportedOperationException("Map is read-only")
    }

    fun b(): y87 {
        c()
        A1 = true
        return if (isEmpty()) B1 else this
    }

    override fun put(key: Any?, value: Any?): Any? {
        c()
        return super.put(key, value)
    }

    override fun putAll(from: Map<out Any?, Any?>) {
        c()
        super.putAll(from)
    }

    override fun remove(key: Any?): Any? {
        c()
        return super.remove(key)
    }

    override fun clear() {
        c()
        super.clear()
    }
}
