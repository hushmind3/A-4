package defpackage

import java.util.Collections
import kotlin.Function3
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
/**
 * Direct Kotlin transcription of src/sources/defpackage/lz9.java.
 * Every branch body was checked against apktool/smali_classes2/lz9.smali.
 * JADX placed the shared success label of branches 7-9 behind a `return nz9.b`;
 * the smali resumes into the same nz9.d(...) conversion, restored here.
 */
class lz9(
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
        val child = lz9(3, continuation, if (branch in 0..14) branch else 15)
        child.c = state
        child.d = values
        return child.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        return when (a) {
            0 -> {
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
                val paused = nz9.e("paused", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, zbb(name, paused), null, this)
                return if (response === suspended) suspended else response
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
                var path = nz9.k("path", values)
                if (path != null) {
                    if (path.length <= 0) path = null
                    if (path != null) {
                        c = null
                        d = null
                        b = 1
                        val response = yxe.m(state.d, path, this)
                        return if (response === suspended) suspended else response
                    }
                }
                return nz9.b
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
                var path = nz9.k("path", values)
                if (path != null) {
                    if (path.length <= 0) path = null
                    if (path != null) {
                        c = null
                        d = null
                        b = 1
                        val response = yxe.r(state.d, path, this)
                        return if (response === suspended) suspended else response
                    }
                }
                return nz9.b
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
                var path = nz9.k("path", values)
                if (path != null) {
                    if (path.length <= 0) path = null
                    if (path != null) {
                        c = null
                        d = null
                        b = 1
                        val response = yxe.q(state.d, path, this)
                        return if (response === suspended) suspended else response
                    }
                }
                return nz9.b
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
                var path = nz9.k("path", values)
                if (path != null) {
                    if (path.length <= 0) path = null
                    if (path != null) {
                        c = null
                        d = null
                        b = 1
                        val response = yxe.d(state.d, path, this)
                        return if (response === suspended) suspended else response
                    }
                }
                return nz9.b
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
                var market = nz9.k("market", values)
                if (market != null) {
                    if (!fb7.a.contains(market)) market = null
                    if (market != null) {
                        val consents = nz9.e("consents", values) ?: false
                        val marketing = nz9.e("marketing", values) ?: false
                        c = null
                        d = null
                        b = 1
                        val response = k83.r(state.d, mab(market, consents, marketing), null, this)
                        return if (response === suspended) suspended else response
                    }
                }
                return nz9.b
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
                val locationTerms = nz9.e("location_terms", values)
                val legalUpdates = nz9.e("legal_updates", values) ?: false
                var reconsentKind = nz9.k("reconsent_kind", values)
                if (reconsentKind != null && reconsentKind.length <= 0) reconsentKind = null
                val modelTraining = nz9.e("model_training", values)
                if (locationTerms == null && !legalUpdates && reconsentKind == null && modelTraining == null) {
                    return nz9.b
                }
                var source = nz9.k("source", values)
                if (source != null) {
                    val sourceValue = if (source.length > 0) source else null
                    if (sourceValue != null) {
                        c = null
                        d = null
                        b = 1
                        val request = lab(locationTerms, legalUpdates, sourceValue, reconsentKind, modelTraining)
                        val response = k83.r(state.d, request, null, this)
                        return if (response === suspended) suspended else response
                    }
                }
                return nz9.b
            }
            7 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.d(result as kcb)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var id = nz9.k("id", values)
                if (id != null) {
                    if (id.length <= 0) id = null
                    if (id != null) {
                        var title = nz9.k("title", values)
                        if (title != null) {
                            if (title.length <= 0) title = null
                            if (title != null) {
                                val fields: Map<String, v96> =
                                    Collections.singletonMap<String, v96>("title", u96(title))
                                c = null
                                d = null
                                b = 1
                                val request: suspend (String, String, Map<*, *>) -> kcb = state.a.N::c
                                @Suppress("UNCHECKED_CAST")
                                val response = (request as Function4<String, String, Map<*, *>, lc3<kcb>, Any?>)
                                    .invoke("PUT", "api/extra-conversations/$id", fields, this)
                                if (response === suspended) return suspended
                                return nz9.d(response as kcb)
                            }
                        }
                        return nz9.b
                    }
                }
                return nz9.b
            }
            8 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.d(result as kcb)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var id = nz9.k("id", values)
                if (id != null) {
                    if (id.length <= 0) id = null
                    if (id != null) {
                        val stored = nz9.e("stored", values) ?: return nz9.b
                        val fields: Map<String, v96> =
                            Collections.singletonMap<String, v96>("stored", p96(stored))
                        c = null
                        d = null
                        b = 1
                        val request: suspend (String, String, Map<*, *>) -> kcb = state.a.N::c
                        @Suppress("UNCHECKED_CAST")
                        val response = (request as Function4<String, String, Map<*, *>, lc3<kcb>, Any?>)
                            .invoke("PUT", "api/extra-conversations/$id", fields, this)
                        if (response === suspended) return suspended
                        return nz9.d(response as kcb)
                    }
                }
                return nz9.b
            }
            9 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.d(result as kcb)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var id = nz9.k("id", values)
                if (id != null) {
                    if (id.length <= 0) id = null
                    if (id != null) {
                        c = null
                        d = null
                        b = 1
                        val response = (state.a.N::f).startCoroutineUninterceptedOrReturn(id, this)
                        if (response === suspended) return suspended
                        return nz9.d(response as kcb)
                    }
                }
                return nz9.b
            }
            10 -> {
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
                val response = state.a.B0.y(userId, "outgoing_request", sua(userId, 4, null), this)
                if (response === suspended) return suspended
                return nz9.i(response as String?)
            }
            11 -> {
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
                val response = state.a.B0.y(userId, "friend", sua(userId, 0, null), this)
                if (response === suspended) return suspended
                return nz9.i(response as String?)
            }
            12 -> {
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
                val response = state.a.B0.y(userId, "none", sua(userId, 2, null), this)
                if (response === suspended) return suspended
                return nz9.i(response as String?)
            }
            13 -> {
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
                val response = state.a.B0.y(userId, "none", sua(userId, 3, null), this)
                if (response === suspended) return suspended
                return nz9.i(response as String?)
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
                c = null
                d = null
                b = 1
                val response = state.a.B0.y(userId, "none", sua(userId, 5, null), this)
                if (response === suspended) return suspended
                return nz9.i(response as String?)
            }
            else -> {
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
                val command = nz9.k("command", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, pab(command), null, this)
                return if (response === suspended) suspended else response
            }
        }
    }
}
