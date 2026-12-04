package defpackage

/** Original y1 role 26: apply the mirror message snapshot to gz1.
 * Java body and smali_classes2/y1.smali preserve reconciliation order.
 */
class y1(@JvmField val b: gz1, @JvmField val a: Int) : Function1<Any?, Any?> {
    override fun invoke(value: Any?): Any? {
        val snapshot = value as hz1
        @Suppress("UNCHECKED_CAST")
        val messages = snapshot.a as List<cz1>
        val state = b
        val pending = state.q
        state.f = messages
        var local = state.g().s
        val localId = local?.a
        if (localId != null) {
            for (message in messages) {
                if (message.a == localId) {
                    state.i = null
                    state.h?.cancel(null)
                    state.h = null
                    local = null
                }
            }
        }
        val displayed = if (local != null) messages + local else messages
        state.p(dz1.a(state.g(), null, null, null, null, displayed,
            snapshot.e, snapshot.h, snapshot.b, snapshot.c, snapshot.d, snapshot.f,
            snapshot.g, false, false, null, false, null, null, local, null, false, null, 3928079))
        val requested = state.o
        if (requested != null) for (message in messages) {
            if (message.a == requested) state.d()
        }
        if (pending.isNotEmpty()) {
            pending.removeAll(messages.map { it.a }.toSet())
            state.r()
            if (state.r && pending.isEmpty()) state.e()
        }
        if (state.m) {
            val last = state.g().e.asReversed().firstOrNull {
                it.b != bz1.USER || java.util.Objects.equals(it.f, false)
            }
            if (last?.I == "failed") {
                state.m = false
                state.p(dz1.a(state.g(), null, null, null, null, null,
                    false, false, null, 0, 0, 0, null, false, false, null,
                    false, null, null, null, null, false, null, 4161535))
            }
        }
        state.n()
        return Unit
    }
}
