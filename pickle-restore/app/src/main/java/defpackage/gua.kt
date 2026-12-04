package defpackage

import com.pickle.client.protocol.account.AccountApiRequestError
import java.util.HashMap
import java.util.LinkedHashMap
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlin.jvm.JvmField
import kotlin.jvm.JvmStatic
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.sync.Mutex
import kotlinx.serialization.KSerializer

/**
 * Original: src/sources/defpackage/gua.java (1,669 lines) and
 * apktool/smali_classes2/gua.smali.
 *
 * Restores the app-owned account contact/group/API client, limited to the
 * members that the active app sources call:
 *
 * - jva: t, A, w, x, p
 * - ez9: G, I
 * - dz9: I
 * - k83: B, r
 * - c73: y, a, i, j
 * - fz9 reaches the same G/I entry points through ez9/dz9.
 *
 * The original suspend entry points are Java methods with an explicit
 * continuation parameter. The restored callers (jva's awaitTransport,
 * ez9, dz9, c73) still pass that continuation explicitly, so each entry
 * point keeps the continuation-explicit ABI and starts the body with
 * startCoroutineUninterceptedOrReturn. The continuation is typed lc3<*>
 * (Kotlin name for kotlin.coroutines.Continuation), the same convention
 * used by k83; the original descriptor names mc3.
 *
 * B is the exception: its original parameter order is continuation-first
 * and k83 calls it as a suspend function. The continuation-first method is
 * kept with the original order, and a documented suspend bridge with the
 * k83 call shape delegates to the same body.
 *
 * The per-contact mutex table originally stores bs7 (kotlinx.coroutines
 * MutexImpl) values created with `new bs7()`. bs7 is a library internal and
 * is mapped to the public kotlinx.coroutines.sync.Mutex; the lock/unlock
 * order and the null owner are preserved. r originally stores a Tink-shaded
 * protobuf helper's yy2 (kotlinx.coroutines CompletableDeferred); that
 * library-merged helper is mapped to CompletableDeferred<Unit>.
 *
 * Omitted app members (no active call site): static D/n/e, H and the
 * instance methods C, E, b, d, f, g, h, k, m, q, s, u, v, z.
 * The JADX body of F is missing (dua/xy2/e76 join state machine); it is not
 * guessed. All omitted bodies remain available in the original Java dump.
 */
class gua(@JvmField val a: e6) {
    /** Original H: typed lookup of one user's social state. */
    fun H(userId: String?, continuation: lc3<*>): Any? =
        o("api/users/" + userId, uva.serializer(), continuation)

    /** Original gua.u: report the queued offer impression ids. */
    fun u(ids: List<*>?, continuation: lc3<*>): Any? = runCoroutine(continuation) {
        val values = ids!!.map { u96(it as String) }
        val bytes = e6.a(mapOf("offer_ids" to o96(values)))
        a.d("POST", a.g("api/offers/impressions", emptyMap()), bytes)
        Unit
    }

    @JvmField
    var b: Boolean = false

    @JvmField
    var c: Set<rva> = emptySet()

    @JvmField
    val d: HashMap<String, Mutex> = HashMap()

    /** Original c: decode api/activity/unread and return its unread count. */
    fun c(continuation: lc3<*>): Any? = runCoroutine(continuation) {
        val response = kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn<Any?> { next ->
            o("api/activity/unread", asa.serializer(), next)
        }
        (response as asa).a
    }

    /** Original o: authenticated GET followed by the existing wire decoder l. */
    fun o(path: String, serializer: KSerializer<*>, continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            l(serializer, a.d("GET", a.g(path, emptyMap()), null))
        }

    @JvmField
    val e: HashMap<String, CompletableDeferred<Unit>> = HashMap()

    /** Original A: PUT api/friends/{id}/settings. */
    fun A(str: String, str2: String?, str3: String?, continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            val fields = HashMap<String, v96>()
            if (str2 != null) fields["relation_label"] = u96(str2)
            if (str3 != null) fields["speech_style"] = u96(str3)
            val url = a.g("api/friends/$str/settings", emptyMap())
            a.d("PUT", url, e6.a(fields))
            Unit
        }

    /**
     * Original B(mc3, String, boolean): continuation-first, PUT
     * api/offers/{id}/like.
     */
    fun B(continuation: lc3<*>, str: String, z: Boolean): Any? =
        runCoroutine(continuation) {
            likeOffer(str, z)
            Unit
        }

    /**
     * Suspend bridge for k83's B(str, z) call. The original continuation-first
     * method above stays available for continuation-explicit callers.
     */
    suspend fun B(str: String, z: Boolean) {
        likeOffer(str, z)
    }

    private suspend fun likeOffer(str: String, z: Boolean) {
        val url = a.g("api/offers/$str/like", emptyMap())
        val bytes = e6.a(mapOf("on" to p96(z)))
        a.d("PUT", url, bytes)
    }

    /** Original G: PATCH api/contacts/{id}, serialized per contact id. */
    fun G(str: String, map: LinkedHashMap<*, *>, continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            val mutex = synchronized(d) { d.getOrPut(str) { Mutex() } }
            mutex.lock(null)
            try {
                requestMap("PATCH", "api/contacts/$str", map)
            } finally {
                mutex.unlock(null)
            }
        }

    /** Original I: send method/path with an optional JSON-object body, return its map. */
    fun I(continuation: lc3<*>, method: String, path: String, map: Map<*, *>?): Any? =
        runCoroutine(continuation) { requestMap(method, path, map) }

    /** Original a: POST api/chat-requests/{id}/accept. */
    fun a(str: String, continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            this.a.d("POST", this.a.g("api/chat-requests/$str/accept", emptyMap()), null)
            Unit
        }

    /** Original i: POST api/rooms and return its non-empty room_id. */
    fun i(str: String, str2: String, continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            val url = a.g("api/rooms", emptyMap())
            val bytes = e6.a(mapOf("kind" to u96(str), "user_id" to u96(str2)))
            val json = q96.c(a.d("POST", url, bytes))
            if (json != null) {
                val roomElement = json.h("room_id")
                if (roomElement != null) {
                    val roomValue = roomElement.e()
                    if (roomValue != null) {
                        val roomId = if (roomValue.length <= 0) null else roomValue
                        if (roomId != null) return@runCoroutine roomId
                    }
                }
            }
            throw AccountApiRequestError("invalid_response", null)
        }

    /** Original j: POST api/chat-requests/{id}/decline. */
    fun j(str: String, continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            a.d("POST", a.g("api/chat-requests/$str/decline", emptyMap()), null)
            Unit
        }

    /** Original p: PUT api/activity/seen. */
    fun p(continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            a.d("PUT", a.g("api/activity/seen", emptyMap()), null)
            Unit
        }

    /**
     * Original r: POST api/offers/{id}/reject. Keeps the per-offer in-flight
     * Deferred in e; it is completed and conditionally removed on both the
     * normal and throwing paths (smali catchall follows the same condition as
     * the normal path).
     */
    suspend fun r(str: String) {
        val pending = CompletableDeferred<Unit>()
        e[str] = pending
        try {
            a.d("POST", a.g("api/offers/$str/reject", emptyMap()), null)
        } finally {
            pending.complete(Unit)
            if (e[str] === pending) e.remove(str)
        }
    }

    /** Original t: POST api/users/{id}/report. */
    fun t(str: String, str2: String?, continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            val url = a.g("api/users/$str/report", emptyMap())
            val bytes = e6.a(mapOf("description" to u96(str2!!)))
            a.d("POST", url, bytes)
            Unit
        }

    /** Original w: GET api/users/search?handle=, decoded as SocialUserLookup. */
    fun w(str: String, continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            val url = a.g("api/users/search", mapOf("handle" to str))
            val bytes = a.d("GET", url, null)
            l(uva.serializer(), bytes)
        }

    /** Original x: POST api/users/search with phone/region, decoded as SocialUserLookup. */
    fun x(str: String, str2: String, continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            val url = a.g("api/users/search", emptyMap())
            val bytes = e6.a(mapOf("phone" to u96(str), "region" to u96(str2)))
            l(uva.serializer(), a.d("POST", url, bytes))
        }

    /**
     * Original y: POST api/chat-requests, returning (room_id, request_id != "").
     */
    fun y(str: String, str2: String?, continuation: lc3<*>): Any? =
        runCoroutine(continuation) {
            val url = a.g("api/chat-requests", emptyMap())
            val bytes = e6.a(mapOf("user_id" to u96(str), "message" to u96(str2!!)))
            val json = q96.c(a.d("POST", url, bytes))
            if (json != null) {
                val roomElement = json.h("room_id")
                if (roomElement != null) {
                    val roomValue = roomElement.e()
                    if (roomValue != null) {
                        val roomId = if (roomValue.length <= 0) null else roomValue
                        if (roomId != null) {
                            val requestId = json.h("request_id")?.e() ?: ""
                            return@runCoroutine vb8(roomId, requestId.isNotEmpty())
                        }
                    }
                }
            }
            throw AccountApiRequestError("invalid_response", null)
        }

    /** Original F: wait for a pending invite then reject one offer. */
    suspend fun F(str: String) {
        e[str]?.join()
        a.d("DELETE", a.g("api/offers/$str/reject"), null)
    }

    /** Original I body, shared with G so the latter does not nest bridges. */
    private suspend fun requestMap(method: String, path: String, map: Map<*, *>?): Map<*, *> {
        val url = a.g(path, emptyMap())
        val bytes = map?.let { e6.a(it as Map<String, v96>) }
        val response = a.d(method, url, bytes)
        return q96.c(response)?.d() ?: emptyMap<String, v96>()
    }

    @Suppress("UNCHECKED_CAST")
    private fun runCoroutine(continuation: lc3<*>, block: suspend () -> Any?): Any? =
        block.startCoroutineUninterceptedOrReturn(continuation as lc3<Any?>)

    companion object {
        /**
         * Original static l: decode a response body and convert every decode
         * failure to AccountApiRequestError("invalid_response", null).
         */
        @JvmStatic
        @Suppress("UNCHECKED_CAST")
        fun l(serializer: KSerializer<*>, bytes: ByteArray): Any? =
            try {
                q96.b.decodeFromString(serializer as KSerializer<Any?>, bytes.decodeToString())
            } catch (error: Throwable) {
                throw AccountApiRequestError("invalid_response", null)
            }
    }
}
