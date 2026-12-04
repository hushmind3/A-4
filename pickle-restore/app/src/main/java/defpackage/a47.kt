package defpackage

import com.pickle.client.app.auth.LoginSessionRequestError
import android.os.SystemClock
import java.io.IOException
import java.util.LinkedHashMap
import java.util.TimeZone
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.Json
import okhttp3.HttpUrl
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

/**
 * PARTIAL original a47 HTTP authentication executor.
 * Exact source: src/sources/defpackage/a47.java
 * Reference bytecode: apktool/smali_classes2/a47.smali
 *
 * Transcribed: constructor and fields, b, c, d, j, n, a, f, g, h, l, m, o.
 * Original methods e, i remain unported; those have
 * authentication, retries and suspending branches. Not full class parity.
 */
class a47(@JvmField val a: HttpUrl) {
    /** Original h / s37; JSON puts verified against a47.smali. */
    suspend fun h(phone: String, region: String, carrier: String, identityTicket: String?): mi8 {
        val fields = linkedMapOf<String, JsonElement>(
            "phone" to JsonPrimitive(phone),
            "region" to JsonPrimitive(region)
        )
        if (identityTicket != null) fields["identity_ticket"] = JsonPrimitive(identityTicket)
        if (carrier.isNotEmpty()) fields["carrier"] = JsonPrimitive(carrier)
        val response = l(l37(i20.c, phone, "api/login-sessions/phone-code",
            JsonObject(fields), emptyMap<String, String>(), null))
        val pending = response["pending_id"]?.e()
        if (pending != null && pending.isNotEmpty()) {
            return mi8(pending, response["expires_in"]?.c()?.toInt() ?: 0)
        }
        throw b()
    }

    companion object {
        @JvmField val f: MediaType = "application/json".toMediaType()

        @JvmStatic
        fun b(): LoginSessionRequestError =
            LoginSessionRequestError("invalid_response", 200, null, null, null, 124)

        /** Original m and its tv discriminator-0 key comparison. */
        @JvmStatic
        suspend fun m(request: l37, owner: com.pickle.client.app.auth.b?): Boolean {
            val key = request.f ?: return false
            return withContext(owner!!.h) {
                if (!owner.f()) false else {
                    val current = owner.j
                    if (current == null) true
                    else if (key == current) false
                    else {
                        val oldPoint = nxc.c(key)
                        if (oldPoint == null) false else {
                            val newPoint = nxc.c(current)
                            newPoint != null && oldPoint != newPoint
                        }
                    }
                }
            }
        }

        /**
         * Smali confirmed every app_proof field; Jadx omitted several puts.
         * Null signature, not an absent key, serializes as JsonNull.
         */
        @JvmStatic
        fun d(source: JsonObject, proof: g20?): JsonObject {
            if (proof == null) return source
            val fields = LinkedHashMap<String, JsonElement>()
            fields["signature"] = proof.a?.let(::JsonPrimitive) ?: JsonNull
            fields["key_ticket"] = JsonPrimitive(proof.b)
            val counter = proof.c
            if (counter != null) fields["counter"] = JsonPrimitive(counter)
            val challenge = proof.d
            if (challenge != null) fields["challenge"] = JsonPrimitive(challenge)
            val requestPublicKey = proof.e
            if (requestPublicKey != null)
                fields["request_public_key"] = JsonPrimitive(requestPublicKey)

            val encodedProof = JsonObject(fields)
            val result = if (source.isEmpty())
                mapOf("app_proof" to encodedProof)
            else
                LinkedHashMap<String, JsonElement>(source).also {
                    it["app_proof"] = encodedProof
                }
            return JsonObject(result)
        }
    }

    @JvmField val b: OkHttpClient = u6.a()
    @JvmField val c: () -> Double = { SystemClock.elapsedRealtime() / 1000.0 }
    @JvmField val d: OkHttpClient = b.newBuilder()
        .retryOnConnectionFailure(false)
        .followRedirects(false)
        .followSslRedirects(false)
        .build()
    @Volatile @JvmField var e: com.pickle.client.app.auth.b? = null

    /** Original c, recovered from a47.smali; Jadx inverted and dropped branches. */
    suspend fun c(request: k37?): x47 {
        fb7.d.await()
        val payload: JsonObject
        val credential: String
        when (request) {
            is j37 -> {
                credential = request.a
                payload = JsonObject(linkedMapOf(
                    "kind" to JsonPrimitive("stytch_session"),
                    "session_jwt" to JsonPrimitive(credential),
                ))
            }
            is h37 -> {
                credential = request.b
                payload = JsonObject(linkedMapOf(
                    "kind" to JsonPrimitive("id_token"),
                    "provider" to JsonPrimitive(request.a.a),
                    "id_token" to JsonPrimitive(credential),
                ))
            }
            is i37 -> {
                credential = request.a
                payload = JsonObject(linkedMapOf(
                    "kind" to JsonPrimitive("phone_code"),
                    "pending_id" to JsonPrimitive(credential),
                    "code" to JsonPrimitive(request.b),
                ))
            }
            else -> throw NoWhenBranchMatchedException()
        }
        val transport = l37(i20.d, credential, "api/login-sessions", payload, emptyMap<Any?, Any?>(), null)
        val parsed: Map<String, v96> = l(transport)
        val status = parsed["status"]?.e()
        if (status == "issued") {
            val user = parsed["user_id"]?.e()
            val token = parsed["login_session_token"]?.e()
            val jwt = parsed["login_session_jwt"]?.e()
            val expires = parsed["expires_at"]?.e()
            if (user == null || token == null || jwt == null || expires == null) throw b()
            val session = s26(user, token, jwt, expires)
            val key = if (transport.g.isInitialized()) transport.g.value else null
            return v47(session, key, transport.i)
        }
        if (status == "phone_verification_required") {
            val ticket = parsed["identity_ticket"]?.e()
            if (ticket != null && ticket.isNotEmpty()) return w47(ticket)
            throw b()
        }
        throw b()
    }

    /** Original l: proof-required, counter repair and enrollment retry state machine. */
    @Suppress("UNCHECKED_CAST")
    suspend fun l(request: l37): Map<String, v96> {
        val owner = e ?: return o(request, null)
        var proof = withContext(owner.h,
            vv(request.a, owner, request.h, request.b, request.f, null, null, 0) as suspend ye3.() -> g20?)
        var enrollment: u10? = null
        var repairedCounter = false
        while (true) {
            try {
                return o(request, proof)
            } catch (failure: LoginSessionRequestError) {
                if (failure.b != 401 || failure.a != "app_proof_required") throw failure
                if (failure.d == "key_mismatch") throw failure
                if (failure.d == "counter_behind") {
                    val floor = failure.e
                    if (!repairedCounter && floor != null) {
                        repairedCounter = true
                        proof = withContext(owner.h,
                            vv(request.a, owner, request.h, request.b, request.f, floor, null, 0) as suspend ye3.() -> g20?)
                        if (proof == null) throw failure.a(u10.d, m(request, owner))
                        continue
                    }
                    throw failure.a(enrollment, false)
                }
                if (enrollment != null) throw failure.a(enrollment, false)
                if (m(request, owner)) throw failure.a(null, true)
                enrollment = withContext(owner.h, sv(owner, null, 0) as suspend ye3.() -> u10)
                proof = withContext(owner.h,
                    vv(request.a, owner, request.h, request.b, request.f, null, null, 0) as suspend ye3.() -> g20?)
                if (proof != null) continue
                val changed = m(request, owner)
                val outcome = if ((request.f == null || changed) && enrollment != u10.a) enrollment else u10.d
                throw failure.a(outcome, changed)
            }
        }
    }

    /** Original o: retry IOException once, regenerate proof, and retain sentAt order. */
    @Suppress("UNCHECKED_CAST")
    suspend fun o(request: l37, proof: g20?): Map<String, v96> {
        try {
            request.i = c.invoke()
            return n(request.c!!, d(request.d, proof), request.e as Map<String, String>, d)
        } catch (_: java.io.InterruptedIOException) {
            throw LoginSessionRequestError("transport", null, null, null, null, 124)
        } catch (_: IOException) {
            // Continue at the original single retry label.
        }
        val owner = e
        val regenerated = if (owner == null) null else withContext(owner.h,
            vv(request.a, owner, request.h, request.b, request.f, null, null, 0) as suspend ye3.() -> g20?)
        request.i = c.invoke()
        return j(request.c!!, d(request.d, regenerated), request.e as Map<String, String>, d)
    }

    /** Original j: n errors from IOException are converted to 'transport'. */
    suspend fun j(
        endpoint: String,
        body: JsonObject?,
        headers: Map<String, String>,
        client: OkHttpClient
    ): Map<String, v96> {
        try {
            return n(endpoint, body, headers, client)
        } catch (failure: IOException) {
            throw LoginSessionRequestError("transport", null, null, null, null, 124)
        }
    }

    /**
     * Original n: POST, empty-body media type omission, exact header order,
     * Dispatchers.IO execution and full byte-array response read.
     */
    suspend fun n(
        endpoint: String,
        body: JsonObject?,
        headers: Map<String, String>,
        client: OkHttpClient
    ): Map<String, v96> {
        val requestBody = if (body == null)
            byteArrayOf().toRequestBody(null)
        else
            Json.encodeToString(JsonObject.serializer(), body).toRequestBody(f)
        val request = Request.Builder().apply {
            url(a.newBuilder().addPathSegments(endpoint).build())
            post(requestBody)
            header("X-Pickle-Sign-In-Flow", "2")
            header("X-Client-Timezone", TimeZone.getDefault().id)
            header("X-Pickle-Onboarding-Flow", "4")
            for ((key, value) in headers) header(key, value)
            // These functions supply original version, language, storefront headers.
            qq2.a(this)
            x10.c(this, null)
            fb7.c(this)
        }.build()

        val response = withContext(Dispatchers.IO) {
            client.newCall(request).execute().use { response ->
                val status = response.code
                val bytes = response.body!!.bytes()
                Pair(status, bytes)
            }
        }
        val status = response.first
        val data = response.second
        @Suppress("UNCHECKED_CAST")
        val parsed: Map<String, v96> = q96.c(data)?.d() as Map<String, v96>?
            ?: emptyMap()
        if (status in 200..299) return parsed

        val detail = parsed["detail"]?.e() ?: "http_" + status
        val method = parsed["method"]?.e() ?: ""
        val reason = parsed["reason"]?.e() ?: ""
        val counterFloor = parsed["counter_floor"]?.c()?.toLong()
        throw LoginSessionRequestError(
            detail, status, method, reason, counterFloor, 96
        )
    }

    /** Original a: the four string arguments are unused by this APK code path. */
    @Suppress("UNUSED_PARAMETER")
    suspend fun a(
        first: String, second: String, third: String, fourth: String
    ): w10 {
        val parsed = j("api/app-attestation/keys", JsonObject(emptyMap()), emptyMap(), d)
        val key = parsed["key_ticket"]?.e()?.takeIf { it.isNotEmpty() } ?: throw b()
        val expires = parsed["expires_in"]?.c() ?: throw b()
        return w10(key, expires.toInt())
    }

    /** Original f: POST 'not received', no body, no custom headers. */
    @Suppress("UNUSED_PARAMETER")
    suspend fun f(phone: String) {
        j("api/login-sessions/phone-code/not-received", null, emptyMap(), b)
    }

    /** Original g: app proof challenge request and response contract. */
    suspend fun g(): h20 {
        val parsed = j("api/app-attestation/challenges", null, emptyMap(), b)
        val challenge = parsed["challenge"]?.e()?.takeIf { it.isNotEmpty() }
            ?: throw b()
        val expires = parsed["expires_in"]?.c() ?: throw b()
        return h20(challenge, expires.toInt())
    }
}
