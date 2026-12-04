package defpackage

class hrb(
    @JvmField val a: irb?,
    @JvmField val b: String?,
    @JvmField val c: String?,
    @JvmField val d: Boolean
) : kotlinx.coroutines.flow.FlowCollector<Any?> {
    override suspend fun emit(obj: Any?) {
        val str = obj as String?
        if (str!!.isNotEmpty()) {
            val irbVar = this.a!!
            val str2 = this.b
            val str3 = this.c
            val unused = irb.h
            val accumulated = synchronized(irbVar.d) {
                if (!java.util.Objects.equals(irbVar.e, str2) || !java.util.Objects.equals(irbVar.f, str3)) {
                    irbVar.e = str2
                    irbVar.f = str3
                    irbVar.g = StringBuilder()
                }
                irbVar.g.append(str)
                irbVar.g.toString()
            }
            val k11Var = this.a!!.b
            if (k11Var != null) {
                val str4 = this.b
                var filtered = accumulated
                if (filtered.contains('<') || filtered.contains('[')) {
                    filtered = irb.i.replace(irb.h.replace(filtered, ""), "")
                }
                val display = if (!filtered.contains("  ")) {
                    filtered.trim()
                } else {
                    irb.j.replace(filtered, " ").trim()
                }
                k11Var.invoke(str4, display, java.lang.Boolean.valueOf(this.d))
            }
        }
        return Unit
    }
}
