package defpackage

import java.util.ArrayList
import java.util.LinkedHashMap
import kotlinx.serialization.json.JsonElement

/**
 * APK original: src/sources/defpackage/s53.java.
 * User/social/activity commands: switch arms 0..18 and default preserved.
 * No added flags, callback invocations, fallback values or network endpoints.
 */
class s53(host: c53, kind: Int) : b75 {
    @JvmField val a: Int = kind
    @JvmField val b: c53 = host

    override fun invoke(): Any? {
        val controller = b
        return when (a) {
            0 -> {
                k83.q(controller)
                Unit
            }
            1 -> nxc.b(controller.a.l0.j.getValue() as sv2)
            2 -> (controller.e.a.getValue() as u43).l.o
            3 -> g53.h(controller)
            4 -> {
                val store = controller.a.B0
                val profiles = store.j(tm2.BLOCKED)
                val ids = ArrayList<String>()
                for (profile in profiles) {
                    // Original Java dereferences um2.a directly; keep the NPE contract.
                    ids.add((profile as um2).a!!.a)
                }
                val blockedIds = ids.toSet()
                val matches = LinkedHashMap<Any?, Any?>()
                for ((key, value) in store.n) {
                    if ((value as String?) == "blocked") {
                        matches[key] = value
                    }
                }
                pia.f(blockedIds, matches.keys)
            }
            5 -> controller.a.d.d.d("character_avatar_size")
                // StringResourceStyler.VALUE_NORMAL; the Stytch object is private in its file.
                ?: "normal"
            6 -> controller.a.u1.b
            7 -> controller.a.r0.q
            8 -> {
                controller.u.s.value = true
                Unit
            }
            9 -> {
                c73.y(controller, "", "", false, null, t09.Declared, o43(controller, 25))
                Unit
            }
            10 -> {
                k83.q(controller)
                Unit
            }
            11 -> {
                val app = controller.a
                val account = app.l0.j.getValue() as sv2
                val destination = ex9.b("account", emptyMap(), account)
                if (destination != null) wz9.K(app.o0, destination, null, null, 14)
                Unit
            }
            12 -> {
                val navigation = controller.a.o0
                wz9.B
                val top = navigation.p()
                if (top != null) navigation.I(top.a, null)
                Unit
            }
            13 -> controller.a.N0.e as String?
            14 -> {
                controller.v.b = controller.s.b.f
                val social = controller.a.B0
                social.J = true
                social.I++
                social.H.N(0, jva.b0[15])
                Unit
            }
            15 -> {
                val app = controller.a
                val pending = controller.s.b
                val waiting = pending.m
                val snapshot = ArrayList<ou9>()
                for (entry in waiting) snapshot.add(entry as ou9)
                // et2.x(waiting, us9(24)): CollectionsKt.removeAll with a predicate
                // whose body is a cast then `true`, i.e. an unconditional clear.
                waiting.clear()
                for (entry in snapshot) entry.b.complete(false)

                // tu9.d returns kotlin.Pair (original vb8), whose a field is first.
                val rawActivity = pending.d("activity")?.first as JsonElement?
                if (!pending.f(controller.v.b) || rawActivity == null) {
                    val social = app.B0
                    if (social.J) {
                        social.J = false
                        if (social.K <= 0) {
                            val generation = social.I + 1
                            social.I = generation
                            val observer = social.f
                            if (observer != null) {
                                // qce.f takes a q75 function type; a8 is the original
                                // q75 lambda. Keep the original state fields d/c/e.
                                qce.f(social.b, null, null, { scope: Any?, continuation: Any? ->
                                    a8(d = social, c = generation, e = observer, completion = null, a = 17)
                                        .invoke(scope, continuation)
                                }, 3)
                            }
                        }
                    }
                } else {
                    val pendingActivity = q96.a(rawActivity)
                    if (ys6.s(pendingActivity).isEmpty()) {
                        val social = app.B0
                        if (social.J) {
                            social.J = false
                            if (social.K <= 0) {
                                val generation = social.I + 1
                                social.I = generation
                                val observer = social.f
                                if (observer != null) {
                                    qce.f(social.b, null, null, { scope: Any?, continuation: Any? ->
                                        a8(d = social, c = generation, e = observer, completion = null, a = 17)
                                            .invoke(scope, continuation)
                                    }, 3)
                                }
                            }
                        }
                    } else {
                        qce.f(app.c, null, null, v43(controller, null, 20), 3)
                    }
                }
                Unit
            }
            16 -> {
                controller.u.s.value = false
                Unit
            }
            17 -> {
                controller.u.t.value = false
                Unit
            }
            18 -> {
                controller.u.s.value = false
                Unit
            }
            else -> {
                controller.u.t.value = false
                Unit
            }
        }
    }
}
