package com.pickle.client.app.auth

import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import defpackage.z79
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlinx.coroutines.CancellableContinuation

/** OAuth launcher result: JWT success, explicit failure, unavailable or cancelled. */
class d(
    @JvmField val a: z79,
    @JvmField val b: CancellableContinuation<String>
) : ActivityResultCallback<ActivityResult> {
    override fun onActivityResult(result: ActivityResult) {
        val launcher = a.a as? ActivityResultLauncher<*>
            ?: throw UninitializedPropertyAccessException(
                "lateinit property launcher has not been initialized"
            )
        launcher.unregister()
        if (!b.isActive) return
        val intent = result.data
        val jwt = intent?.getStringExtra("session_jwt")
        if (result.resultCode == -1 && !jwt.isNullOrEmpty()) {
            b.resume(jwt)
            return
        }
        val failure = if (result.resultCode == -1) {
            GoogleSignInFailure.Failed.b
        } else when (intent?.getStringExtra("error")) {
            "failed" -> GoogleSignInFailure.Failed.b
            "unavailable" -> GoogleSignInFailure.Unavailable.b
            else -> GoogleSignInFailure.Cancelled.b
        }
        b.resumeWithException(failure)
    }
}
