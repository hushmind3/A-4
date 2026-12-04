package com.pickle.client.app.auth

import defpackage.a47
import defpackage.g37
import defpackage.h37
import defpackage.sn5
import defpackage.tn5
import defpackage.u47
import defpackage.un5
import defpackage.v47
import defpackage.w47
import defpackage.x47

/**
 * Original: src/sources/com/pickle/client/app/auth/f.java.
 * Behavior recovered from apktool/smali_classes2/com/pickle/client/app/auth/f.smali.
 *
 * The original continuation (rn5) is compiler-generated. A Kotlin suspend
 * function expresses its two suspension points without copying the generated
 * state machine. This class does not substitute for the missing a47/u47
 * implementations, which must be restored separately.
 */
class f {
    companion object {
        @JvmField val a = f()
    }

    suspend fun a(
        provider: g37,
        idToken: String,
        requests: a47,
        sessions: u47
    ): un5 {
        // Original try/catch covers the login-session request, not the
        // subsequent persisted-session update.
        val issued: x47 = try {
            requests.c(h37(provider, idToken))
        } catch (error: LoginSessionRequestError) {
            throw when {
                error.a == "identity_conflict" ->
                    IdentitySignInFailure.IdentityConflict.b
                error.b == 503 ->
                    IdentitySignInFailure.Unavailable.b
                else ->
                    IdentitySignInFailure.Failed.b
            }
        }

        return when (issued) {
            is v47 -> {
                sessions.a(issued.a, issued.b, issued.c)
                tn5.a
            }
            is w47 -> sn5(issued.a)
            else -> throw NoWhenBranchMatchedException()
        }
    }
}
