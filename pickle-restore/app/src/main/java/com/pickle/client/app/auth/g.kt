package com.pickle.client.app.auth

import com.kakao.sdk.auth.model.OAuthToken
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.Function2
import kotlinx.coroutines.CancellableContinuation

/** One-shot Kakao OAuth callback; preserves the original continuation state guard. */
class g(@JvmField val a: CancellableContinuation<String>) : Function2<OAuthToken?, Throwable?, Unit> {
    override fun invoke(token: OAuthToken?, throwable: Throwable?): Unit {
        if (a.isActive) {
            val auth = token as? OAuthToken
            if (auth != null) {
                a.resume(auth.accessToken)
            } else {
                a.resumeWithException(throwable ?: IdentitySignInFailure.Failed.b)
            }
        }
        return Unit
    }
}
