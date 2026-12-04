package defpackage

import java.util.LinkedHashMap
import kotlin.Function3
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlinx.serialization.json.JsonPrimitive

/**
 * Direct Kotlin transcription of src/sources/defpackage/kz9.java.
 * Every branch body was checked against apktool/smali_classes2/kz9.smali.
 * JADX dropped the shared post-processing labels for branches 16-22 and 26-28;
 * the smali shows synchronous and resumed results both run that processing,
 * which is restored here.
 */
class kz9(
    arity: Int,
    completion: lc3<*>?,
    @JvmField val a: Int
) : h9b(arity, completion), Function3<Any?, Any?, Any?, Any?> {

    @JvmField var b: Int = 0
    @JvmField var c: aia? = null
    @JvmField var d: Map<*, *>? = null

    override fun invoke(first: Any?, second: Any?, third: Any?): Any? {
        val branch = a
        val state = first as aia
        val values = second as Map<*, *>
        val continuation = third as lc3<*>
        val child = kz9(3, continuation, if (branch in 0..28) branch else 29)
        child.c = state
        child.d = values
        return child.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        return when (a) {
            0 -> {
                if (b != 0) {
                    if (b == 1 || b == 2) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: ""
                val label = nz9.k("label", values) ?: ""
                val cardholder = nz9.k("cardholder", values) ?: ""
                val number = nz9.k("number", values) ?: ""
                val expiry = nz9.k("expiry", values) ?: ""
                val expMonth = nz9.k("exp_month", values) ?: ""
                val expYear = nz9.k("exp_year", values) ?: ""
                val cvc = nz9.k("cvc", values) ?: ""
                val postal = nz9.k("postal", values) ?: ""
                val request = gcb(name, label, cardholder, number, expiry, expMonth, expYear, cvc, postal)
                val requestId = nz9.k("request_id", values)
                if (requestId == null || requestId.length == 0) {
                    c = null
                    d = null
                    b = 2
                    val response = k83.r(state.d, request, null, this)
                    if (response === suspended) return suspended
                    return response
                } else {
                    c = null
                    d = null
                    b = 1
                    val response = c73.A(state.d, request, requestId, this)
                    if (response === suspended) return suspended
                    return response
                }
            }
            1 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, ccb(name), null, this)
                return if (response === suspended) suspended else response
            }
            2 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.A(state.d, name, this)
                return if (response === suspended) suspended else response
            }
            3 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val voice = nz9.k("voice", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.C(state.d, voice, this)
                return if (response === suspended) suspended else response
            }
            4 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, nab(name), null, this)
                return if (response === suspended) suspended else response
            }
            5 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val payload = LinkedHashMap<String, Any?>()
                for (key in nz9.f) {
                    val value = nz9.k(key, values)
                    if (value != null) payload[key] = u96(value)
                }
                val freeOnly = nz9.e("share_plans_free_only", values)
                if (freeOnly != null) payload["share_plans_free_only"] = p96(freeOnly)
                val radius = nz9.h("roam_radius_m", values)
                if (radius != null) payload["roam_radius_m"] = s96(Math.round(radius).toDouble())
                if (payload.isEmpty()) return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.w(state.d, payload, this)
                return if (response === suspended) suspended else response
            }
            6 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val kind = nz9.k("kind", values) ?: return nz9.b
                for (entry in kp1.entries) {
                    if (entry.a == kind) {
                        val glyph = nz9.k("glyph", values)
                        if (kind == "jaum" && (glyph == null || glyph.length == 0)) return nz9.b
                        val solidColor = nz9.k("solid_color", values)
                        if (kind == "solid" && (solidColor == null || solidColor.length == 0)) return nz9.b
                        val material = nz9.k("material", values)
                        val color = nz9.k("color", values)
                        c = null
                        d = null
                        b = 1
                        val response = k83.K(state.d, kind, glyph, material, color, solidColor, this)
                        if (response === suspended) return suspended
                        return response
                    }
                }
                return nz9.b
            }
            7 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val key = nz9.k("key", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.G(state.d, key, this)
                return if (response === suspended) suspended else response
            }
            8 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val key = nz9.k("key", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.g(state.d, key, this)
                return if (response === suspended) suspended else response
            }
            9 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var source = nz9.k("source", values)
                if (source != null) {
                    if (source.length <= 0) source = null
                    if (source != null) {
                        var audience = nz9.k("audience", values)
                        if (audience != null) {
                            if (audience.length <= 0) audience = null
                            if (audience != null) {
                                c = null
                                d = null
                                b = 1
                                val response = k83.z(state.d, source, audience, this)
                                if (response === suspended) return suspended
                                return response
                            }
                        }
                        return nz9.b
                    }
                }
                return nz9.b
            }
            10 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var provider = nz9.k("provider", values)
                if (provider != null) {
                    if (provider.length <= 0) provider = null
                    if (provider != null) {
                        var connectionId = nz9.k("connection_id", values)
                        if (connectionId != null) {
                            if (connectionId.length <= 0) connectionId = null
                            if (connectionId != null) {
                                var kind = nz9.k("kind", values)
                                if (kind != null) {
                                    if (kind.length <= 0) kind = null
                                    if (kind != null) {
                                        var mode = nz9.k("mode", values)
                                        if (mode != null) {
                                            if (mode.length <= 0) mode = null
                                            if (mode != null) {
                                                c = null
                                                d = null
                                                b = 1
                                                val response = k83.y(state.d, provider, connectionId, kind, mode, this)
                                                if (response === suspended) return suspended
                                                return response
                                            }
                                        }
                                        return nz9.b
                                    }
                                }
                                return nz9.b
                            }
                        }
                        return nz9.b
                    }
                }
                return nz9.b
            }
            11 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val text = nz9.k("text", values) ?: return nz9.b
                val userId = nz9.k("user_id", values)?.takeIf { it.isNotEmpty() }
                c = null
                d = null
                b = 1
                val response = k83.x(state.d, userId, text, this)
                return if (response === suspended) suspended else response
            }
            12 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val payload = LinkedHashMap<String, Any?>()
                for (key in listOf("enabled", "friend_request", "request_accepted",
                        "character_pair_chat_started", "system_owned_actions")) {
                    val value = nz9.e(key, values)
                    if (value != null) payload[key] = p96(value)
                }
                if (payload.isEmpty()) return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.B(state.d, payload, this)
                return if (response === suspended) suspended else response
            }
            13 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val rewardId = nz9.k("reward_id", values) ?: return nz9.b
                val url = nz9.k("url", values) ?: return nz9.b
                val ack = nz9.e("ack", values) ?: false
                c = null
                d = null
                b = 1
                val response = k83.P(state.d, rewardId, url, ack, this)
                return if (response === suspended) suspended else response
            }
            14 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val userId = nz9.k("user_id", values) ?: return nz9.b
                val description = nz9.k("description", values) ?: return nz9.b
                val jva = state.a.B0
                c = null
                d = null
                b = 1
                val response = jva.I(userId, description, this)
                if (response === suspended) return suspended
                return nz9.i(response as String?)
            }
            15 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, uab(name), null, this)
                return if (response === suspended) suspended else response
            }
            16 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var offerId = nz9.k("offer_id", values)
                if (offerId != null) {
                    if (offerId.length <= 0) offerId = null
                    if (offerId != null) {
                        val on = nz9.e("on", values) ?: return nz9.b
                        c = null
                        d = null
                        b = 1
                        val response = k83.L(state.d, offerId, on, this)
                        if (response === suspended) return suspended
                        return nz9.i(response as String?)
                    }
                }
                return nz9.b
            }
            17 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var offerId = nz9.k("offer_id", values)
                if (offerId != null) {
                    if (offerId.length <= 0) offerId = null
                    if (offerId != null) {
                        c = null
                        d = null
                        b = 1
                        val response = k83.u(state.d, offerId, this)
                        if (response === suspended) return suspended
                        return nz9.i(response as String?)
                    }
                }
                return nz9.b
            }
            18 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var offerId = nz9.k("offer_id", values)
                if (offerId != null) {
                    if (offerId.length <= 0) offerId = null
                    if (offerId != null) {
                        c = null
                        d = null
                        b = 1
                        val id = offerId
                        val response = k83.N({ inner ->
                            @Suppress("UNCHECKED_CAST")
                            (suspend { state.d.a.S.F(id) })
                                .startCoroutineUninterceptedOrReturn(inner as lc3<Any?>)
                        }, this)
                        if (response === suspended) return suspended
                        return nz9.i(response as String?)
                    }
                }
                return nz9.b
            }
            19 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return if (result as Boolean) zx5.e else e2f.n("not_allowed")
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var roomId = nz9.k("room_id", values)
                if (roomId != null) {
                    if (roomId.length <= 0) roomId = null
                    if (roomId != null) {
                        c = null
                        d = null
                        b = 1
                        val response = c73.r(state.d, roomId, this)
                        if (response === suspended) return suspended
                        return if (response as Boolean) zx5.e else e2f.n("not_allowed")
                    }
                }
                return nz9.b
            }
            20 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var roomId = nz9.k("room_id", values)
                if (roomId != null) {
                    if (roomId.length <= 0) roomId = null
                    if (roomId != null) {
                        val muted = nz9.e("muted", values) ?: return nz9.b
                        c = null
                        d = null
                        b = 1
                        val response = c73.O(state.d, roomId, muted, this)
                        if (response === suspended) return suspended
                        return nz9.i(response as String?)
                    }
                }
                return nz9.b
            }
            21 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var roomId = nz9.k("room_id", values)
                if (roomId != null) {
                    if (roomId.length <= 0) roomId = null
                    if (roomId != null) {
                        val pinned = nz9.e("pinned", values) ?: return nz9.b
                        c = null
                        d = null
                        b = 1
                        val response = c73.P(state.d, roomId, pinned, this)
                        if (response === suspended) return suspended
                        return nz9.i(response as String?)
                    }
                }
                return nz9.b
            }
            22 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var roomId = nz9.k("room_id", values)
                if (roomId != null) {
                    if (roomId.length <= 0) roomId = null
                    if (roomId != null) {
                        c = null
                        d = null
                        b = 1
                        val response = c73.s(state.d, roomId, this)
                        if (response === suspended) return suspended
                        return nz9.i(response as String?)
                    }
                }
                return nz9.b
            }
            23 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, abb(name), null, this)
                return if (response === suspended) suspended else response
            }
            24 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val userId = nz9.k("user_id", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = c73.w(state.d, userId, this)
                if (response === suspended) return suspended
                return nz9.i(response as String?)
            }
            25 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val userId = nz9.k("user_id", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = c73.t(state.d, userId, this)
                if (response === suspended) return suspended
                return nz9.i(response as String?)
            }
            26 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return chatRequestResult(result)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var userId = nz9.k("user_id", values)
                if (userId != null) {
                    if (userId.length <= 0) userId = null
                    if (userId != null) {
                        var message = nz9.k("message", values)
                        if (message != null) {
                            if (message.isBlank()) message = null
                            if (message != null) {
                                c = null
                                d = null
                                b = 1
                                val response = c73.N(state.d, userId, message, this)
                                if (response === suspended) return suspended
                                return chatRequestResult(response)
                            }
                        }
                        return nz9.b
                    }
                }
                return nz9.b
            }
            27 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var requestId = nz9.k("request_id", values)
                if (requestId != null) {
                    if (requestId.length <= 0) requestId = null
                    if (requestId != null) {
                        c = null
                        d = null
                        b = 1
                        val response = c73.c(state.d, requestId, this)
                        if (response === suspended) return suspended
                        return nz9.i(response as String?)
                    }
                }
                return nz9.b
            }
            28 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var requestId = nz9.k("request_id", values)
                if (requestId != null) {
                    if (requestId.length <= 0) requestId = null
                    if (requestId != null) {
                        c = null
                        d = null
                        b = 1
                        val response = c73.l(state.d, requestId, this)
                        if (response === suspended) return suspended
                        return nz9.i(response as String?)
                    }
                }
                return nz9.b
            }
            else -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return sceneResult(result)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val connectedAt = nz9.h("call_connected_at", values) ?: return nz9.b
                val due = nz9.e("due", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = state.a.S0.F(connectedAt.toLong(), due, this)
                if (response === suspended) return suspended
                return sceneResult(response)
            }
        }
    }

    private fun chatRequestResult(response: Any?): zx5 {
        return when (val value = response as b1c) {
            is a1c -> e2f.y(linkedMapOf(
                "room_id" to JsonPrimitive(value.a),
                "requested" to JsonPrimitive(value.b)
            ))
            is z0c -> e2f.n(value.a)
            else -> throw NoWhenBranchMatchedException()
        }
    }

    private fun sceneResult(response: Any?): zx5 {
        return when ((response as e2b).ordinal) {
            0 -> zx5.e
            1 -> e2f.n("no_scene")
            2 -> e2f.n("unavailable")
            else -> throw NoWhenBranchMatchedException()
        }
    }
}
