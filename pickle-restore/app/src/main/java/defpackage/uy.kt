package defpackage

/**
 * Original src/sources/defpackage/uy.java, app-facing subset.
 *
 * The restored o10 constructs only uy(o10, 24) and uy(o10, 25). The original
 * branches are: 24 returns o10.J, 25 calls o10.m() and returns Unit. o10.kt
 * currently has no m() member, so that reference stays unresolved until o10
 * owns it; no alternative body is invented here.
 */
class uy(o10Var: o10, i: Int) : () -> Any? {
    @JvmField
    val a: Int = i

    @JvmField
    val b: o10 = o10Var

    override fun invoke(): Any? {
        when (a) {
            23 -> {
                b.m()
                return Unit
            }
            24 -> return b.J
            25 -> {
                b.m()
                return Unit
            }
            else -> {
                // Original uy.java default branch: record the social request check
                // time, persist it, then schedule the friend-request work.
                val store = b.B0
                val now = System.currentTimeMillis() / 1000.0
                val value = store.E
                value.N(now, jva.b0[12])
                val tag = store.Z
                if (tag != null) {
                    store.a.L(
                        "social.requests_checked_at.$tag",
                        value.b.toString(),
                    )
                }
                // Original w36 discriminator 4 is the alarm bundle predicate.
                b.K0.a(System.currentTimeMillis()) { value ->
                    (value as android.os.Bundle).getString("pickle.trigger") == "friend_request"
                }
                return Unit
            }
        }
    }
}
