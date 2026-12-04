package defpackage

import com.pickle.client.protocol.account.AccountApiRequestError
import java.util.Locale
import java.util.UUID
import java.util.TimeZone
import java.util.concurrent.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import kotlin.random.Random

/** Original na.java: marker for the account action API. */
interface na

class w6(@JvmField val a: String, @JvmField val b: Boolean) {
    override fun equals(other: Any?) = this === other || (other is w6 && a == other.a && b == other.b)
    override fun hashCode() = a.hashCode() * 31 + java.lang.Boolean.hashCode(b)
    override fun toString() = "OauthAuthorization(url=$a, ephemeralSession=$b)"
}
class v12(@JvmField val a: String, @JvmField val b: String, @JvmField val c: String, @JvmField val d: Boolean) {
    override fun equals(other: Any?) = this === other || (other is v12 && a == other.a && b == other.b && c == other.c && d == other.d)
    override fun hashCode() = ((a.hashCode() * 31 + b.hashCode()) * 31 + c.hashCode()) * 31 + java.lang.Boolean.hashCode(d)
    override fun toString() = "ChatLinkPreview(url=$a, title=$b, host=$c, hasImage=$d)"
}
interface n6b
class k6b(@JvmField val a: k8?) : n6b {
    override fun equals(other: Any?) = this === other || (other is k6b && a == other.a)
    override fun hashCode() = a?.hashCode() ?: 0
    override fun toString() = "Confirmed(snapshot=$a)"
}
class l6b(@JvmField val a: String) : n6b {
    override fun equals(other: Any?) = this === other || (other is l6b && a == other.a)
    override fun hashCode() = a.hashCode()
    override fun toString() = "Rejected(code=$a)"
}
class m6b : n6b {
    companion object { @JvmField val a = m6b() }
    override fun equals(other: Any?) = this === other || other is m6b
    override fun hashCode() = -1161909596
    override fun toString() = "TransportFailure"
}

/**
 * q7.java / q7.smali account client.
 * All 25 original named methods present; integration requires actual account authentication and storefront readiness producer.
 * No authentication fallback: every request uses the supplied e6 account client.
 */
class q7(@JvmField val a: e6, @JvmField val b: m80) : na, ActionLedgerTransport {
    companion object {
        @JvmField val d = kcb("ok", null, null, 14)

        @JvmStatic fun d(bytes: ByteArray): kcb {
            val map = q96.c(bytes)?.d() ?: throw AccountApiRequestError("transport", null)
            val status = map["status"]?.e() ?: throw AccountApiRequestError("transport", null)
            return kcb(status, map["error"]?.e(), map["message"]?.e(), map["data"]?.d())
        }
        private fun failure(code: String) = kcb("error", code, null, 12)
        private fun invalid(): Nothing = throw AccountApiRequestError("invalid_response", null)
        private fun encode(fields: Map<*, *>?): ByteArray {
            val values = LinkedHashMap<String, v96>()
            for ((key, value) in fields!!) values[key as String] = value as v96
            return e6.a(values)
        }
        private suspend fun result(block: suspend () -> kcb): kcb = try {
            block()
        } catch (ex: AccountApiRequestError) {
            failure(ex.a)
        } catch (ex: CancellationException) {
            throw ex
        } catch (ex: Exception) {
            failure("transport")
        }
    }
    @JvmField var c: ((k8) -> Unit)? = null

    private val ledger = a.ledgerTransport(b)

    suspend fun a(urls: List<String>): Map<String, v96> {
        val builder = a.g("api/app-references").newBuilder()
        urls.forEach { builder.addQueryParameter("url", it) }
        return q96.c(a.f("GET", builder.build()))?.h("cards")?.d() ?: emptyMap()
    }

    suspend fun b(resource: String, draft: String, revision: Int, action: String,
                  changes: Map<String, v96>, mutationKey: String): v96 {
        val update = action == "update"
        val path = "api/$resource/drafts/$draft" + if (update) "" else "/$action"
        val body = e6.a(linkedMapOf("mutation_key" to u96(mutationKey),
            "expected_revision" to s96(revision.toDouble()), "changes" to t96(changes)))
        return q96.c(a.d(if (update) "PATCH" else "POST", a.g(path), body)) ?: invalid()
    }

    suspend fun c(method: String, path: String, fields: Map<*, *>): kcb = result {
        i(a.d(method, a.g(path), encode(fields)))
        d
    }

    suspend fun e(key: String) {
        a.d("POST", a.g("api/character/avatar/delete"), e6.a(mapOf("key" to u96(key))))
    }
    suspend fun f(id: String): kcb = result {
        a.d("DELETE", a.g("api/extra-conversations/$id"))
        d
    }
    fun g(kind: String, name: String): HttpUrl =
        a.g("api/vault/$kind").newBuilder().addPathSegment(name).build()

    /** Exact non-ledger route table recovered from q7.h Smali. */
    suspend fun h(action: jcb): kcb {
        when (action.c()) {
            dbb.a -> {
                val (method, url, hasBody) = when (action) {
                    is fcb -> Triple("POST", a.g("api/vault/login"), true)
                    is ecb -> Triple("POST", a.g("api/vault/address"), true)
                    is hcb -> Triple("POST", a.g("api/vault/phone"), true)
                    is gcb -> Triple("POST", a.g("api/vault/payment_card"), true)
                    is bcb -> Triple("DELETE", g("login", action.a), false)
                    is acb -> Triple("DELETE", g("address", action.a), false)
                    is dcb -> Triple("DELETE", g("phone", action.a), false)
                    is ccb -> Triple("DELETE", g("payment_card", action.a), false)
                    else -> throw IllegalArgumentException("vault 라우트가 아닌 action: " + action.a())
                }
                val bytes = a.d(method, url, if (hasBody) encode(action.b()) else null)
                return kcb("ok", null, q96.c(bytes)?.d()?.takeIf { it.isNotEmpty() }, 6)
            }
            dbb.b -> {
                val (method, url, body) = when (action) {
                    is bbb -> Triple("PUT", a.g("api/bubbles/" + action.a!!),
                        e6.a(linkedMapOf("title" to u96(action.b!!), "content" to u96(action.c!!))))
                    is zab -> Triple("DELETE", a.g("api/bubbles/" + action.a!!), null)
                    else -> throw IllegalArgumentException("bubbles 라우트가 아닌 action: " + action.a())
                }
                return d(a.f(method, url, body))
            }
            dbb.c -> {
                val (method, path, hasBody) = when (action) {
                    is tbb -> Triple("POST", "api/profile", true)
                    is obb -> Triple("PUT", "api/profile/links/" + action.a, true)
                    is qbb -> Triple("POST", "api/profile/phone/request", true)
                    is rbb -> Triple("POST", "api/profile/phone/verify", true)
                    is pbb -> Triple("POST", "api/profile/phone/not-received", false)
                    is mbb -> Triple("POST", "api/onboarding/consents", true)
                    is sbb -> Triple("DELETE", "api/profile/avatar", false)
                    is nbb -> Triple("POST", "api/onboarding/region", true)
                    is vbb -> Triple("POST", "api/onboarding/region-waitlist", true)
                    is gbb -> Triple("POST", "api/onboarding/invite-waitlist", false)
                    is ebb -> Triple("POST", "api/onboarding/invite-code", true)
                    is fbb -> Triple("POST", "api/invite/code", true)
                    is lbb -> Triple("POST", "api/onboarding/complete", false)
                    is mab -> Triple("PUT", "api/account/market", true)
                    is lab -> Triple("POST", "api/account/consents", true)
                    else -> throw IllegalArgumentException("profile 라우트가 아닌 action: " + action.a())
                }
                val bytes = a.d(method, a.g(path), if (hasBody) encode(action.b()) else null)
                i(bytes)
                return kcb("ok", null, q96.c(bytes)?.d()?.takeIf { it.isNotEmpty() }, 6)
            }
            dbb.d -> throw IllegalArgumentException("코어 액션은 ActionClient를 지난다: " + action.a())
            else -> throw NoWhenBranchMatchedException()
        }
    }

    fun i(bytes: ByteArray) {
        val callback = c ?: return
        val snapshot = AccountStateSnapshotDecoder.decode(q96.c(bytes)) ?: return
        callback(snapshot)
    }

    suspend fun j(url: String): v12 {
        val value = q96.c(a.d("GET", k("api/link-previews", url))) ?: invalid()
        val target = value.h("url")?.e() ?: invalid()
        val title = value.h("title")?.e()?.takeIf { it.isNotEmpty() } ?: invalid()
        return v12(target, title, value.h("host")?.e() ?: target.toHttpUrlOrNull()?.host.orEmpty(),
            value.h("image")?.f() ?: false)
    }
    fun k(path: String, url: String): HttpUrl {
        val encoded = buildString {
            for (raw in url.encodeToByteArray()) {
                val value = raw.toInt() and 255
                val ch = value.toChar()
                if (ch in 'A'..'Z' || ch in 'a'..'z' || ch in '0'..'9' || ch in "-._~") append(ch)
                else { append('%'); append(value.toString(16).uppercase(Locale.ROOT).padStart(2, '0')) }
            }
        }
        return a.g(path).newBuilder().encodedQuery("url=$encoded").build()
    }
    override suspend fun l(id: UUID): ByteArray = ledger.l(id)

    suspend fun m(provider: String, loginHint: String, requestId: String?,
                  rewardNotice: Boolean, newAccount: Boolean): w6 {
        val query = linkedMapOf<String, String>()
        if (loginHint.isNotEmpty()) query["login_hint"] = loginHint
        if (requestId != null) query["request_id"] = requestId
        if (!rewardNotice) query["reward_notice"] = "false"
        if (newAccount) query["new_account"] = "true"
        val fields = q96.c(a.d("GET", a.g("api/integrations/$provider/oauth/url", query)))?.d() ?: invalid()
        return w6(fields["url"]?.e()?.takeIf { it.isNotEmpty() } ?: invalid(),
            fields["ephemeral_session"]?.f() ?: false)
    }

    suspend fun n(submission: a9): n6b = try {
        val bytes = a.d("POST", a.g(submission.a.c), e6.a(mapOf(submission.a.b to u96(submission.b))))
        k6b(AccountStateSnapshotDecoder.decode(q96.c(bytes)))
    } catch (ex: AccountApiRequestError) {
        if (ex.a()) l6b(ex.a) else m6b.a
    }

    override suspend fun o(id: UUID, kind: String, payload: Map<*, *>?): ByteArray = ledger.o(id, kind, payload)

    suspend fun p(rewardId: String, url: String, ack: Boolean): kcb = result {
        val data = q96.c(a.d("POST", a.g("api/review-submissions"), e6.a(linkedMapOf(
            "reward_id" to u96(rewardId), "url" to u96(url), "ack" to p96(ack)))))?.d() ?: invalid()
        if (data["submission_id"]?.e().isNullOrEmpty()) invalid()
        kcb("ok", null, data, 6)
    }
    suspend fun q(person: String?, text: String): kcb = result {
        val path = if (person != null) "api/clone-briefs/people/$person" else "api/clone-briefs/exclusions"
        val response = d(a.f("PUT", a.g(path), e6.a(mapOf("text" to u96(text)))))
        if (response.a()) d else failure(response.b ?: "")
    }
    suspend fun r(action: jcb): String {
        val kind = when (action) {
            is fcb -> "login"
            is ecb -> "address"
            is hcb -> "phone"
            is gcb -> "payment_card"
            else -> throw AccountApiRequestError("transport", null)
        }
        return q96.c(a.d("POST", a.g("api/vault/$kind"), encode(action.b())))?.h("name")?.e()
            ?.takeIf { it.isNotEmpty() } ?: throw AccountApiRequestError("transport", null)
    }

    suspend fun s(language: y10?, source: z10): k8? = try {
        fb7.d.await()
        val headers = linkedMapOf(
            "X-Client-Timezone" to TimeZone.getDefault().id,
            "X-Pickle-Onboarding-Flow" to "4",
            "X-Pickle-Language-Source" to source.a
        )
        language?.let { headers["X-Pickle-Reported-Language"] = it.a }
        AccountStateSnapshotDecoder.decode(q96.c(a.d("POST", a.g("api/account/register"), null, headers)))
    } catch (ex: AccountApiRequestError) {
        null
    }

    suspend fun t(path: String, query: Map<String, String?>): v96 =
        y(path, null, query).first ?: invalid()

    suspend fun u(key: String): String =
        avatarResult(a.d("POST", a.g("api/character/avatar/select"), e6.a(mapOf("key" to u96(key)))))

    suspend fun v(text: String, label: String, origin: String, itemId: String?) {
        val fields = hashMapOf<String, v96>("text" to u96(text), "label" to u96(label),
            "origin" to u96(origin), "client_msg_id" to u96(UUID.randomUUID().toString().lowercase(Locale.ROOT)),
            "in_call" to p96(b.a.get()))
        itemId?.let { fields["item_id"] = u96(it) }
        a.f("POST", a.g("api/tap-prompts"), e6.a(fields))
    }
    suspend fun w(bytes: ByteArray, glyph: String, material: String, color: String, version: Int): String =
        avatarResult(a.d("POST", a.g("api/character/jaum-portrait", linkedMapOf(
            "glyph" to glyph, "material" to material, "color" to color, "version" to version.toString())),
            bytes, mapOf("Content-Type" to "image/png")))

    suspend fun x(bytes: ByteArray): String =
        avatarResult(a.d("POST", a.g("api/profile/avatar"), bytes, mapOf("Content-Type" to "image/jpeg")))

    private fun avatarResult(bytes: ByteArray): String {
        i(bytes)
        return q96.c(bytes)?.h("avatar_url")?.e()?.takeIf { it.isNotEmpty() } ?: invalid()
    }

    suspend fun y(path: String, etag: String?, query: Map<String, String?>): Pair<v96?, String?> {
        val url = a.g(path, query)
        var index = 0
        while (true) {
            currentCoroutineContext().ensureActive()
            val response = a.b("GET", url, null,
                if (etag != null) mapOf("If-None-Match" to etag) else emptyMap())
            currentCoroutineContext().ensureActive()
            if (response.a == 304 && etag != null) return null to etag
            if (response.a in 200..299) return q96.c(response.c) to response.b["ETag"]
            val failure = e6.responseError(response.c, response.a)
            if (failure.a != "core_starting" || index >= e6.e.size) throw failure
            a.c(e6.e[index] * (0.8 + Random.nextDouble() * 0.4))
            index++
        }
    }
}
