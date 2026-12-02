package com.dominion.mobile.ui.screens.profile

import android.app.Activity
import android.content.ContextWrapper
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.dominion.mobile.DominionApplication
import com.dominion.mobile.platform.ServiceAuthorizationStep
import com.dominion.mobile.data.NativeUiHost
import com.dominion.mobile.data.UiActionResult
import com.dominion.mobile.data.model.Lang
import com.dominion.mobile.data.remote.ServiceConnectionMetadata
import com.dominion.mobile.ui.AppViewModel
import com.dominion.mobile.ui.LocalLang
import com.dominion.mobile.ui.components.NativeUiRoute
import com.google.gson.JsonObject
import com.google.gson.JsonPrimitive
import kotlinx.coroutines.*

/** Native authorization bridge only. Server/seed presentation and action state
 * use the shared screen compiler/runtime, not a separate account page renderer. */
@Composable
internal fun GoogleServiceConnectionControls(service:String,vm:AppViewModel){
    val context=LocalContext.current
    val lang=LocalLang.current
    val lifecycle=LocalLifecycleOwner.current
    val scope=rememberCoroutineScope()
    val container=remember(context){(context.applicationContext as DominionApplication).container}
    val cloud=container.cloudAccount
    val authorizer=container.serviceAuthorization
    val activity=remember(context){
        var candidate=context
        while(candidate is ContextWrapper&&candidate !is Activity)candidate=candidate.baseContext
        candidate as? Activity
    }
    var metadata by remember(service){mutableStateOf<ServiceConnectionMetadata?>(null)}
    var error by remember(service){mutableStateOf("")}
    var pendingId by rememberSaveable(service){mutableStateOf<String?>(null)}
    var pendingAccount by rememberSaveable(service){mutableStateOf<String?>(null)}
    var pendingResult by remember(service){mutableStateOf<CompletableDeferred<ServiceAuthorizationStep.Authorized>?>(null)}
    suspend fun refresh(){metadata=vm.refreshServiceConnections().firstOrNull{it.service==service};error=""}
    suspend fun finish(result:ServiceAuthorizationStep.Authorized){
        val id=requireNotNull(pendingId)
        check(pendingAccount==cloud.savedAccountId())
        val code=result.code
        try{cloud.finishServiceAuthorization(id,code);refresh()}
        finally{pendingId=null;pendingAccount=null}
    }
    val permission=rememberLauncherForActivityResult(ActivityResultContracts.StartIntentSenderForResult()){result->
        val waiter=pendingResult
        try{
            check(result.resultCode==Activity.RESULT_OK)
            val authorized=authorizer.result(requireNotNull(activity),result.data)
            if(waiter!=null&&waiter.isActive)waiter.complete(authorized)
            else if(pendingId!=null&&pendingAccount==cloud.savedAccountId())scope.launch{
                // Activity recreation may have replaced the original waiter.
                // The saved request ID is rechecked by the account-bound server.
                try{finish(authorized)}catch(cancelled:CancellationException){throw cancelled}
                catch(_:Exception){error="계정 연결 결과를 확인하지 못했어요."}
            }
        }catch(failure:Exception){
            if(waiter!=null&&waiter.isActive)waiter.completeExceptionally(failure)
            else{pendingId=null;pendingAccount=null;error="계정 연결을 완료하지 않았어요."}
        }
    }
    val host=remember(service,activity,authorizer,vm){object:NativeUiHost{
        override val actions=setOf("system_action")
        override val systemKinds=setOf("a4.connection.authorize","a4.connection.disconnect","a4.connection.refresh")
        override suspend fun execute(opcode:String,arguments:JsonObject,onCue:suspend ()->Unit):UiActionResult{
            require(opcode=="system_action")
            require(arguments.getAsJsonObject("params").size()==0)
            when(arguments["kind"].asString){
                "a4.connection.refresh"->refresh()
                "a4.connection.disconnect"->{cloud.disconnectService(service);refresh()}
                "a4.connection.authorize"->{
                    val request=cloud.beginServiceAuthorization(service)
                    if(request.status=="connected"){refresh();return UiActionResult(true)}
                    pendingId=request.id;pendingAccount=cloud.savedAccountId()
                    val authorization=authorizer.begin(requireNotNull(activity),request)
                    if(authorization is ServiceAuthorizationStep.Resolution){
                        val deferred=CompletableDeferred<ServiceAuthorizationStep.Authorized>()
                        pendingResult=deferred
                        try{
                            val intent=authorization.intent
                            permission.launch(IntentSenderRequest.Builder(intent.intentSender).build());onCue()
                            finish(deferred.await())
                        }finally{pendingResult=null;deferred.cancel()}
                    }else finish(authorization as ServiceAuthorizationStep.Authorized)
                }
                else->throw IllegalArgumentException("Unsupported account action")
            }
            return UiActionResult(true,data=JsonObject().apply{addProperty("connected",metadata?.connected==true)})
        }
    }}
    LaunchedEffect(lifecycle,service){lifecycle.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED){
        try{refresh()}catch(cancelled:CancellationException){throw cancelled}
        catch(_:Exception){error="계정 연결 상태를 불러오지 못했어요."}
    }}
    DisposableEffect(service){onDispose{pendingResult?.cancel()}}
    val description=when(service){"gmail"->"연결한 계정의 메일 목록을 확인할 수 있어요.";"google_calendar"->"연결한 계정의 일정을 확인할 수 있어요.";else->"연결한 계정의 파일 목록을 찾아볼 수 있어요."}
    val values=mapOf("language" to JsonPrimitive(if(lang==Lang.KO)"ko"else"en"),
        "connected" to JsonPrimitive(metadata?.connected==true),"available" to JsonPrimitive(metadata?.configured==true),
        "account" to JsonPrimitive(metadata?.account.orEmpty()),"description" to JsonPrimitive(description),
        "status" to JsonPrimitive(error.ifBlank{if(metadata==null)"연결 상태를 확인하고 있어요."else if(metadata?.configured==false)"서비스 연결을 준비하고 있어요."else""}))
    NativeUiRoute("settings/service-account",vm,host,values,Modifier.fillMaxWidth(),scrollRoot=false)
}
