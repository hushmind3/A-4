package com.pickle.client.platform.push

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.pickle.client.app.PickleApplication
import defpackage.ak8
import defpackage.ck8
import defpackage.cv5
import defpackage.em6
import defpackage.qce
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn
import java.util.HashMap

/**
 * Firebase push ingress, filtered payload dispatch and token/deletion resync.
 * Callback names use official Firebase API rather than obfuscated c/d/e.
 */
class PickleMessagingService : FirebaseMessagingService() {
    override fun onDeletedMessages() {
        val owner = f() ?: return
        val application = owner.b as PickleApplication
        qce.f(application.a, null, null, ak8(application, null, 1), 3)
    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        val owner = f() ?: return
        // SDK's RemoteMessage.data already filters transport headers.
        // Keep the source's explicit exclusion as a contract.
        val payload = HashMap<String, String>()
        for ((key, value) in remoteMessage.data) {
            if (!key.startsWith("google.") && !key.startsWith("gcm.") &&
                key != "from" && key != "message_type" && key != "collapse_key") {
                payload[key] = value
            }
        }
        if (payload.isEmpty()) return
        val result = runBlocking<Any?> {
            suspendCoroutineUninterceptedOrReturn { continuation ->
                ck8(owner, payload, null, 1).invoke(this, continuation)
            }
        }
        if (result == null) {
            Log.w(
                "PickleMessagingService",
                "push message handling exceeded 18000ms: catch-up cancelled, message dropped"
            )
        }
    }

    override fun onNewToken(token: String) {
        val owner = f() ?: return
        val application = owner.b as PickleApplication
        qce.f(application.a, null, null, em6(application, token, null, 18), 3)
    }

    fun f(): cv5? = (application as? PickleApplication)?.f
}
