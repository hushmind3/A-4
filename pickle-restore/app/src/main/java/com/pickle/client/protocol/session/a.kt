package com.pickle.client.protocol.session

import defpackage.*
import java.time.Duration
import okhttp3.HttpUrl
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response

// Source: src/sources/com/pickle/client/protocol/session/a.java
// PARTIAL: authorizeRoom a and reconnect d are transcribed; b/c remain in original Smali.
class a(
    @JvmField val a: HttpUrl,
    @JvmField val b: v6,
    @JvmField val c: Long
) {
    companion object {
        @JvmField val h: MediaType = "application/json".toMediaType()
        @JvmField val i: Duration = Duration.ofSeconds(10L)
    }

    @JvmField var d: pha? = null
    @JvmField var e: String? = null
    @JvmField var g: uy? = null

    /** Original a / sda: authorize the participant with the captured request deadline. */
    fun a(sessionId: String?, participantSid: String?, nonce: String?, deadline: Long,
          continuation: lc3<*>): Any? {
        val state = if (continuation is sda && (continuation.d and Int.MIN_VALUE) != 0) {
            continuation.apply { d -= Int.MIN_VALUE }
        } else sda(this, continuation)
        var result = state.b
        when (state.d) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(result)
                val bytes = t96(linkedMapOf(
                    "session_id" to u96(sessionId!!),
                    "participant_sid" to u96(participantSid!!),
                    "nonce" to u96(nonce!!)
                )).a()
                val url = a.newBuilder().addPathSegments("api/session/authorization").build()
                val request = Request.Builder().url(url)
                    .method("POST", bytes.toRequestBody("application/json".toMediaType())).build()
                state.a = deadline
                state.d = 1
                result = s6.e(deadline, b, state, null, request)
                if (result === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) return result
            }
            1 -> CoroutineResultAbi.throwOnFailure(result)
            2 -> {
                CoroutineResultAbi.throwOnFailure(result)
                return Unit
            }
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
        state.d = 2
        // Original l1a discriminator 14, kept at its only active call site.
        val parsed = s6.c(result as Response, { value: Any? ->
            val response = value as Response
            if (response.code != 200) throw SessionBootstrapError.HttpStatus(response.code, 0.0)
            Unit
        }, state)
        return if (parsed === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) parsed else Unit
    }

    fun c(continuation: mc3): Any? = session_a_support.c(this, continuation)

    fun d(continuation: mc3): Any? {
        val state = if (continuation is vda &&
            (continuation.c and Int.MIN_VALUE) != 0) {
            continuation.apply { c -= Int.MIN_VALUE }
        } else {
            vda(this, continuation)
        }
        var result: Any? = state.a
        when (state.c) {
            0 -> {
                defpackage.CoroutineResultAbi.throwOnFailure(result)
                val request = Request.Builder()
                val url = a.newBuilder()
                url.addPathSegments("api/session/reconnect")
                request.url(url.build())
                request.post(byteArrayOf().toRequestBody())
                state.c = 1
                result = s6.e(0L, b, state, null, request.build())
                if (result === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) return result
            }
            1 -> defpackage.CoroutineResultAbi.throwOnFailure(result)
            2 -> {
                defpackage.CoroutineResultAbi.throwOnFailure(result)
                return result
            }
            else -> {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                return null
            }
        }
        val response = result as Response
        state.c = 2
        // Original l1a discriminator 15, including 404 and malformed-body handling.
        return s6.c(response, { value: Any? ->
            val reply = value as Response
            if (reply.code == 404) true else {
                if (reply.code != 200) throw SessionBootstrapError.HttpStatus(reply.code, 0.0)
                q96.c(reply.body.bytes())?.h("superseded")?.f()
                    ?: throw SessionBootstrapError.HttpStatus(502, 0.0)
            }
        }, state)
    }
}
