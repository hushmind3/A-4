package com.dominion.mobile.platform

import android.app.Activity
import android.app.PendingIntent
import android.content.Intent
import com.dominion.mobile.data.remote.ServiceAuthorizationRequest
import com.google.android.gms.auth.api.identity.AuthorizationRequest
import com.google.android.gms.auth.api.identity.Identity
import com.google.android.gms.common.api.Scope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

sealed interface ServiceAuthorizationStep {
    class Authorized(val code:String):ServiceAuthorizationStep{override fun toString()="Authorized(redacted)"}
    class Resolution(val intent:PendingIntent):ServiceAuthorizationStep
}
interface ServiceAccountAuthorization {
    val version:String
    suspend fun begin(activity:Activity,request:ServiceAuthorizationRequest):ServiceAuthorizationStep
    fun result(activity:Activity,data:Intent?):ServiceAuthorizationStep.Authorized
}

/** SDK adapter only; account ownership, credential persistence and grants stay
 * with the server and native screen host. No token enters an LLM message. */
object GoogleServiceAccountAuthorization:ServiceAccountAuthorization{
    override val version="google-authorization/22.0.0"
    override suspend fun begin(activity:Activity,request:ServiceAuthorizationRequest):ServiceAuthorizationStep =
        withContext(Dispatchers.Main.immediate){
            request.checked();require(request.status=="pending")
            val options=AuthorizationRequest.builder().requestOfflineAccess(requireNotNull(request.client_id))
                .setRequestedScopes(request.scopes.orEmpty().map{Scope(it)}).setOptOutIncludingGrantedScopes(true)
            if(request.force_consent)options.setPrompt(AuthorizationRequest.Prompt.CONSENT)
            suspendCancellableCoroutine{continuation->
                Identity.getAuthorizationClient(activity).authorize(options.build()).addOnSuccessListener{value->
                    if(continuation.isActive)try{
                        continuation.resume(if(value.hasResolution())ServiceAuthorizationStep.Resolution(requireNotNull(value.pendingIntent))
                            else ServiceAuthorizationStep.Authorized(requireNotNull(value.serverAuthCode)))
                    }catch(error:Exception){continuation.resumeWithException(error)}
                }.addOnFailureListener{if(continuation.isActive)continuation.resumeWithException(it)}
            }
        }
    override fun result(activity:Activity,data:Intent?)=ServiceAuthorizationStep.Authorized(requireNotNull(
        Identity.getAuthorizationClient(activity).getAuthorizationResultFromIntent(data).serverAuthCode))
}
