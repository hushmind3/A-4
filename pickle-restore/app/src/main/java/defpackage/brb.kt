package defpackage

// Original brb.java: SQLite mirror change collection.
class brb(@JvmField val a: bo9) {
    @JvmField val b=LinkedHashSet<qj7>()

    fun a(table: String,room: String?,sql: String,vararg params: Any?): Int {
        val changed=s92.k(a,sql,params.copyOf())
        if(changed>0) b.add(qj7(table,room))
        return changed
    }
    fun b(table: String,room: String?) { b.add(qj7(table,room)) }
}
