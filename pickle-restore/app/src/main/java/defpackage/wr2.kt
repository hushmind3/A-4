package defpackage

/** Original gia.java: built-in failure components. */
enum class gia(@JvmField val a: String) {
    BOOT_FAILURE("boot_failure"), UPDATE_REQUIRED("update_required"), ACCOUNT_READ_FAILURE("account_read_failure");
    companion object { @JvmField val c = entries }
}

/** Original wr2.java: initial screen/component definitions and persisted account id. */
class wr2 {
    companion object {
        @JvmStatic fun a(bundle: sv2): ArrayList<en4> {
            val tabs = bundle.e ?: return ArrayList(b(bundle))
            val selected = tabs.b.firstOrNull { it.a == tabs.c }
            val drawer = bundle.d["drawer"]
            val embedded = drawer?.a == vx3.Embedded && bundle.a("drawer")
            val result = ArrayList<en4>()
            for (route in listOfNotNull(selected?.b, if (embedded) "drawer" else null)) result.add(dn4(route))
            // Original hd3.a contains these two persistent overlay component names.
            for (component in listOf("live_video", "caption")) result.add(cn4(component))
            return result
        }

        @JvmStatic fun b(bundle: sv2): ArrayList<cn4> {
            val components = ArrayList<String>()
            for (entry in bundle.i.values) {
                val step = entry as cx2
                components.addAll(listOfNotNull(step.a, step.b?.b))
            }
            bundle.j?.let { components.add(it) }
            components.addAll(gia.entries.map { it.a })
            return ArrayList(components.distinct().map { cn4(it) })
        }

        @JvmStatic fun c(session: t2a?, settings: v8?): String? {
            val userId = when {
                session is r2a -> session.a!!.a
                session == s2a.a -> settings!!.d.d("login.user_id")
                session == q2a.a -> null
                else -> throw NoWhenBranchMatchedException()
            }
            return userId
        }
    }
}
