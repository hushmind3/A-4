package com.pickle.client.app.auth

import android.app.Activity
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import defpackage.a47
import defpackage.p5b
import defpackage.u47
import defpackage.un5
import defpackage.wz2
import java.util.UUID
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext

/**
 * Source: src/sources/com/pickle/client/app/auth/e.java.
 * Flow recovered against apktool/smali_classes2/com/pickle/client/app/auth/e.smali,
 * e63.smali (case 25), d.java and xd5.java.
 *
 * The generated yd5/e63/oh1 coroutine machinery is expressed using Kotlin suspend,
 * rather than importing decompiled coroutine runtime implementations.
 */
class e(@JvmField val a: u47, @JvmField val b: a47) {
    companion object {
        // Retain the original synthetic class-init linkage and zero constant.
        @JvmField val c: Int = 0

        init {
            a47.f
        }
    }

    suspend fun a(activity: wz2): un5 {
        // Original z77.a.f is Dispatchers.Main.immediate, not an IO dispatcher.
        val jwt = withContext(Dispatchers.Main.immediate) {
            suspendCancellableCoroutine<String> { continuation ->
                lateinit var launcher: ActivityResultLauncher<Intent>
                launcher = activity.activityResultRegistry.register(
                    "GoogleSignIn:" + UUID.randomUUID(),
                    ActivityResultContracts.StartActivityForResult()
                ) { result ->
                    // d.java always unregisters the one-shot launcher first.
                    launcher.unregister()
                    if (continuation.isActive) {
                        val value = result.data?.getStringExtra(
                            "session_jwt"
                        )
                        if (result.resultCode == Activity.RESULT_OK && !value.isNullOrEmpty()) {
                            continuation.resume(value)
                        } else {
                            val failure = if (result.resultCode == Activity.RESULT_OK) {
                                GoogleSignInFailure.Failed.b
                            } else {
                                when (result.data?.getStringExtra("error")) {
                                    "failed" -> GoogleSignInFailure.Failed.b
                                    "unavailable" -> GoogleSignInFailure.Unavailable.b
                                    else -> GoogleSignInFailure.Cancelled.b
                                }
                            }
                            continuation.resumeWithException(failure)
                        }
                    }
                }

                // xd5(case 0): unregister on cancellation, including no-result exits.
                continuation.invokeOnCancellation { launcher.unregister() }
                launcher.launch(Intent(activity, GoogleOAuthActivity::class.java))
            }
        }

        // e.smali catches this error only around the Stytch→Pickle exchange.
        return try {
            p5b.a.b(jwt, b, a)
        } catch (_: LoginSessionRequestError) {
            throw GoogleSignInFailure.Failed.b
        }
    }
}
