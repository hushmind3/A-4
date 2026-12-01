package com.dominion.mobile.data.remote

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential

/** Native Google consent; only the signed ID token is sent to our Worker. */
internal object MobileGoogleSignIn {
    suspend fun login(context:Context,repo:CloudAccountRepository):CloudAccountSnapshot {
        val clientId=kotlinx.coroutines.withTimeoutOrNull(12_000L){repo.nativeGoogleConfig()}
            ?:throw java.io.IOException("Sign-in configuration timed out")
        val pending=kotlinx.coroutines.withTimeoutOrNull(20_000L){repo.beginLogin()}
            ?:throw java.io.IOException("Sign-in connection timed out")
        if(pending.status=="approved")return pending
        val nonce=requireNotNull(pending.sessionId)
        val option=GetSignInWithGoogleOption.Builder(clientId).setNonce(nonce).build()
        val request=GetCredentialRequest.Builder().addCredentialOption(option).build()
        // Credential UI must receive an Activity, not an application context.
        var activityContext=context
        while(activityContext is android.content.ContextWrapper && activityContext !is android.app.Activity){
            activityContext=activityContext.baseContext
        }
        require(activityContext is android.app.Activity){"Google login requires an active screen"}
        val credential=CredentialManager.create(activityContext).getCredential(activityContext,request).credential
        check(credential is CustomCredential &&
            credential.type==GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL){"Unexpected Google credential"}
        val google=GoogleIdTokenCredential.createFrom(credential.data)
        return kotlinx.coroutines.withTimeoutOrNull(20_000L){repo.finishGoogle(nonce,google.idToken)}
            ?:throw java.io.IOException("Sign-in verification timed out")
    }
}
