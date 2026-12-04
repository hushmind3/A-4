package com.pickle.client.app.auth

/** Original login error code -> known phone sign-in failure mapping. */
abstract class l {
    companion object {
        @JvmStatic
        fun a(error: LoginSessionRequestError): PhoneSignInFailure {
            return PhoneSignInFailure.b.firstOrNull { it.a == error.a }
                ?: if (error.b == 503) {
                    PhoneSignInFailure.Unavailable.c
                } else {
                    PhoneSignInFailure.Failed.c
                }
        }
    }
}
