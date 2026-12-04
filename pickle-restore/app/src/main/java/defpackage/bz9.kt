package defpackage

import android.app.LocaleManager
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import java.util.ArrayList
import java.util.HashSet
import kotlin.Function3
/** Original src/sources/defpackage/bz9.java switch 0..13. */
class bz9(arity: Int, completion: lc3<*>?, @JvmField val a: Int) :
    h9b(arity, completion), Function3<Any?, Any?, Any?, Any?> {

    @JvmField var b: aia? = null
    @JvmField var c: Map<*, *>? = null

    override fun invoke(first: Any?, second: Any?, third: Any?): Any? {
        val child = bz9(3, third as lc3<*>, if (a in 0..12) a else 13)
        child.b = first as aia
        child.c = second as Map<*, *>
        return child.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val host = b!!
        val args = c!!
        CoroutineResultAbi.throwOnFailure(result)
        return when (a) {
            0 -> {
                val profile = ((host.d.e.a.getValue()) as u43).l.h0
                val path = profile?.takeIf { it.isNotEmpty() } ?: return e2f.n("no_profile_link")
                val scene = host.a.J ?: return e2f.n("no_scene")
                if (pae.g(scene, nz9.g(path, args), null)) zx5.e else e2f.n("no_scene")
            }
            1 -> {
                val manager = host.a.B0
                val query = nz9.k("query", args) ?: ""
                val text = query.trim()
                val field = manager.G
                val watcher = jva.b0[14]
                if (!java.util.Objects.equals(text, field.b as String?)) field.N(text, watcher)
                zx5.e
            }
            2 -> {
                val id = nz9.k("user_id", args)?.takeIf { it.isNotEmpty() } ?: return nz9.b
                val manager = host.a.B0
                if (!manager.n().contains(id)) {
                    manager.z.N(pia.g(manager.n(), id), jva.b0[8])
                    val token = manager.Z
                    if (token != null) {
                        jva.a0.javaClass
                        manager.Y(ys6.a(token), manager.n(), manager.m())
                    }
                    manager.E()
                }
                zx5.e
            }
            3 -> {
                val id = nz9.k("contact_id", args)?.takeIf { it.isNotEmpty() } ?: return nz9.b
                val manager = host.a.B0
                if (!manager.m().contains(id)) {
                    manager.A.N(pia.g(manager.m(), id), jva.b0[9])
                    val token = manager.Z
                    if (token != null) {
                        jva.a0.javaClass
                        manager.Y(ys6.a(token), manager.n(), manager.m())
                    }
                    manager.D()
                }
                zx5.e
            }
            4 -> {
                val id = nz9.k("offer_id", args)?.takeIf { it.isNotEmpty() } ?: return nz9.b
                val label = nz9.k("label", args)?.takeIf { it.isNotEmpty() } ?: return nz9.b
                val controller = host.d
                val quote = nz9.k("quote", args) ?: ""
                r83.a
                val credits = ((controller.e.a.getValue()) as u43).l.k
                var status: String? = "no_character_room"
                if (credits?.f == true) status = "credits_exhausted"
                else {
                    val room = c73.G(controller, "")
                    if (room.isNotEmpty()) {
                        val context = tl2("offer", id, null, null, null, null, null, null,
                            quote.takeIf { it.isNotEmpty() }, 252)
                        val action = c73.M(controller, label, null, hm2.a, context, 2)
                        if (action != null) {
                            val repository = controller.s.b
                            qce.f(controller.a.c, null, null,
                                e90(action, repository, repository.b("explore-sections",
                                    sf2(id, 14) as (kotlinx.serialization.json.JsonElement) -> kotlinx.serialization.json.JsonElement),
                                    id, null, 6), 3)
                            c73.v(controller, room, null, 14)
                            status = null
                        }
                    }
                }
                nz9.i(status)
            }
            5 -> {
                val duration = nz9.h("minutes", args) ?: return nz9.b
                val minutes = duration.toInt()
                val title = nz9.k("title", args) ?: ""
                val block = nz9.e("block_apps", args) ?: false
                qce.f(host.a.c, null, null, p59(host, ybb(title, minutes, block), null, 9), 3)
                zx5.e
            }
            6 -> {
                val id = nz9.k("offer_id", args)?.takeIf { it.isNotEmpty() } ?: return nz9.b
                val controller = host.d
                k83.a
                val state = controller.s.e
                val worker = f53(controller, null, 4)
                state.e = worker
                if ((state.b as HashSet<String>).add(id)) {
                    (state.c as ArrayList<String>).add(id)
                    if (state.d == null) {
                        state.d = qce.f((state.f as zz9).a, null, null, p59(state, worker, null, 11), 3)
                    }
                }
                zx5.e
            }
            7 -> {
                val guide = nz9.k("guide", args) ?: return nz9.b
                val dismissed = nz9.e("dismissed", args) ?: return nz9.b
                val app = host.a
                val known = app.k0.f["guide_dismissed"] as Set<*>?
                if (known == null || !known.contains(guide)) return nz9.b
                app.d.a(host.f).f("guide_dismissed." + guide, dismissed.toString())
                val counter = app.E
                counter.value = (counter.value as Number).toLong() + 1L
                zx5.e
            }
            8 -> {
                val locale = nz9.k("language", args) ?: return nz9.b
                y10.b.javaClass
                val setting = x10.a(locale) ?: return nz9.b
                val app = host.a
                val preference = app.e
                val tag = setting.a
                if (Build.VERSION.SDK_INT >= 33) {
                    val manager = (preference.c as Context).getSystemService(LocaleManager::class.java)
                    manager?.setApplicationLocales(LocaleList.forLanguageTags(tag))
                } else (preference.b as xb2).invoke(tag)
                y10.d = setting
                val changed = y10.c != setting
                y10.c = setting
                if (changed) app.a()
                c73.D(host.d)
                zx5.e
            }
            9 -> {
                val text = nz9.k("text", args)?.takeIf { !it.isBlank() } ?: return nz9.b
                val controller = host.d
                c73.a
                val room = c73.G(controller, "")
                var error: String? = "no_character_room"
                if (room.isNotEmpty()) {
                    controller.t.g.value = kx1(room, jx1(text, null))
                    c73.v(controller, room, null, 30)
                    error = null
                }
                nz9.i(error)
            }
            10 -> {
                val key = nz9.k("key", args) ?: return nz9.b
                val value = nz9.k("value", args) ?: return nz9.b
                val allowed = when (key) {
                    "text_size_level" -> {
                        val range = o10.a2.indices
                        val parsed = value.toIntOrNull()
                        parsed != null && parsed >= 0 && parsed <= range.last
                    }
                    "character_avatar_size" -> nz9.e.contains(value)
                    "chat_bubble_color" -> value.isEmpty() || nz9.d.e(value)
                    "text_size_follows_system" -> value == "true" || value == "false"
                    else -> false
                }
                if (!allowed) return nz9.b
                host.a.d.d.f(key, value)
                host.a.m()
                zx5.e
            }
            11 -> {
                val mode = nz9.k("mode", args) ?: return nz9.b
                u20.Companion.javaClass
                // Original zyd.w scans the enum entries in order for the same wire name.
                val selected = u20.entries.firstOrNull { it.a == mode } ?: return nz9.b
                val setting = host.a.f
                setting.e = selected
                (setting.c as t8).f("appearance.mode", selected.a)
                setting.h()
                setting.i()
                host.a.m()
                zx5.e
            }
            12 -> {
                val text = nz9.k("text", args) ?: return nz9.b
                val clipboard = host.a.a.getSystemService(ClipboardManager::class.java)
                    ?: return e2f.n("unavailable")
                clipboard.setPrimaryClip(ClipData.newPlainText("", text))
                zx5.e
            }
            else -> {
                val path = nz9.k("path", args)?.takeIf { it.isNotEmpty() } ?: return nz9.b
                yxe.n(host.d, path)
            }
        }
    }
}
