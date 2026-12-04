package com.pickle.client.app.auth

import defpackage.a47
import defpackage.i37
import defpackage.mi8
import defpackage.u47
import defpackage.v47
import defpackage.w47
import defpackage.x47

/**
 * Phone sign-in state controller; Kotlin suspend restores original R8 state-machine order.
 * Original: src/sources/com/pickle/client/app/auth/m.java + app/auth/m.smali.
 */
class m(@JvmField val a: u47, @JvmField val b: a47) {
    @JvmField var c: String? = null
    @JvmField var d: String = ""

    /** Resend the verification code using the previously issued session token. */
    suspend fun a() {
        val session = c ?: throw PhoneSignInFailure.CodeExpired.c
        try {
            b.f(session)
        } catch (error: LoginSessionRequestError) {
            throw l.a(error)
        }
    }

    /** Start/restart phone sign-in; a phone-conflict error retains the server detail. */
    suspend fun b(phone: String, country: String, carrier: String, region: String) {
        d = ""
        try {
            val response = b.h(phone, country, carrier, region)
            c = (response as mi8).a
        } catch (error: LoginSessionRequestError) {
            val failure = l.a(error)
            if (failure == PhoneSignInFailure.PhoneTaken.c) d = error.c
            throw failure
        }
    }

    /**
     * Verify OTP and finish login. The challenge is cleared on success or the
     * two terminal verification failures; other request failures retain it.
     */
    suspend fun c(code: String): Any? {
        val session = c ?: throw PhoneSignInFailure.CodeExpired.c
        val response: x47 = try {
            b.c(i37(session, code))
        } catch (error: LoginSessionRequestError) {
            val failure = l.a(error)
            if (failure == PhoneSignInFailure.CodeExpired.c ||
                failure == PhoneSignInFailure.TooManyAttempts.c) c = null
            throw failure
        }
        c = null
        return when (response) {
            is v47 -> a.a(response.a, response.b, response.c)
            is w47 -> throw PhoneSignInFailure.Failed.c
            else -> throw IllegalStateException("Unexpected phone verification result")
        }
    }
}
