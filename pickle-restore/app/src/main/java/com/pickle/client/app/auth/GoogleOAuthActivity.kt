package com.pickle.client.app.auth

import android.os.Bundle
import androidx.lifecycle.lifecycleScope
import com.stytch.sdk.consumer.StytchClient
import defpackage.wz2
import kotlinx.coroutines.launch

/**
 * Source: src/sources/com/pickle/client/app/auth/GoogleOAuthActivity.java
 * Bytecode: apktool/smali_classes2/com/pickle/client/app/auth/GoogleOAuthActivity.smali
 *
 * Uses the original lifecycle coroutine rather than a CompletableFuture
 * callback chain. Its body is recovered in c.kt from c.smali.
 */
class GoogleOAuthActivity : wz2() {
    companion object {
        const val b: Int = 0
    }

    @JvmField var a: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState != null) {
            finish()
            return
        }
        StytchClient.oauth.setOAuthReceiverActivity(this)
        a = true
        lifecycleScope.launch {
            c(this@GoogleOAuthActivity).invoke()
        }
    }

    override fun onDestroy() {
        if (a) {
            StytchClient.oauth.setOAuthReceiverActivity(null)
        }
        super.onDestroy()
    }
}
