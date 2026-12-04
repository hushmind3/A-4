package defpackage

// Source: src/sources/defpackage/gz5.java — both original callback branches.
class gz5(@JvmField val b: hz5, @JvmField val a: Int) : q75 {
    override fun invoke(first: Any?, second: Any?): Any? {
        val name = first as String
        return if (a == 0) {
            val field = second as String
            (b.d.a[name] as en7?)?.c?.get(field)
        } else {
            val flag = second as Boolean
            val callback = b.q?.g
            if (callback == null) false else callback.invoke(name, flag) as Boolean
        }
    }
}
