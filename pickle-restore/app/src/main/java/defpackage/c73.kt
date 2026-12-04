package defpackage

import android.app.Application
import com.pickle.client.protocol.account.AccountApiRequestError
import com.pickle.client.protocol.support.TransportError
import java.net.URI
import java.util.ArrayList
import java.util.Collections
import java.util.HashMap
import java.util.HashSet
import java.util.LinkedHashMap
import java.util.Locale
import java.util.UUID
import java.util.concurrent.CancellationException
import kotlin.NoWhenBranchMatchedException
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn

/**
 * Original: src/sources/defpackage/c73.java (2,963 lines) and
 * apktool/smali_classes2/c73.smali.
 *
 * Restored the app-owned members reached from the current active sources:
 * k83 (C, E, a), kz9 (A, c, l, r, s, t, w, N, O, P), bz9 (D, G, M, v, a),
 * s53 (y), lx1 (u), and the remaining active Java call sites aia/r83/g53/c53
 * (B, g, p, x, a).
 *
 * Suspend entry points keep the original Java ABI (trailing lc3 continuation)
 * and start the body with startCoroutineUninterceptedOrReturn, following the
 * existing k83/jva convention. Continuation-first Java helpers are bridged
 * with awaitTransport.
 *
 * Omitted app members and reasons:
 * - a(c53,zq1,String,String,Map,double,Composer,int) Compose entry point:
 *   only the Java composable wrapper o53 calls it; no active Kotlin call site.
 * - b(sv2,...) Compose entry point: called from the active Java ev1/yje
 *   composables only, which are outside this file's call-site scope.
 * - d, j, m, n, T: no active call site in the restored Kotlin/Java sources.
 * - F: JADX body exists but only used by the old screen wrapper; no call site.
 * - H, I, J, K, S: no active call site; I/J also depend on the unrestored
 *   preference serializer cluster.
 * - f, i, h, k, q: only reached from the omitted Compose/preference members.
 *
 * Remaining active-tree blockers (referenced with their original names):
 * n03/kz6/i90/lz6/eg1 (R8-merged app coroutine lambdas), g5d/lp1/hl5/el5,
 * o10 fields h/N0/O0/r0/s0, a82/oc0/fm2/x80/df2/km2/hm2/jm2/ru3,
 * g12/ej/wi2/ui2, zq1/yq1/nxc/f86, gua.y/j/a/i, ln branch 10, v56.B(l9e),
 * and qce.a: the current restored qce.a returns Deferred while c73.M's
 * original contract returns ru3.
 */
abstract class c73 {
    companion object {
        /**
         * Original static map, same key order. Values are the original
         * R8-visible serializer lambdas vg/y53 (still unrestored classes).
         */
        @JvmField
        val a: Map<String, Any?> = mapOf(
            // Original vg discriminator 28; unrelated merged UI cases stay reference-only.
            "chat.room_kind" to { host: Any?, room: Any? ->
                val state = f(host as c53, room as dl2?)
                f86.c(if (state != null) state.b else "character")
            },
            "chat.room_title" to y53(8),
            "chat.room_peer_user_id" to y53(9),
            "chat.room_peer_display_name" to y53(10),
            "chat.room_peer_avatar_path" to y53(11),
            "chat.room_peer_relationship" to y53(12),
            "chat.room_observer" to y53(13),
            "chat.room_id" to y53(14),
            "chat.room_muted" to y53(15),
            "chat.room_avatar_path" to y53(16),
            // Original vg discriminator 29.
            "chat.room_member_count" to { host: Any?, room: Any? ->
                val state = f(host as c53, room as dl2?)
                f86.b(if (state != null) state.e else 2)
            },
            "chat.room_my_role" to y53(0),
            "chat.room_unread_count" to y53(1),
            "chat.room_request_id" to y53(2),
            "chat.room_request_role" to y53(3),
            "chat.photos" to y53(4),
            "chat.backfill_complete" to y53(5),
            "chat.archive_file_sections" to y53(6),
            "chat.archive_media_sections" to y53(7),
        )

        @Suppress("UNCHECKED_CAST")
        private fun runCoroutine(continuation: lc3<*>, block: suspend () -> Any?): Any? =
            block.startCoroutineUninterceptedOrReturn(continuation as lc3<Any?>)

        private suspend fun awaitTransport(block: (lc3<Any?>) -> Any?): Any? =
            suspendCoroutineUninterceptedOrReturn<Any?> { continuation -> block(continuation) }

        /** c73.A: vault payment-card action, then store it as a dismissed/answered card request. */
        @JvmStatic
        fun A(c53Var: c53, gcbVar: gcb, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                try {
                    val saved = c53Var.a.N.r(gcbVar)
                    awaitTransport { cont ->
                        z(c53Var, kq1(str, "saved", saved, 28), cont)
                    }
                } catch (e: AccountApiRequestError) {
                    e2f.n(e.a)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    e2f.n("transport")
                }
            }

        /** c73.B: persist a room title override. */
        @JvmStatic
        fun B(c53Var: c53, str: String) {
            c53Var.a.u(str)
        }

        /** c73.C: character body kind, portrait job and bubble tint preferences. */
        @JvmStatic
        fun C(c53Var: c53) {
            val t43Var = (c53Var.e.value as u43).l
            val kp1Var = t43Var.r
            val str7 = t43Var.v
            val str8 = t43Var.u
            val str9 = t43Var.s
            val str10 = kp1Var.a
            val str11 = t43Var.t
            val mp1Var = mp1(str10, str9, str11, str8, str7)
            val o10Var = c53Var.a
            val np1Var = o10Var.P0
            val str12 = c53Var.c
            if (np1Var.a(str12) != mp1Var) {
                val jzVar = np1Var.a
                jzVar.a("character.body_kind.$str12", str10)
                jzVar.a("character.jaum_glyph.$str12", str9)
                jzVar.a("character.jaum_material.$str12", str11)
                jzVar.a("character.jaum_color.$str12", str8)
                jzVar.a("character.solid_color.$str12", str7)
            }
            e(c53Var)
            val n03Var = o10Var.h
            val v36Var = o(c53Var)
            val density = (n03Var.a as Application).resources.displayMetrics.density
            val i = Math.round(160.0f * density)
            val str = when (kp1Var) {
                kp1.JAUM -> if (v36Var != null) "jaum:${v36Var.a()}:5:$i" else "unassigned"
                kp1.CRITTER -> "critter"
                kp1.SOLID -> "solid"
            }
            if (str != (n03Var.e as String?)) {
                n03Var.e = str
                (n03Var.f as wza?)?.cancel(null)
                n03Var.f = null
                if (kp1Var == kp1.JAUM && v36Var != null) {
                    n03Var.f = qce.f(
                        n03Var.b as ec3,
                        null,
                        null,
                        lz6(n03Var, v36Var, density, kp1Var, str, null),
                        3,
                    )
                } else {
                    qce.f(
                        n03Var.g as ec3,
                        null,
                        null,
                        i90(
                            n03Var,
                            kz6(kp1Var.a, str, null, null, null, null, null, null),
                            null,
                            null,
                            null,
                            11,
                            false,
                        ),
                        3,
                    )
                }
            }
            val qp1Var = t43Var.m
            val str3 = qp1Var?.i ?: ""
            val vb8Var = g5d.c(kp1Var, str9, str8, str3, str7)
            val str4 = if (vb8Var != null) {
                val str13 = vb8Var.a as String
                val lp1Var = vb8Var.b as lp1
                str13.javaClass
                lp1Var.javaClass
                g5d.l(str13, 1.0, lp1Var.a, lp1Var.b) ?: ""
            } else {
                ""
            }
            val vb8Var2 = g5d.c(kp1Var, str9, str8, str3, str7)
            val strL = if (vb8Var2 != null) {
                val str14 = vb8Var2.a as String
                str14.javaClass
                g5d.l(str14, 0.0, 0.6, 0.4) ?: ""
            } else {
                ""
            }
            val zEquals = str4 == t43Var.n0
            val zEquals2 = strL == t43Var.o0
            if (!(zEquals && zEquals2)) {
                c53Var.g { values ->
                    (values as t43).copy(n0 = str4, o0 = strL)
                }
                if (!zEquals) {
                    np1Var.a.a(
                        "character.bubble_tint.$str12",
                        if (str4.isEmpty()) null else str4,
                    )
                }
                if (!zEquals2) {
                    np1Var.a.a(
                        "character.body_tint_dark.$str12",
                        if (strL.isEmpty()) null else strL,
                    )
                }
            }
        }

        /** c73.D: set the current room background/flat override from k83.h. */
        @JvmStatic
        fun D(c53Var: c53) {
            val strH = k83.h(c53Var)
            val o10Var = c53Var.a
            val oc0Var = o10Var.N0
            if ((oc0Var.e as String).equals(strH)) {
                return
            }
            oc0Var.e = strH
            for (obj in (oc0Var.i as HashMap<*, *>).values) {
                val dl2Var = obj as dl2
                val gz1Var = dl2Var.b
                if (gz1Var.g().a != strH) {
                    gz1Var.p(
                        dz1.a(
                            gz1Var.g(), strH, null, null, null, null, false, false,
                            null, 0, 0, 0, null, false, false, null, false,
                            null, null, null, null, false, null, 4194302,
                        ),
                    )
                }
            }
            o10Var.b()
            e(c53Var)
        }

        /** c73.E: schedule the first-run body render when JAUM has not rendered yet. */
        @JvmStatic
        fun E(c53Var: c53) {
            val o10Var = c53Var.a
            val t43Var = (c53Var.e.value as u43).l
            if (t43Var.r == kp1.JAUM) {
                val v36Var = o(c53Var)
                if (v36Var != null) {
                    val num = t43Var.z
                    if ((num ?: 0) < 5 && v36Var != c53Var.r && c53Var.q == null) {
                        c53Var.q = qce.f(
                            o10Var.c,
                            null,
                            null,
                            ln(
                                c53Var,
                                v36Var,
                                v56.B.o(o10Var.a),
                                null,
                                10,
                            ),
                            3,
                        )
                    }
                }
            }
        }

        /** c73.G: room id or the current character room from the session store. */
        @JvmStatic
        fun G(c53Var: c53, str: String): String {
            if (str.isNotEmpty()) {
                return str
            }
            val strH = c53Var.a.r0.h()
            return strH ?: ""
        }

        /** c73.L: transport/account error message selection. */
        @JvmStatic
        fun L(exc: Exception): String {
            if (exc !is TransportError) {
                return if (exc is AccountApiRequestError) exc.a else "transport"
            }
            val str = exc.b
            if (!str.isNullOrEmpty()) {
                return str
            }
            return exc.a
        }

        /**
         * c73.M: route a user message to a room, queue attachments and start
         * the send job. Mirrors the original branch order and defaults.
         */
        @JvmStatic
        @Suppress("UNCHECKED_CAST")
        fun M(
            c53Var: c53,
            str: String,
            df2Var: df2?,
            km2Var: km2,
            tl2Var: tl2?,
            i: Int,
        ): ru3? {
            val df2Var2 = if (i and 2 != 0) null else df2Var
            val tl2Var2 = if (i and 8 != 0) null else tl2Var
            val z = i and 16 != 0
            val o10Var = c53Var.a
            val a82Var = o10Var.r0
            val z2 = km2Var is im2
            val hm2Var = hm2.a
            val strH: String?
            if (z2) {
                strH = (km2Var as im2).a.g().b
            } else if (km2Var == hm2Var) {
                strH = a82Var.h()
            } else {
                if (km2Var !is jm2) {
                    throw NoWhenBranchMatchedException()
                }
                strH = km2Var.a
                a82Var.f(strH)
            }
            if (strH == null) {
                return null
            }
            val oc0Var = o10Var.N0
            val fm2Var = a82Var.w[strH] as fm2?
            if (fm2Var == null) {
                return null
            }
            val x80VarA = if (z2) {
                val str2 = (km2Var as im2).a.g().b
                if (str2 != null) oc0Var.a(str2) else null
            } else if (km2Var == hm2Var) {
                oc0Var.d()
            } else {
                if (km2Var !is jm2) {
                    throw NoWhenBranchMatchedException()
                }
                oc0Var.a(km2Var.a)
            }
            if (x80VarA == null) {
                return null
            }
            val gf2Var = if (df2Var2 != null) {
                gf2(
                    df2Var2.a,
                    df2Var2.b,
                    df2Var2.c,
                    df2Var2.d,
                    df2Var2.e,
                    df2Var2.f,
                    df2Var2.g,
                    df2Var2.h,
                    df2Var2.i,
                )
            } else {
                null
            }
            val z3 = x80VarA.g() || (z && !x80VarA.e())
            if (z3) {
                return null
            }
            var string = str.trim()
            val list: List<Any?> = if (z) {
                (x80VarA.c.value as Iterable<*>).filter {
                    !x80VarA.s.contains((it as ga0).a)
                }
            } else {
                emptyList()
            }
            var ga0Var: ga0? = null
            if (string.isEmpty() && list.isEmpty()) {
                return null
            }
            if (string.codePointCount(0, string.length) > 20000) {
                val za0Var = x80VarA.q
                if (za0Var != null) {
                    val uuid = UUID.randomUUID()
                    val lowerCase = UUID.randomUUID().toString().lowercase(Locale.ROOT)
                    val ga0Var2 = ga0(
                        uuid, ha0.FILE, "Long message.txt", null, ib0.UPLOADING,
                        lowerCase, null, null, null, false, 4000,
                    )
                    try {
                        za0Var.q(
                            lowerCase,
                            string.toByteArray(rp1.a),
                            ja0.FILE,
                            "Long message.txt",
                            "text/plain",
                            x80VarA.r,
                        )
                        ga0Var = ga0Var2
                    } catch (e: Exception) {
                        ga0Var = null
                    }
                }
            }
            if (ga0Var != null) {
                string = ""
            }
            val arrayListX = ArrayList<Any?>(list)
            arrayListX.addAll(listOfNotNull(ga0Var))
            x80VarA.j.value = true
            val ids = ArrayList<UUID>(arrayListX.size)
            for (item in arrayListX) {
                ids.add((item as ga0).a)
            }
            val set = ids.toSet()
            x80VarA.c.value = (x80VarA.c.value as Iterable<*>).filter {
                !set.contains((it as ga0).a)
            }
            val i4 = x80VarA.t
            val arrayList4 = arrayListX.filter { (it as ga0).b == ha0.IMAGE }
            val arrayList5 = arrayList4.map { x80.j(it as ga0) }
            val arrayList6 = arrayListX.filter { (it as ga0).b != ha0.IMAGE }
            val arrayList7 = arrayList6.map { x80.j(it as ga0) }
            val arrayList8 = arrayListX.filter { (it as ga0).b != ha0.IMAGE }
            val map = HashMap<String, String?>()
            for (item in arrayList8) {
                val ga0Var3 = item as ga0
                map.putIfAbsent(x80.j(ga0Var3), ga0Var3.c)
            }
            val map2 = HashMap<String, j12>()
            val map3 = HashMap<String, io2>()
            val map4 = HashMap<String, cb0>()
            val arrayList11 = ArrayList<String>()
            for (obj11 in arrayListX) {
                val ga0Var4 = obj11 as ga0
                val strJ = x80.j(ga0Var4)
                val num2 = ga0Var4.h
                val str4 = ga0Var4.f
                val ha0Var2 = ga0Var4.b
                val str5 = ga0Var4.g
                val num3 = ga0Var4.i
                if (ha0Var2 == ha0.IMAGE && str4 == null && num2 != null && num3 != null) {
                    map2[strJ] = j12(num2, num3, if (ga0Var4.j) true else null)
                }
                val d = ga0Var4.k
                if (ha0Var2 == ha0.VIDEO && d != null) {
                    map3[strJ] = io2(num2 ?: 0, num3 ?: 0, d)
                }
                if (ga0Var4.e != ib0.UPLOADED) {
                    arrayList11.add(str5)
                    if (str4 == null) {
                        val za0Var = x80VarA.q
                        if (za0Var != null) {
                            val cb0Var = za0Var.s[str5]
                            if (cb0Var != null) {
                                map4[str5] = cb0Var
                            }
                        }
                    }
                }
            }
            val arrayList13 = arrayListX
            val objA = qce.a(
                x80VarA.b,
                kotlinx.coroutines.Dispatchers.Main,
                null,
                v80(
                    fm2Var,
                    string,
                    arrayList5,
                    arrayList7,
                    map,
                    map2,
                    map3,
                    map4,
                    gf2Var,
                    tl2Var2,
                    ga0Var,
                    arrayList13,
                    i4,
                    x80VarA,
                    arrayList11,
                    null,
                ),
                2,
            )
            return qce.a(
                o10Var.c,
                null,
                null,
                e63(objA, c53Var, null, 1),
                3,
            )
        }

        /** c73.N: accept a character chat request. */
        @JvmStatic
        fun N(c53Var: c53, str: String, str2: String?, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                try {
                    val vb8Var = awaitTransport { cont ->
                        c53Var.a.S.y(str, str2, cont)
                    } as vb8
                    val obj2 = vb8Var.a
                    if (vb8Var.b as Boolean) {
                        val jvaVar = c53Var.a.B0
                        val str3 = obj2 as String
                        val kvaVar = jvaVar.s[str] as kva?
                        if (kvaVar != null) {
                            val kvaVarA = kva.a(
                                kvaVar,
                                null,
                                null,
                                null,
                                "pending",
                                str3,
                                "requester",
                                false,
                                399,
                            )
                            val values = jvaVar.s
                            jvaVar.R(
                                if (values.isEmpty()) {
                                    mapOf(str to kvaVarA)
                                } else {
                                    LinkedHashMap(values).apply { put(str, kvaVarA) }
                                },
                            )
                        }
                    }
                    c53Var.a.B0.x(str, null)
                    a1c(obj2 as String, vb8Var.b as Boolean)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    z0c(R(e))
                }
            }

        /** c73.O: mute/unmute a room. */
        @JvmStatic
        fun O(c53Var: c53, str: String, muted: Boolean, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                val ejVar = c53Var.a.O0
                try {
                    (ejVar.b as HashMap<Any?, Any?>)[str] = muted
                    ejVar.g()
                    awaitTransport { cont ->
                        c53Var.a.s0.h(cont, str, muted)
                    }
                    val q92Var = c53Var.a.r0.d
                    if (q92Var != null) {
                        awaitTransport { cont ->
                            q92Var.J(cont, str, muted)
                        }
                    }
                    null
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    (ejVar.b as HashMap<Any?, Any?>).remove(str)
                    ejVar.g()
                    L(e)
                }
            }

        /** c73.P: pin/unpin a room. */
        @JvmStatic
        fun P(c53Var: c53, str: String, pinned: Boolean, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                val ejVar = c53Var.a.O0
                try {
                    (ejVar.c as HashMap<Any?, Any?>)[str] =
                        wi2(System.currentTimeMillis() / 1000.0, pinned)
                    ejVar.g()
                    awaitTransport { cont ->
                        c53Var.a.s0.i(cont, str, pinned)
                    }
                    val q92Var = c53Var.a.r0.d
                    if (q92Var != null) {
                        awaitTransport { cont ->
                            q92Var.K(cont, str, pinned)
                        }
                    }
                    null
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    (ejVar.c as HashMap<Any?, Any?>).remove(str)
                    ejVar.g()
                    L(e)
                }
            }

        /** c73.Q: find the direct room id for a character pair. */
        @JvmStatic
        fun Q(c53Var: c53, str: String, str2: String?): String? {
            var next: Any? = null
            val iterator = ((c53Var.a.O0.f as i59).value as Iterable<*>).iterator()
            while (true) {
                if (!iterator.hasNext()) {
                    next = null
                    break
                }
                next = iterator.next()
                val j72Var = (next as ui2).a
                if (j72Var.b == str && !j72Var.i && j72Var.m.isEmpty()) {
                    val qd2Var = j72Var.d
                    if ((qd2Var?.a) == str2) {
                        break
                    }
                }
            }
            val ui2Var = next as ui2?
            return ui2Var?.a?.a
        }

        /** c73.R: account API error surface used by the send paths. */
        @JvmStatic
        fun R(exc: Exception): String {
            val accountApiRequestError = exc as? AccountApiRequestError
            return accountApiRequestError?.a ?: "network"
        }

        /** c73.c: resend path for a queued card answer. */
        @JvmStatic
        fun c(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                try {
                    awaitTransport { cont ->
                        c53Var.a.S.a(str, cont)
                    }
                    awaitTransport { cont ->
                        c53Var.a.r0.r(cont)
                    }
                    val jvaVar = c53Var.a.B0
                    for (key in jvaVar.s.keys.toList()) {
                        jvaVar.G(key)
                    }
                    null
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    R(e)
                }
            }

        /** Original i: use the supplied controller or the currently open room. */
        @JvmStatic
        fun i(host: c53?, room: dl2?): dl2? {
            if (room != null) return room
            val id = host!!.a.r0.h() ?: return null
            return (host.a.N0.i as HashMap<*, *>)[id] as dl2?
        }

        /** Original f: prefer the room snapshot, then the pending room info. */
        @JvmStatic
        fun f(host: c53?, room: dl2?): j72? {
            val controller = i(host, room) ?: return null
            val snapshot = controller.b.g().c
            if (snapshot != null) return snapshot
            val id = controller.b.g().b ?: return null
            return host!!.a.O0.d(id)?.a
        }

        /** c73.g: resolve the character model for a room id. */
        @JvmStatic
        fun g(c53Var: c53, str: String): j72? {
            val o10Var = c53Var.a
            val dl2Var = (o10Var.N0.i as HashMap<*, *>)[str] as dl2?
            if (dl2Var != null) {
                val j72Var = dl2Var.b.g().c
                if (j72Var != null) {
                    return j72Var
                }
            }
            return o10Var.O0.d(str)?.a
        }

        /** c73.l: leave a direct chat room. */
        @JvmStatic
        fun l(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                try {
                    var next: Any? = null
                    val iterator = ((c53Var.a.O0.f as i59).value as Iterable<*>).iterator()
                    while (true) {
                        if (!iterator.hasNext()) {
                            next = null
                            break
                        }
                        next = iterator.next()
                        if ((next as ui2).a.l == str) {
                            break
                        }
                    }
                    val str2 = (next as ui2?)?.a?.a
                    awaitTransport { cont ->
                        c53Var.a.S.j(str, cont)
                    }
                    awaitTransport { cont ->
                        c53Var.a.r0.r(cont)
                    }
                    val jvaVar = c53Var.a.B0
                    for (key in jvaVar.s.keys.toList()) {
                        jvaVar.G(key)
                    }
                    if (str2 != null) {
                        val wz9Var = c53Var.a.o0
                        wz9Var.L(
                            { route ->
                                when (route) {
                                    is cx9 -> route.b == str2
                                    is cy9 -> route.b == str2
                                    else -> false
                                }
                            },
                            true,
                        )
                    }
                    null
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    R(e)
                }
            }

        /** c73.o: the JAUM appearance tuple for the current character. */
        @JvmStatic
        fun o(c53Var: c53): v36? {
            val t43Var = (c53Var.e.value as u43).l
            val str = t43Var.s
            val str2 = t43Var.t
            val str3 = t43Var.u
            if (str.isEmpty()) {
                return null
            }
            return v36(str, str2, str3)
        }

        /** c73.p: true when the current character has a live billing subscription. */
        @JvmStatic
        fun p(c53Var: c53): Boolean {
            val tg3Var = (c53Var.e.value as u43).l.k
            return tg3Var != null && tg3Var.f == true
        }

        /** c73.r: hide a room and persist its hidden sequence. */
        @JvmStatic
        fun r(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                val t43Var = (c53Var.e.value as u43).l
                if (!t43Var.c) {
                    return@runCoroutine false
                }
                val q92Var = c53Var.a.r0.d ?: return@runCoroutine false
                val num: Int? = try {
                    (q92Var.P(c82(q92Var, str, 0)) as Number).toInt()
                } catch (e: Throwable) {
                    null
                }
                if (num == null) {
                    return@runCoroutine false
                }
                val fm2Var = c53Var.a.r0.w[str] as fm2?
                if (fm2Var != null) {
                    awaitTransport { cont ->
                        fm2Var.h(num, cont)
                    }
                }
                true
            }

        /** c73.s: join a room. */
        @JvmStatic
        fun s(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                val ejVar = c53Var.a.O0
                (ejVar.d as HashSet<Any?>).add(str)
                ejVar.g()
                try {
                    try {
                        c53Var.a.s0.c(str)
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        (ejVar.d as HashSet<Any?>).remove(str)
                        ejVar.g()
                        return@runCoroutine L(e)
                    }
                    try {
                        awaitTransport { cont ->
                            c53Var.a.r0.r(cont)
                        }
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        (ejVar.d as HashSet<Any?>).remove(str)
                        ejVar.g()
                        return@runCoroutine L(e)
                    }
                    null
                } catch (e: CancellationException) {
                    throw e
                }
            }

        /** c73.t: open a character-direct room. */
        @JvmStatic
        fun t(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                try {
                    val strQ = Q(c53Var, "character_direct", str)
                    if (strQ != null) {
                        v(c53Var, strQ, null, 30)
                        return@runCoroutine null
                    }
                    val str3 = awaitTransport { cont ->
                        c53Var.a.S.i("character_direct", str, cont)
                    } as String
                    awaitTransport { cont ->
                        c53Var.a.r0.r(cont)
                    }
                    v(c53Var, str3, null, 30)
                    null
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    c53Var.a.B0.G(str)
                    R(e)
                }
            }

        /** c73.u: handle a deep link target for the current session. */
        @JvmStatic
        fun u(c53Var: c53, zq1Var: zq1, str: String) {
            val str1 = zq1Var.b
            val str2 = zq1Var.c
            val o10Var = c53Var.a
            val wz9Var = o10Var.o0
            when (zq1Var.a) {
                yq1.PROFILE_DRAFT -> {
                    wz9.K(wz9Var, kw9(str1, str), null, null, 14)
                }
                yq1.USER -> {
                    x(c53Var, str2 ?: "")
                }
                yq1.WORLD -> {
                }
                yq1.CHAT -> {
                    v(c53Var, str2 ?: "", zq1Var.e, 22)
                }
                yq1.FRIENDS -> {
                    val path = try {
                        URI(str1).path
                    } catch (t: Throwable) {
                        null
                    }
                    val trimmed = path?.trim('/') ?: ""
                    r83.f(c53Var, trimmed)
                }
                yq1.SHARING -> {
                    if (str2 == null) {
                        wz9.K(wz9Var, yw9.b, null, null, 14)
                    } else {
                        val sv2Var = o10Var.l0.j.value as sv2
                        if (nxc.b(sv2Var)) {
                            val um2Var = (o10Var.B0.j(tm2.REQUESTS_OUT) as Iterable<*>)
                                .firstOrNull {
                                    ((it as um2).a)?.a == str2
                                } as um2?
                            val json = mapOf(
                                "user_id" to f86.c(str2),
                                "display_name" to f86.c(um2Var?.a?.c ?: ""),
                            )
                            val ry9Var = ex9.b("characterSharingPerson", json, sv2Var)
                            if (ry9Var != null) {
                                wz9.K(wz9Var, ry9Var, null, null, 14)
                            }
                        } else {
                            x(c53Var, str2)
                        }
                    }
                }
                yq1.CALL -> {
                    if (str.isNotEmpty()) {
                        g53.f(c53Var, false, (wz9Var.t() ?: "chat"), str)
                    }
                }
            }
        }

        /** c73.v: convenience open from a room id with the default flags. */
        @JvmStatic
        fun v(c53Var: c53, str: String, num: Integer?, i: Int) {
            val num2 = if (i and 8 != 0) null else num
            val t09Var = if (i and 16 != 0) t09.Declared else t09.Push
            y(c53Var, str, "", false, num2, t09Var, null)
        }

        /** c73.w: open a direct chat room by user id. */
        @JvmStatic
        fun w(c53Var: c53, str: String, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                try {
                    val strQ = Q(c53Var, "direct", str)
                    if (strQ != null) {
                        v(c53Var, strQ, null, 30)
                        return@runCoroutine null
                    }
                    val str3 = awaitTransport { cont ->
                        c53Var.a.S.i("direct", str, cont)
                    } as String
                    awaitTransport { cont ->
                        c53Var.a.r0.r(cont)
                    }
                    v(c53Var, str3, null, 30)
                    null
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    R(e)
                }
            }

        /** c73.x: open the friend/contact detail route. */
        @JvmStatic
        fun x(c53Var: c53, str: String) {
            val o10Var = c53Var.a
            if (str.isEmpty()) {
                return
            }
            val sv2Var = o10Var.l0.j.value as sv2
            val str2 = if (nxc.b(sv2Var)) "friendDetail" else "contactDetail"
            val map = Collections.singletonMap("user_id", f86.c(str))
            val ry9Var = ex9.b(str2, map, sv2Var)
            if (ry9Var == null) {
                return
            }
            wz9.K(o10Var.o0, ry9Var, null, null, 14)
        }

        /** c73.y: open a room and optionally seed the composer. */
        @JvmStatic
        fun y(
            c53Var: c53,
            str: String,
            str2: String,
            z: Boolean,
            num: Integer?,
            t09Var: t09,
            o43Var: o43?,
        ) {
            val strG = G(c53Var, str)
            if (strG.isEmpty()) {
                return
            }
            val o10Var = c53Var.a
            val wz9Var = o10Var.o0
            val lo2Var = c53Var.t
            if (!wz9Var.b(cx9(strG))) {
                return
            }
            B(c53Var, strG)
            if (str2.isNotEmpty()) {
                lo2Var.g.value = kx1(strG, jx1(str2, null))
            }
            if (num != null) {
                val dl2Var = (o10Var.N0.i as HashMap<*, *>)[strG] as dl2?
                if (dl2Var != null) {
                    ((dl2Var.d.a as lr7) as jra).value = cl2(strG, num.toInt())
                }
            }
            if (strG == o10Var.r0.h()) {
                val yx3Var = wz9Var.i()
                if (yx3Var != null && wz9Var.W(yx3Var.b)) {
                    if (z) {
                        lo2Var.h = strG
                    }
                } else {
                    val zK = wz9.K(wz9Var, cx9(strG), t09Var, null, 12)
                    if (z && zK) {
                        lo2Var.h = strG
                    }
                }
            } else {
                val zK = wz9.K(wz9Var, cx9(strG), t09Var, null, 12)
                if (z && zK) {
                    lo2Var.h = strG
                }
            }
            o43Var?.invoke()
        }

        /** c73.z: persist and deliver a card-answer mutation. */
        @JvmStatic
        fun z(c53Var: c53, kq1Var: kq1, continuation: lc3<*>): Any? =
            runCoroutine(continuation) {
                try {
                    val a82Var = c53Var.a.r0
                    val q92Var = a82Var.d
                    val str = a82Var.h()
                    if (q92Var != null && str != null) {
                        val str2 = if (kq1Var.b == "dismissed") {
                            "dismissed"
                        } else {
                            "answered"
                        }
                        q92Var.H(
                                str,
                                kq1Var.a,
                                str2,
                                kq1Var.c,
                                kq1Var.d,
                                System.currentTimeMillis() / 1000.0,
                            )
                    }
                    val mo2Var = c53Var.a.s0.a(kq1Var) as mo2
                    if (mo2Var.a == "ok") {
                        zx5.e
                    } else {
                        e2f.n(mo2Var.b ?: "")
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    e2f.n("transport")
                }
            }

        /** c73.e: rebuild the character portrait descriptor. */
        @JvmStatic
        fun e(c53Var: c53) {
            val t43Var = (c53Var.e.value as u43).l
            val kp1Var = t43Var.r
            val upperCase: String = when (kp1Var) {
                kp1.JAUM -> ""
                kp1.CRITTER -> {
                    val qp1Var = t43Var.m
                    val str = withoutLeadingHash(qp1Var?.i ?: "")
                    str.uppercase(Locale.ROOT)
                }
                kp1.SOLID -> {
                    val str = withoutLeadingHash(t43Var.v)
                    str.uppercase(Locale.ROOT)
                }
            }
            val str: String = when (kp1Var) {
                kp1.JAUM -> ""
                kp1.CRITTER -> t43Var.p ?: return
                kp1.SOLID -> ""
            }
            val o10Var = c53Var.a
            val hl5Var = o10Var.R0
            val str3 = o10Var.N0.e as String
            val v36Var = o(c53Var)
            val z79Var = z79()
            z79Var.a = jl5(str3, kp1Var.a, upperCase, "")
            val strM: String = when (kp1Var) {
                kp1.JAUM -> {
                    if (v36Var != null) {
                        z79Var.a = jl5.a(z79Var.a as jl5, "portrait.png")
                        "jaum:" + v36Var.a() + ":5"
                    } else {
                        ""
                    }
                }
                kp1.CRITTER -> {
                    if (str.isNotEmpty()) {
                        z79Var.a = jl5.a(z79Var.a as jl5, "portrait.jpg")
                        oa9.n
                        "critter:" + ui1.a(str)
                    } else {
                        ""
                    }
                }
                kp1.SOLID -> ""
            }
            val el5Var = el5(z79Var.a as jl5, strM)
            if (el5Var == hl5Var.f) {
                return
            }
            hl5Var.h?.cancel(null)
            val bArr: ByteArray? = if (strM.isNotEmpty()) {
                val el5Var2 = hl5Var.f
                if (strM == el5Var2?.b) hl5Var.g else null
            } else {
                null
            }
            hl5Var.h = qce.f(
                hl5Var.b,
                null,
                null,
                eg1(bArr, kp1Var, v36Var, z79Var, hl5Var, str, el5Var, null),
                3,
            )
        }

        /** d4b.X(String, String): drop a leading marker, as used by c73.e. */
        private fun withoutLeadingHash(str: String): String =
            if (str.startsWith("#")) str.substring(1) else str
    }
}
