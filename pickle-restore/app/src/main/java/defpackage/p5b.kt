package defpackage

import com.stytch.sdk.consumer.StytchClient
import com.stytch.sdk.consumer.sessions.Sessions
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext

/**
 * Original: src/sources/defpackage/p5b.java.
 * Restored from apktool/smali_classes2/p5b.smali and l10 case 4.
 *
 * The original n5b/o5b/l10 continuation classes are compiler output:
 * Kotlin suspend/try-finally reconstructs their behavior directly.
 */
class p5b {
    companion object {
        @JvmField val a = p5b()
    }

    /** Revokes the temporary Stytch session; the original passes true. */
    suspend fun a() {
        StytchClient.sessions.revoke(Sessions.RevokeParams(true))
    }

    /**
     * Exchanges a Stytch JWT for a Pickle login session.
     * Every return and exception must first revoke the temporary session
     * in a NonCancellable context, matching the original finally branch.
     */
    suspend fun b(jwt: String, requests: a47, sessions: u47): un5 {
        try {
            return when (val result: x47 = requests.c(j37(jwt))) {
                is v47 -> {
                    sessions.a(result.a, result.b, result.c)
                    tn5.a
                }
                is w47 -> sn5(result.a)
                else -> throw NoWhenBranchMatchedException()
            }
        } finally {
            withContext(NonCancellable) {
                a()
            }
        }
    }
}
