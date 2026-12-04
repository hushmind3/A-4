package defpackage

/** Original m1b.java: mirror statement cache, retaining its access order and busy leases. */
class m1b(@JvmField val a: bo9?) : bo9 {
    @JvmField val b = java.util.LinkedHashMap<String, p51>(256, 0.75f, true)

    override fun close() {
        for (entry: p51? in b.values) {
            val statement = entry!!
            try {
                statement.a.close()
            } catch (_: Throwable) {
            }
        }
        b.clear()
        a!!.close()
    }

    override fun t0(str: String): ho9 {
        val cached = b[str]
        if (cached != null) {
            if (cached.b) return a!!.t0(str)
            cached.b = true
            return cached
        }
        if (b.size >= 128) {
            val iterator = b.values.iterator()
            while (iterator.hasNext()) {
                val entry: p51? = iterator.next()
                val statement = entry!!
                if (!statement.b) {
                    iterator.remove()
                    try {
                        statement.a.close()
                    } catch (_: Throwable) {
                    }
                    break
                }
            }
        }
        val statement = p51(a!!.t0(str))
        statement.b = true
        b[str] = statement
        return statement
    }
}
