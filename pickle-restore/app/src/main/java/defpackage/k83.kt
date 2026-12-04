package defpackage

import com.pickle.client.protocol.account.AccountApiRequestError
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.Locale
import java.util.TreeMap
import java.util.concurrent.CancellationException
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn
import kotlin.Function1
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * Original: src/sources/defpackage/k83.java (3,546 lines) and
 * apktool/smali_classes2/k83.smali, d73.smali.
 *
 * Restored the app-owned members that the current app sources call:
 * constants a/b, A, B, C, D (with the d73 profile/character lambdas and the
 * tu9 request lambda inlined), E, G, H, I, K, L, N, O, P, Q, R, S, a, d, e,
 * f, g, h, i, j, m, n, q, r, t, u, w, x, y, z.
 *
 * The original suspend entry points are Java static methods with a trailing
 * mc3 continuation, and the restored state-machine callers pass that
 * continuation explicitly. Each entry point therefore keeps that ABI and
 * starts the coroutine body with startCoroutineUninterceptedOrReturn.
 *
 * Omitted app members (no current call site): J, M, c, k, l, o, p, s, v. The
 * JADX body of b is missing (3,448 instruction units); it is not guessed.
 */
abstract class k83 {
    companion object {
        /** Original k83.J / d83: invoke the action, swallowing non-cancellation exceptions. */
        @JvmStatic
        fun J(action: Function1<Any?, Any?>?, completion: lc3<*>?): Any? {
            val state = if (completion is d83 && (completion.b and Int.MIN_VALUE) != 0) {
                completion.apply { b -= Int.MIN_VALUE }
            } else d83(completion)
            try {
                when (state.b) {
                    0 -> {
                        CoroutineResultAbi.throwOnFailure(state.a)
                        state.b = 1
                        val result = action!!.invoke(state)
                        if (result === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) return result
                    }
                    1 -> CoroutineResultAbi.throwOnFailure(state.a)
                    else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
            }
            return Unit
        }

        @JvmField
        @Suppress("UNCHECKED_CAST")
        val a: Set<String> =
            (arrayOf<Any?>("profile", "character")).toSet() as Set<String>

        @JvmField
        @Suppress("UNCHECKED_CAST")
        val b: Set<String> =
            (arrayOf<Any?>("timer", "bgm")).toSet() as Set<String>

        @Suppress("UNCHECKED_CAST")
        private fun runCoroutine(
            continuation: lc3<*>,
            block: suspend () -> Any?
        ): Any? =
            block.startCoroutineUninterceptedOrReturn(continuation as lc3<Any?>)

        private fun t43Update(block: (t43) -> t43): Function1<Any?, Any?> =
            object : Function1<Any?, Any?> {
                override fun invoke(obj: Any?): Any? = block(obj as t43)
            }

        /** k83.A; creates a character with the supplied name. */
        @JvmStatic
        fun A(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                val outcome = S(
                    c53Var.a.N.c(
                        "POST",
                        "api/character",
                        mapOf("name" to u96(str))
                    )
                )
                if (outcome.a) {
                    c53Var.g(sf2(str, 11))
                    val store = c53Var.a.P0
                    store.a.a("character.name." + c53Var.c, str)
                }
                outcome
            }

        /** k83.B; updates the notification settings payload. */
        @JvmStatic
        fun B(
            c53Var: c53,
            linkedHashMap: LinkedHashMap<*, *>,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            S(
                c53Var.a.N.c(
                    "PUT",
                    "api/notification-settings",
                    linkedHashMap
                )
            )
        }

        /** k83.C; selects the character voice. */
        @JvmStatic
        fun C(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                val outcome = S(
                    c53Var.a.N.c(
                        "POST",
                        "api/character",
                        mapOf("voice" to u96(str))
                    )
                )
                if (outcome.a) {
                    c53Var.g(t43Update { old -> old.copy(q = str) })
                }
                outcome
            }

        /** k83.D; request path/key table comes from m(). */
        @JvmStatic
        fun D(
            c53Var: c53,
            str: String?,
            map: Map<*, *>?,
            num: Int?,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            val key = str!!
            val parameters = map!!
            val pair = m(key, parameters)
            val path = pair.a as String
            val requestParameters = pair.b as Map<*, *>

            val query = TreeMap<String, String?>()
            for ((name, value) in requestParameters) {
                query[name as String] = value as String?
            }
            val urlBuilder = c53Var.a.L.g(path, query).newBuilder()
            y10.b.javaClass
            urlBuilder.addQueryParameter("_language", y10.c.a)
            val url = urlBuilder.build().toString()

            val transport = c53Var.s.b
            val result = transport.j(url, key, num) { etag: String? ->
                @Suppress("UNCHECKED_CAST")
                val loaded = c53Var.a.N.y(
                    path,
                    etag,
                    requestParameters as Map<String, String?>
                )
                Pair(loaded.first?.g(), loaded.second)
            }
            val response = result as JsonElement
            val json = q96.a(response)
            var list: List<v96> = emptyList()

            when (key) {
                "scheduled-actions" -> {
                    val active = json.h("active")?.b() ?: list
                    val pausedValue = json.h("paused")?.b()
                    if (pausedValue != null) list = pausedValue
                    val combined = active + list
                    c53Var.s.d.clear()
                    for (item in combined) {
                        val name = item.h("name")?.e()
                        if (name != null) {
                            c53Var.s.d[name] = true
                        }
                    }
                    return@runCoroutine response
                }

                "profile" -> {
                    val update = t43Update { old ->
                        val displayName = json.h("display_name")?.e() ?: ""
                        val avatarUrl = json.h("avatar_url")?.e() ?: ""
                        val handle = json.h("handle")?.e() ?: old.e0
                        val bio = json.h("bio")?.e() ?: ""
                        val rawLinks: List<v96?> = json.h("links")?.b() ?: emptyList()
                        val links = ArrayList<zu8>()
                        for (element in rawLinks) {
                            val fields = element?.d()
                            val kind = fields?.get("kind")?.e()
                            val label = fields?.get("label")?.e()
                            val value = fields?.get("value")?.e()
                            val linkUrl = fields?.get("url")?.e()
                            val link = if (kind != null && label != null &&
                                value != null && linkUrl != null
                            ) zu8(kind, label, value, linkUrl) else null
                            if (link != null) links.add(link)
                        }
                        val profileUrl = json.h("profile_url")?.e() ?: old.h0
                        old.copy(
                            d0 = displayName,
                            e0 = handle,
                            f0 = avatarUrl,
                            g0 = bio,
                            h0 = profileUrl,
                            i0 = links
                        )
                    }
                    c53Var.g(update)
                    c73.C(c53Var)
                    return@runCoroutine response
                }

                "handoffs" -> {
                    val items = json.h("items")?.b()
                    if (items != null) list = items
                    c53Var.s.c.clear()
                    for (item in list) {
                        val name = item.h("name")?.e()
                        if (name != null) {
                            val state = e2f.q(item.h("state")?.e())
                            if (state != null) {
                                c53Var.s.c[name] = state
                            }
                        }
                    }
                    return@runCoroutine response
                }

                "scheduled-action" -> {
                    val name = Q("name", parameters)
                    if (name != null) {
                        val registeredAt = json.h("registered_at")
                        c53Var.s.d[name] =
                            !(registeredAt == null || registeredAt == r96.a)
                        return@runCoroutine response
                    }
                    return@runCoroutine response
                }

                "handoff" -> {
                    val name = Q("name", parameters)
                    if (name != null) {
                        val state = e2f.q(json.h("state")?.e())
                        if (state != null) {
                            c53Var.s.c[name] = state
                            return@runCoroutine response
                        }
                    }
                    return@runCoroutine response
                }

                "character" -> {
                    val name = json.h("name")?.e()
                    if (name != null && name.isNotEmpty()) {
                        c53Var.g(sf2(name, 11))
                        val store = c53Var.a.P0
                        store.a.a("character.name." + c53Var.c, name)
                        val status = json.h("status")
                        if (status != null) {
                            val statusFields = status.d()
                            val snapshot = if (statusFields != null) die.h(statusFields) else null
                            if (snapshot != null) {
                                c53Var.g(xb2(snapshot, 18))
                            }
                        }
                        val update = t43Update { old ->
                            val bodyKind = json.h("body_kind")?.e()
                            val kind = if (bodyKind != null) {
                                kp1.fromWire(bodyKind)
                            } else old.r
                            val avatarUrl = json.h("avatar_url")?.e() ?: ""
                            val critterAvatarUrl =
                                if (kind == kp1.SOLID) avatarUrl else null
                            val voice = json.h("voice")?.e() ?: ""
                            val jaumGlyph = json.h("jaum_glyph")?.e() ?: old.s
                            val jaumMaterial = json.h("jaum_material")?.e() ?: old.t
                            val jaumColor =
                                if (bodyKind != null) (json.h("jaum_color")?.e() ?: "")
                                else old.u
                            val solidColor =
                                if (bodyKind != null) (json.h("solid_color")?.e() ?: "")
                                else old.v
                            val portraitVersion =
                                if (bodyKind != null) {
                                    json.h("jaum_portrait_version")?.c()?.toInt()
                                } else old.z
                            val jarsRemaining =
                                json.h("jars_remaining")?.c()?.toInt() ?: old.y
                            val critterSpecies =
                                if (bodyKind != null) (json.h("critter_species_name")?.e() ?: "")
                                else old.w
                            val critterDrawnAt =
                                if (bodyKind != null) (json.h("critter_drawn_at")?.e() ?: "")
                                else old.x
                            val mapVisibility = json.h("map_visibility")?.e() ?: ""
                            val roamM = json.h("roam_radius_m")?.c() ?: old.B
                            val roamMi = json.h("roam_radius_mi")?.c() ?: old.C
                            val outingM = json.h("outing_radius_m")?.c() ?: old.D
                            old.copy(
                                o = avatarUrl,
                                p = critterAvatarUrl,
                                q = voice,
                                r = kind,
                                s = jaumGlyph,
                                t = jaumMaterial,
                                u = jaumColor,
                                v = solidColor,
                                w = critterSpecies,
                                x = critterDrawnAt,
                                y = jarsRemaining,
                                z = portraitVersion,
                                A = mapVisibility,
                                B = roamM,
                                C = roamMi,
                                D = outingM
                            )
                        }
                        c53Var.g(update)
                        c73.C(c53Var)
                        c73.E(c53Var)
                        return@runCoroutine response
                    }
                    return@runCoroutine response
                }

                else -> return@runCoroutine response
            }
        }

        /** k83.E; applies the returned action-kind list to the session stores. */
        @JvmStatic
        fun E(c53Var: c53, list: List<*>, str: String?) {
            c53Var.s.b.g(list)
            val lo2Var = c53Var.t
            val hr1Var = lo2Var.f
            val li8Var = lo2Var.c
            val iterator = list.iterator()
            while (iterator.hasNext()) {
                val kind = iterator.next() as String
                val counters = hr1Var.X as HashMap<Any?, Any?>
                counters[kind] = hr1Var.c(kind) + 1
                (hr1Var.f as mk4).c("kind:" + kind)
            }
            if (list.isNotEmpty()) {
                hr1Var.a()
            }
            val visible = ArrayList<Any?>()
            for (element in list) {
                if (a.contains(element as String)) {
                    visible.add(element)
                }
            }
            t(c53Var, visible)
            if (list.contains("handoffs")) {
                c73.a
                lo2Var.e.j()
            }
            if (str != null || list.contains("phone_call")) {
                c73.a
                if (str == null || str.isEmpty()) {
                    li8Var.b()
                } else {
                    li8Var.a(str)
                }
            }
        }

        /** k83.G; uploads/selects a character avatar and stores its URL. */
        @JvmStatic
        fun G(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                try {
                    if (str.isEmpty()) {
                        return@runCoroutine e2f.n("invalid_params")
                    }
                    val avatar = c53Var.a.N.u(str)
                    c53Var.g(
                        t43Update { old ->
                            old.copy(
                                o = avatar,
                                p = if (old.r == kp1.CRITTER) avatar else null
                            )
                        }
                    )
                    c73.e(c53Var)
                    zx5.e
                } catch (error: AccountApiRequestError) {
                    e2f.n(error.a)
                } catch (error: CancellationException) {
                    throw error
                } catch (error: Exception) {
                    e2f.n("transport")
                }
            }

        /** k83.H; opens a page/screen from a handoff or scheduled action. */
        @JvmStatic
        fun H(c53Var: c53, str: String?, str2: String?, str3: String?, str4: String?) {
            val application = c53Var.a
            val navigator = application.o0
            val credits = (c53Var.e.a.getValue() as u43).l.k
            if (credits != null && credits.f == true) {
                return
            }
            var destination = str3
            if (destination == null) {
                val current = navigator.r()
                destination = when {
                    current is rx9 -> current.b
                    current is qy9 -> current.b
                    current is lx9 -> "handoffs/" + current.b + "/plan.md"
                    current is nx9 -> "handoffs/" + current.b + "/result.md"
                    current is mx9 -> "handoffs/" + current.b
                    current == hy9.b -> "Scheduled Actions"
                    current is ey9 -> "scheduled-actions/" + current.b + "/action.md"
                    current is dy9 -> "scheduled-actions/" + current.b + "/action.md"
                    else -> "home"
                }
            }
            wz9.B
            navigator.J(true)
            qce.f(
                application.c, null, null,
                ln(application.N, str, str2, destination, str4, null, 11), 3
            )
        }

        /**
         * k83.I; dispatches an action through the ledger or the core client.
         * Original Java body is a dex dump (JADX failed); transcribed from it.
         */
        @JvmStatic
        fun I(
            c53Var: c53,
            jcbVar: jcb,
            b75Var: b75?,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            IImpl(c53Var, jcbVar, b75Var)
        }

        private suspend fun IImpl(c53Var: c53, jcbVar: jcb, b75Var: b75?): zx5 {
            try {
                val result =
                    if (jcbVar.c() == dbb.d) {
                        val onCue: ((Double) -> Unit)? =
                            if (b75Var != null) {
                                { seconds: Double ->
                                    lx1(29, c53Var, b75Var).invoke(seconds)
                                }
                            } else null
                        c53Var.b.e(jcbVar, onCue)
                    } else {
                        c53Var.a.N.h(jcbVar)
                    }
                return S(result)
            } catch (error: AccountApiRequestError) {
                return e2f.n(error.a)
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                return e2f.n("transport")
            }
        }

        /** k83.O; clears a stored profile display-name override. */
        @JvmStatic
        fun O(c53Var: c53, str: String?) {
            val current = (c53Var.e.a.getValue() as u43).l.d0
            if (current == null || current == str) {
                return
            }
            val store = c53Var.a.Q0
            val name = c53Var.c
            store.javaClass
            name.javaClass
            val preferences = store.b as jz
            val key = "profile.display_name." + name
            preferences.a(key, if (current.isEmpty()) null else current)
        }

        /** k83.K; updates the character body kind/glyph/material/color. */
        @JvmStatic
        fun K(
            c53Var: c53,
            str: String,
            str2: String?,
            str3: String?,
            str4: String?,
            str5: String?,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            val fields = LinkedHashMap<String, v96>()
            fields["kind"] = u96(str)
            if (str2 != null && str2.isNotEmpty()) {
                fields["glyph"] = u96(str2)
            }
            if (str3 != null && str3.isNotEmpty()) {
                fields["material"] = u96(str3)
            }
            if (str4 != null && str4.isNotEmpty()) {
                fields["color"] = u96(str4)
            }
            if (str5 != null && str5.isNotEmpty()) {
                fields["solid_color"] = u96(str5)
            }
            val outcome = S(
                c53Var.a.N.c("POST", "api/character/body", fields)
            )
            if (!outcome.a) {
                return@runCoroutine outcome
            }
            c53Var.g(
                t43Update { old ->
                    var updated = old.copy(r = kp1.fromWire(str))
                    if (str == "jaum" && str2 != null && str2.isNotEmpty()) {
                        updated = updated.copy(s = str2, u = str4 ?: "")
                        if (str3 != null && str3.isNotEmpty()) {
                            updated = updated.copy(t = str3)
                        }
                    }
                    if (str == "solid" && str5 != null && str5.isNotEmpty()) {
                        updated = updated.copy(v = str5)
                    }
                    updated
                }
            )
            c73.C(c53Var)
            outcome
        }

        /** k83.L; toggles an offer like and refreshes the explore-section cache. */
        @JvmStatic
        fun L(
            c53Var: c53,
            str: String,
            z: Boolean,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            val transport = c53Var.s.b
            val first = k82(str, 1, z)
            val id = transport.b("explore-sections") { value ->
                first.invoke(value) as JsonElement
            }
            val error = try {
                c53Var.a.S.B(str, z)
                null
            } catch (failure: CancellationException) {
                throw failure
            } catch (failure: Exception) {
                (failure as? AccountApiRequestError)?.a ?: "network"
            }
            if (error == null) {
                transport.c(id)
                return@runCoroutine null
            }
            transport.h.removeAll { it.b == id }
            val next = transport.f + 1
            transport.f = next
            val second = k82(str, 2, z)
            transport.a(next, { value ->
                second.invoke(value) as JsonElement
            }, "explore-sections")
            error
        }

        /**
         * k83.N; runs a suspend Function1 and converts failures to error codes.
         * The original returns null on success, otherwise the API/network code.
         */
        @JvmStatic
        fun N(
            function1: Function1<Any?, Any?>,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            try {
                suspendCoroutineUninterceptedOrReturn<Any?> { inner ->
                    function1.invoke(inner)
                }
                null
            } catch (failure: CancellationException) {
                throw failure
            } catch (failure: Exception) {
                (failure as? AccountApiRequestError)?.a ?: "network"
            }
        }

        /** k83.P; submits a review reward acknowledgment. */
        @JvmStatic
        fun P(
            c53Var: c53,
            str: String,
            str2: String,
            z: Boolean,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            S(c53Var.a.N.p(str, str2, z))
        }

        /** k83.Q; string value of a JsonObject entry. */
        @JvmStatic
        fun Q(str: String, map: Map<*, *>): String? {
            val value = map[str] as JsonElement?
            return if (value != null) R(value) else null
        }

        /** k83.R; string content of a JsonPrimitive, otherwise null. */
        @JvmStatic
        fun R(bVar: JsonElement): String? {
            val primitive = bVar as? JsonPrimitive ?: return null
            if (!primitive.isString) {
                return null
            }
            return primitive.content
        }

        /** k83.S; converts a core action result into an interpreter result. */
        @JvmStatic
        fun S(kcbVar: kcb): zx5 {
            if (!kcbVar.a()) {
                return e2f.n(kcbVar.b ?: "")
            }
            val data = kcbVar.d
            val converted: LinkedHashMap<Any?, Any?>? =
                if (data != null) {
                    val result = LinkedHashMap<Any?, Any?>(data.size)
                    for ((key, value) in data) {
                        result[key] = (value as v96).g()
                    }
                    result
                } else null
            return zx5("", converted, true)
        }

        /** k83.a; applies a control value through the action ledger. */
        @JvmStatic
        fun a(
            c53Var: c53,
            str: String,
            str2: String,
            bVar: JsonElement,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            val payload = q96.a(bVar)
            val result = c53Var.b.e(oab(str, str2, payload), null)
            result.a()
        }

        /** k83.d; applies a control action outside the ledger. */
        @JvmStatic
        fun d(c53Var: c53, jcbVar: jcb, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                val result = c53Var.b.e(jcbVar, null)
                if (!result.a()) {
                    return@runCoroutine false
                }
                val data = result.d
                if (data != null) {
                    @Suppress("UNCHECKED_CAST")
                    val fields = t96(data as Map<String, v96>).d()
                    val snapshot = if (fields != null) die.h(fields) else null
                    if (snapshot != null) {
                        c53Var.g(xb2(snapshot, 18))
                        c73.C(c53Var)
                    }
                }
                c53Var.a.o0.q?.invoke("success_notification")
                true
            }

        /** k83.e; charges energy through the ledger. */
        @JvmStatic
        fun e(c53Var: c53, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                val result = c53Var.b.e(tab.a, null)
                if (!result.a()) {
                    return@runCoroutine false
                }
                c53Var.a.o0.q?.invoke("success_notification")
                true
            }

        /** k83.f; localized app name used by the profile fallback. */
        @JvmStatic
        fun f(): String? {
            y10.b.javaClass
            when (y10.c.ordinal) {
                0 -> return "피클"
                1 -> return "Pickle"
                2 -> return "ピクル"
            }
            throw NoWhenBranchMatchedException()
        }

        /** k83.g; marks a flag/guide as seen through the core client. */
        @JvmStatic
        fun g(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                try {
                    if (str.isEmpty()) {
                        return@runCoroutine e2f.n("invalid_params")
                    }
                    c53Var.a.N.e(str)
                    zx5.e
                } catch (error: AccountApiRequestError) {
                    e2f.n(error.a)
                } catch (error: CancellationException) {
                    throw error
                } catch (error: Exception) {
                    e2f.n("transport")
                }
            }

        /** k83.h; display name with the localized fallback. */
        @JvmStatic
        fun h(c53Var: c53): String? {
            val name = (c53Var.e.a.getValue() as u43).l.l
            return if ((c53Var.h.invoke() as Boolean) || name != "Pickle") name else f()
        }

        /** k83.i; maps a batched section update, preserving untouched entries. */
        @JvmStatic
        fun i(
            bVar: JsonElement,
            function1: Function1<Any?, Any?>
        ): JsonElement {
            val root = bVar as? JsonObject ?: return bVar
            val sections = root["sections"] as? JsonArray ?: return bVar
            val mappedSections = ArrayList<JsonElement>(sections.size)
            for (element in sections) {
                var section: JsonElement = element
                val sectionObject = element as? JsonObject
                if (sectionObject != null) {
                    val items = sectionObject["items"] as? JsonArray
                    if (items != null) {
                        val mappedItems = ArrayList<JsonElement>(items.size)
                        for (item in items) {
                            if (item is JsonObject) {
                                val replaced = function1.invoke(item)
                                if (replaced != null) {
                                    mappedItems.add(replaced as JsonElement)
                                }
                            } else {
                                mappedItems.add(item)
                            }
                        }
                        val itemsArray = JsonArray(mappedItems)
                        section =
                            if (sectionObject.isEmpty()) {
                                JsonObject(mapOf("items" to itemsArray))
                            } else {
                                JsonObject(
                                    LinkedHashMap<String, JsonElement>(sectionObject)
                                        .apply { put("items", itemsArray) }
                                )
                            }
                    }
                }
                mappedSections.add(section)
            }
            val sectionsArray = JsonArray(mappedSections)
            return if (root.isEmpty()) {
                JsonObject(mapOf("sections" to sectionsArray))
            } else {
                JsonObject(
                    LinkedHashMap<String, JsonElement>(root)
                        .apply { put("sections", sectionsArray) }
                )
            }
        }

        /** k83.j; offer_id of an offer payload. */
        @JvmStatic
        fun j(cVar: JsonObject): String? {
            val offer = cVar["offer_id"]
            return if (offer != null) R(offer) else null
        }

        /** k83.m; pending-update path and query table. */
        @JvmStatic
        fun m(str: String, map: Map<*, *>): vb8 = when (str) {
            "social-link" -> {
                val kind = Q("kind", map)
                vb8("api/profile/links/" + (kind ?: ""), emptyMap<String, Any?>())
            }
            "phone_call" -> {
                val callId = Q("call_id", map)
                vb8("api/phone-calls/" + (callId ?: ""), emptyMap<String, Any?>())
            }
            "bubble" -> {
                val path = Q("path", map)
                vb8("api/bubbles/" + (path ?: ""), emptyMap<String, Any?>())
            }
            "notification_settings" ->
                vb8("api/notification-settings", emptyMap<String, Any?>())
            "handle_check" -> {
                val handle = Q("handle", map)
                vb8(
                    "api/profile/handle/check",
                    mapOf("handle" to (handle ?: ""))
                )
            }
            "character_colors" ->
                vb8("api/character/colors", emptyMap<String, Any?>())
            "profile" -> {
                val region = Locale.getDefault().country
                vb8("api/profile", mapOf("region" to region))
            }
            "vault" -> vb8("api/vault", emptyMap<String, Any?>())
            "bubbles" -> {
                val query = LinkedHashMap<String, String>()
                for (name in listOf("cursor", "date")) {
                    val value = Q(name, map)
                    if (value != null && value.isNotEmpty()) {
                        query[name] = value
                    }
                }
                vb8("api/bubbles", query)
            }
            "character" -> vb8("api/character", emptyMap<String, Any?>())
            "character_avatar_history" ->
                vb8("api/character/avatar/history", emptyMap<String, Any?>())
            "character_settings" ->
                vb8("api/character/settings", emptyMap<String, Any?>())
            else -> {
                val query = LinkedHashMap<String, String>()
                val entries = map.entries.sortedWith(compareBy { it.key as String })
                for (entry in entries) {
                    val name = entry.key as String
                    val value = entry.value as JsonElement
                    val text = R(value)
                    if (text != null && text.isNotEmpty()) {
                        query[name] = text
                    }
                }
                vb8("api/screens/" + str, query)
            }
        }

        /** k83.n; acknowledges a seen flag through the ledger. */
        @JvmStatic
        fun n(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                c53Var.g(sf2(str, 8))
                val result = c53Var.b.e(jbb(str), null)
                result.a()
            }

        /** k83.q; opens the usage screen. */
        @JvmStatic
        fun q(c53Var: c53) {
            val application = c53Var.a
            val account = application.l0.j.getValue() as sv2
            val destination = ex9.b("usage", emptyMap(), account) ?: return
            wz9.K(application.o0, destination, null, null, 14)
        }

        /** k83.r; dispatches a control action and runs the registered follow-up. */
        @JvmStatic
        fun r(
            c53Var: c53,
            jcbVar: jcb,
            b75Var: b75?,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            var previousAvatar: String? = null
            if (jcbVar is sbb) {
                val stored = (c53Var.e.a.getValue() as u43).l.f0
                previousAvatar = stored ?: ""
                c53Var.g(bi2(21))
            }
            val outcome = IImpl(c53Var, jcbVar, b75Var)
            if (outcome.a) {
                if (jcbVar is tbb) {
                    val displayName = (c53Var.e.a.getValue() as u43).l.d0
                    c53Var.g(xb2(jcbVar, 17))
                    O(c53Var, displayName)
                }
                if (jcbVar is fbb) {
                    c53Var.g(bi2(22))
                }
            } else if (previousAvatar != null) {
                c53Var.g(sf2(previousAvatar, 7))
                return@runCoroutine outcome
            }
            outcome
        }

        /** k83.u; rejects an offer and updates the explore-section cache. */
        @JvmStatic
        fun u(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                val error = try {
                    c53Var.a.S.r(str)
                    null
                } catch (failure: CancellationException) {
                    throw failure
                } catch (failure: Exception) {
                    (failure as? AccountApiRequestError)?.a ?: "network"
                }
                if (error != null) {
                    return@runCoroutine error
                }
                val filter = object : Function1<Any?, Any?> {
                    override fun invoke(obj: Any?): Any? {
                        val section = obj as JsonObject
                        return if (j(section) == str) null else section
                    }
                }
                val transport = c53Var.s.b
                val id = transport.b("explore-sections") { value ->
                    i(value, filter)
                }
                transport.c(id)
                null
            }

        /** k83.w; updates map visibility and roaming radii. */
        @JvmStatic
        fun w(
            c53Var: c53,
            linkedHashMap: LinkedHashMap<*, *>,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            val outcome = S(
                c53Var.a.N.c(
                    "PUT",
                    "api/character/settings",
                    linkedHashMap
                )
            )
            if (!outcome.a) {
                return@runCoroutine outcome
            }
            val visibility = linkedHashMap["map_visibility"] as v96?
            val radius = linkedHashMap["roam_radius_m"] as v96?
            c53Var.g(
                t43Update { old ->
                    var updated = old
                    val visibilityValue = visibility?.e()
                    if (visibilityValue != null) {
                        updated = updated.copy(A = visibilityValue)
                    }
                    val meters = radius?.c()
                    if (meters != null && meters > 0.0) {
                        val miles =
                            Math.round((meters / 1609.344) * 10.0) / 10.0
                        updated = updated.copy(
                            B = meters,
                            C = miles,
                            D = maxOf(updated.D, meters)
                        )
                    }
                    updated
                }
            )
            outcome
        }

        /** k83.x; sends a report for a user or room. */
        @JvmStatic
        fun x(
            c53Var: c53,
            str: String?,
            str2: String,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            S(c53Var.a.N.q(str, str2))
        }

        /** k83.y; sets an integration permission. */
        @JvmStatic
        fun y(
            c53Var: c53,
            str: String,
            str2: String,
            str3: String,
            str4: String,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            S(
                c53Var.a.N.c(
                    "PUT",
                    "api/integrations/" + str + "/" + str2 + "/permissions",
                    mapOf("kind" to u96(str3), "mode" to u96(str4))
                )
            )
        }

        /** k83.z; sets a character sharing audience for one connection. */
        @JvmStatic
        fun z(
            c53Var: c53,
            str: String,
            str2: String,
            continuation: lc3<*>
        ): Any? = runCoroutine(continuation) {
            S(
                c53Var.a.N.c(
                    "PUT",
                    "api/character/sharing/connections/" + str,
                    mapOf("audience" to u96(str2))
                )
            )
        }

        /** k83.t; runs the action-kind sync when the filtered list is not empty. */
        @JvmStatic
        fun t(c53Var: c53, collection: Collection<*>) {
            if (collection.isEmpty()) {
                return
            }
            qce.f(
                c53Var.a.c, null, null,
                uq1(collection, c53Var, c53Var.s.b.f, null), 3
            )
        }
    }
}
