package defpackage

import kotlinx.serialization.KSerializer

// Original i8.java: snapshot-to-wire conversion.
class i8 {
    companion object {
        @JvmStatic fun a(snapshot: k8): j8 {
            val entry = when (val state = snapshot.d) {
                is s7 -> "flow:" + state.a
                t7.a -> "session"
                else -> throw NoWhenBranchMatchedException()
            }
            val facts = snapshot.e
            val wire = x38(
                facts.a, facts.b, facts.c, facts.d, facts.e, facts.f,
                facts.g, facts.h, facts.i, facts.j, facts.k, facts.l,
                facts.m, facts.n, facts.o, facts.p, facts.q, facts.s,
                facts.t, facts.u, facts.v.map { nt7(it as String) }
            )
            return j8(snapshot.a, snapshot.b, snapshot.c, entry, wire, snapshot.f, snapshot.g)
        }
    }
    fun serializer(): KSerializer<j8> = j8.serializer()
}
