package defpackage

/** SQLite row access: original th3.java and og2.java case 12. */
class th3(@JvmField val a: ho9) {
    @JvmField val b: Lazy<Map<String?, Int>> = lazy {
        val columns = LinkedHashMap<String?, Int>()
        for (index in 0 until a.getColumnCount()) {
            columns[a.getColumnName(index)] = index
        }
        columns
    }

    fun a(name: String): Boolean = (e(name) ?: 0L) != 0L
    fun b(name: String): Double? = c(name).let { if (a.isNull(it)) null else a.getDouble(it) }
    fun c(name: String): Int = b.value[name] ?: throw IllegalArgumentException("unknown column " + name)
    fun d(name: String): Int? = e(name)?.toInt()
    fun e(name: String): Long? = c(name).let { if (a.isNull(it)) null else a.getLong(it) }
    fun f(name: String): String? = c(name).let { if (a.isNull(it)) null else a.S(it) }

    fun g(): ArrayList<String?> {
        val rows = ArrayList<String?>()
        while (a.p0()) {
            if (!a.isNull(0)) rows.add(a.S(0))
        }
        return rows
    }
}
