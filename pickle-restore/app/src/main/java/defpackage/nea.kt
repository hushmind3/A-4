package defpackage

import com.pickle.client.protocol.account.AccountApiRequestError
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn

/** Original nea.java: call registration, device reports and Play purchase submission. */
@Suppress("UNCHECKED_CAST")
class nea(@JvmField val a: e6) {
    fun a(callId: String?, completion: lc3<*>): Any? {
        val operation: suspend () -> Any? = {
            val url = a.g("api/call").newBuilder().addPathSegment(callId!!).build()
            a.d("DELETE", url)
            Unit
        }
        return operation.startCoroutineUninterceptedOrReturn(completion as lc3<Any?>)
    }

    fun b(completion: lc3<*>, deviceId: String?, snapshots: List<*>?): Any? {
        val operation: suspend () -> Any? = {
            val device = u96(deviceId!!)
            val rows = snapshots!!.map {
                val entry = it as fea
                t96(mapOf("source" to u96(entry.a!!), "state" to u96(entry.b!!), "reported_at" to u96(entry.c!!)))
            }
            val bytes = e6.a(mapOf("device_id" to device, "snapshots" to o96(rows)))
            a.d("PUT", a.g("api/device/permissions"), bytes)
            Unit
        }
        return operation.startCoroutineUninterceptedOrReturn(completion as lc3<Any?>)
    }

    fun c(proof: gea?, completion: lc3<*>): Any? {
        val operation: suspend () -> Any? = {
            try {
                val fields = hashMapOf<String, v96>("platform" to u96("android"),
                    "purchase_token" to u96(proof!!.a!!), "product_id" to u96(proof.b))
                val response = a.d("POST", a.g("api/store/purchases"), e6.a(fields))
                val result = q96.c(response)?.d()
                if (result?.get("status")?.e() == "ok") o09(result["applied"]?.f() ?: false) else q09.a
            } catch (failure: AccountApiRequestError) {
                if ((failure.b == 400 && failure.a == "invalid_transaction") ||
                    (failure.b == 409 && failure.a == "purchase_already_linked")) p09(failure.a) else q09.a
            }
        }
        return operation.startCoroutineUninterceptedOrReturn(completion as lc3<Any?>)
    }

    fun d(proof: gea?, completion: lc3<*>): Any? {
        val operation: suspend () -> Any? = {
            try {
                val fields = hashMapOf<String, v96>("platform" to u96("android"),
                    "purchase_token" to u96(proof!!.a!!), "product_id" to u96(proof.b))
                val response = a.d("POST", a.g("api/plan"), e6.a(fields))
                val result = q96.c(response)?.d()
                when {
                    result == null -> erb.a
                    result["status"]?.e() != "ok" -> drb(result["error"]?.e() ?: "invalid_response")
                    else -> crb(result["plan"]?.e() ?: "", (result["plan_rank"]?.c()?.toInt() ?: 0).coerceAtLeast(0))
                }
            } catch (failure: AccountApiRequestError) {
                if (failure.a()) drb(failure.a) else erb.a
            }
        }
        return operation.startCoroutineUninterceptedOrReturn(completion as lc3<Any?>)
    }

    fun e(requestId: String?, json: String?, completion: lc3<*>): Any? {
        val operation: suspend () -> Any? = {
            val parsed = q96.b(json!!)?.d() ?: throw AccountApiRequestError("invalid_response", null)
            val fields = LinkedHashMap(parsed)
            fields["request_id"] = u96(requestId!!)
            a.d("POST", a.g("api/device/results"), e6.a(fields))
            Unit
        }
        return operation.startCoroutineUninterceptedOrReturn(completion as lc3<Any?>)
    }

    fun f(callId: String?, kind: String?, context: String?, completion: lc3<*>): Any? {
        val operation: suspend () -> Any? = {
            val fields = hashMapOf<String, v96>("call_id" to u96(callId!!), "kind" to u96(kind!!))
            if (context != null) fields["context_ref"] = u96(context)
            val response = a.d("POST", a.g("api/call"), e6.a(fields))
            val result = q96.c(response)?.d() ?: throw AccountApiRequestError("invalid_response", null)
            if (result["status"]?.e() != "ok") throw AccountApiRequestError(result["error"]?.e() ?: "invalid_response", null)
            Unit
        }
        return operation.startCoroutineUninterceptedOrReturn(completion as lc3<Any?>)
    }
}
