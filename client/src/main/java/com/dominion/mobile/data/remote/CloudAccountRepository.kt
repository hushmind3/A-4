package com.dominion.mobile.data.remote

import android.content.Context
import com.dominion.mobile.data.local.EncryptedRecordStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.ResponseBody
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.net.URI
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64
import java.util.concurrent.TimeUnit

const val CLOUD_ORIGIN = "https://dominion-cloud.dominion-hushmind.workers.dev"

internal object MobileSessionProtocol {
    private val idPattern = Regex("[A-Za-z0-9_-]{43}")
    private fun encode(bytes: ByteArray) = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
    fun token() = "dapp_" + encode(ByteArray(32).also { SecureRandom().nextBytes(it) })
    fun hash(token: String) = encode(MessageDigest.getInstance("SHA-256").digest(token.toByteArray(Charsets.UTF_8)))
    fun validToken(token: String) = token.startsWith("dapp_") && idPattern.matches(token.removePrefix("dapp_"))
    fun loginUrl(id:String):String {
        require(idPattern.matches(id)) { "Invalid login ID" }
        return "$CLOUD_ORIGIN/mobile/sign-in?code=$id"
    }
    fun approvalUrl(id:String,supplied:String):String {
        val expected=loginUrl(id)
        require(supplied==expected && URI(supplied).scheme=="https") { "Invalid login URL" }
        return expected
    }
    fun browserLoginUrl(id:String,provider:String):String {
        val verified=loginUrl(id)
        return when(provider){
            "google"->verified
            "kakao","naver","apple"->"$CLOUD_ORIGIN/v1/auth/$provider/start?app_code=$id"
            else->error("Unsupported login provider")
        }
    }
}

data class MobileSession(val id: String, val token: String, val verificationUrl: String, val verifiedAccountId: String? = null)
data class CloudStatus(val id: String, val status: String, val expires_at: Long)
data class CloudIdentity(val account_id: String, val scope: String, val app_session_id: String)
data class CloudBilling(val plan: String, val free_daily_remaining: Int, val free_daily_limit: Int,
    val account_id: String? = null, val credits_micro_krw: Long? = null,
    val free_monthly_remaining: Int? = null, val free_monthly_limit: Int? = null,
    val free_quota_reset_utc: String? = null, val valid_until: Long? = null,
    val pro_price_krw: Long? = null, val checkout_enabled: Boolean? = null) {
    fun verifiedFor(accountId: String): CloudBilling {
        require(account_id == accountId && accountId.isNotBlank())
        require(plan.isNotBlank() && free_daily_limit >= 0 && free_daily_remaining in 0..free_daily_limit)
        require(credits_micro_krw != null && credits_micro_krw >= 0)
        return this
    }
    fun balanceKrw(): String? = credits_micro_krw?.let {
        java.math.BigDecimal.valueOf(it, 3).stripTrailingZeros().toPlainString() + "원"
    }
}
data class CloudModel(val id: String, val name: String, val free: Boolean)
data class CloudModels(val data: List<CloudModel>)
internal data class MobileGoogleConfig(val google_client_id:String?,val mobile_google_login:Boolean=false,
    val providers:Map<String,Boolean>?=null,val mobile_oauth_login:Boolean=false,val mobile_session_api:Int=0)
private data class MobileGoogleRequest(val id:String,val credential:String)
private data class MobileGoogleResponse(val id:String,val status:String)
private data class MobileLoginRequest(val token_hash: String)
private data class MobileSessionResponse(val id: String, val expires_in: Int, val status: String, val verification_uri: String)
private data class DisconnectResponse(val status: String)
data class CloudBrowserSession(val host:String="",val updatedAt:Long=0)
data class CloudBrowserSessions(val sessions:List<CloudBrowserSession>?=null)
data class CloudBrowserRead(val url:String="",val host:String="",val title:String="",val text:String="")
data class CloudWorkEvent(val id:String="",val role:String="",val text:String="",val createdAt:Long=0)
data class CloudWorkAsset(val id:String="",val kind:String="",val mime:String="",val name:String="",
    val size:Long=0,val createdAt:Long=0)
data class CloudWork(val id:String="",val kind:String="",val title:String="",val status:String="",
    val waitingFor:String?=null,val result:String?=null,val createdAt:Long=0,val updatedAt:Long=0,
    val events:List<CloudWorkEvent>?=null,val assets:List<CloudWorkAsset>?=null) {
    fun checked():CloudWork {
        require(id.matches(Regex("[a-f0-9-]{36}"))&&kind in setOf("research","browser","phone","admin","document","image")&&
            status in setOf("queued","running","waiting","done","failed","cancelled")&&title.length<=160)
        return this
    }
}
data class CloudWorks(val work:List<CloudWork>?=null)
data class CloudWorkAck(val id:String="",val status:String="")
data class CloudWorkCreate(val client_id:String,val kind:String,val title:String,val request:String,
    val metadata:Map<String,String> = emptyMap())
data class CloudWorkMessage(val client_id:String,val text:String)
data class CloudPushConfig(val project_id:String="",val application_id:String="",
    val api_key:String="",val sender_id:String="") {
    fun checked():CloudPushConfig {
        require(project_id.matches(Regex("[a-z][a-z0-9-]{3,62}")) &&
            application_id.matches(Regex("1:[0-9]{6,20}:android:[a-f0-9]{8,40}")) &&
            api_key.length in 20..200 && sender_id.matches(Regex("[0-9]{6,20}")))
        return this
    }
}
data class CloudPushAck(val ok:Boolean=false)
data class CloudVoiceCapabilities(val stt:Boolean=false, val tts_en:Boolean=false,
    val tts_ko:Boolean=false,val mode:String="cloud_only",val max_audio_seconds:Int=20)
data class CloudTranscript(val text:String,val language:String,val remaining:Int)
private data class CloudSpeechText(val text:String,val language:String)
private data class CloudTaskRequest(val client_id:String,val prompt:String)
data class CloudToolCapabilities(val tools:List<String> = emptyList(),val direct_tools:Boolean=false)
data class CloudDirectObservation(val tool:String,val status:String,val source:String,
    val observed_at:Long,val observation:String)
data class CloudToolReceipt(val step:Int,val tool:String,val status:String,
    val observed_at:Long,val source:String,val observation:String)
data class CloudTask(val id:String,val status:String,val steps:Int=0,
    val result:String?=null,val error:String?=null,val updated_at:Long=0,
    val evidence:List<CloudToolReceipt>?=null) {
    fun checked(expectedId:String?=null):CloudTask {
        require(runCatching{java.util.UUID.fromString(id).toString()==id}.getOrDefault(false))
        require(expectedId==null||expectedId==id)
        require(status in setOf("queued","running","done","failed","cancelled"))
        require(steps in 0..5)
        require(result==null||result.length<=5000)
        evidence?.let { rows ->
            require(rows.size<=5 && rows.map{it.step}.distinct().size==rows.size)
            require(rows.all{it.step in 1..steps && it.tool in setOf("clock","web.read","web.search","browser.read","browser.links","korea.portal") &&
                it.status in setOf("ok","failed") && it.observed_at>0 &&
                it.source.length<=1000 && it.observation.length<=4000})
        }
        return this
    }
}
private interface CloudApi {
    @GET("v1/public-config") suspend fun publicConfig():MobileGoogleConfig
    @POST("v1/auth/mobile/google") suspend fun mobileGoogle(@Header("Authorization") auth:String,@Body body:MobileGoogleRequest):MobileGoogleResponse
    @POST("v1/auth/mobile/start") suspend fun start(@Body request: MobileLoginRequest): MobileSessionResponse
    @GET("v1/auth/mobile/status") suspend fun status(@Header("Authorization") auth: String): CloudStatus
    @POST("v1/auth/mobile/renew") suspend fun renew(@Header("Authorization") auth: String): CloudStatus
    @GET("v1/me") suspend fun me(@Header("Authorization") auth: String): CloudIdentity
    @GET("v1/billing") suspend fun billing(@Header("Authorization") auth: String): CloudBilling
    @GET("v1/models") suspend fun models(@Header("Authorization") auth: String): CloudModels
    @POST("v1/chat/completions") suspend fun complete(@Header("Authorization") auth:String,
        @Body request:CloudCompletionRequest):CloudCompletionResponse
    @GET("v1/agent/jobs/capabilities") suspend fun agentCapabilities(@Header("Authorization") auth:String):CloudToolCapabilities
    @POST("v1/agent/jobs/tools") suspend fun runAgentTool(@Header("Authorization") auth:String,
        @Body body:com.google.gson.JsonObject):CloudDirectObservation
    @POST("v1/agent/jobs") suspend fun startCloudJob(@Header("Authorization") auth:String,
        @Body body:CloudTaskRequest):CloudTask
    @GET("v1/agent/jobs/{id}") suspend fun cloudJob(@Header("Authorization") auth:String,
        @Path("id") id:String):CloudTask
    @POST("v1/agent/jobs/{id}/cancel") suspend fun cancelCloudJob(@Header("Authorization") auth:String,
        @Path("id") id:String):CloudTask
    @GET("v1/voice/capabilities") suspend fun voiceCapabilities(@Header("Authorization") auth:String):CloudVoiceCapabilities
    @POST("v1/voice/transcriptions") suspend fun transcribeCloud(
        @Header("Authorization") auth:String,@Header("x-dominion-language") language:String,
        @Body body:okhttp3.RequestBody):CloudTranscript
    @retrofit2.http.Streaming
    @POST("v1/voice/speech") suspend fun synthesizeCloud(
        @Header("Authorization") auth:String,@Body body:CloudSpeechText):ResponseBody
    @POST("v1/auth/mobile/logout") suspend fun disconnect(@Header("Authorization") auth: String, @Body body: Map<String, String>): DisconnectResponse
    @GET("v1/push/config") suspend fun pushConfig(@Header("Authorization") auth:String):CloudPushConfig
    @POST("v1/push/register") suspend fun registerPush(@Header("Authorization") auth:String,
        @Body body:Map<String,String>):CloudPushAck
    @POST("v1/realtime/rooms") suspend fun openRealtime(@Header("Authorization") auth:String,
        @Body request:RealtimeCallRequest):RealtimeCallGrant
    @POST("v1/voice/dictation/sessions") suspend fun beginDictation(@Header("Authorization") auth:String,
        @Body request:DictationStart):DictationGrant
    @PUT("v1/voice/dictation/sessions/{id}") suspend fun finishDictation(@Header("Authorization") auth:String,
        @Path("id") id:String,@Body request:DictationFinish):Map<String,String>
    @GET("v1/voice/presets") suspend fun voicePresets(@Header("Authorization") auth:String):VoicePresetCatalog
    @GET("v1/connections") suspend fun serviceConnections(@Header("Authorization") auth:String):ServiceConnectionCatalog
    @POST("v1/connections/google/requests") suspend fun beginServiceAuthorization(@Header("Authorization") auth:String,
        @Body request:Map<String,String>):ServiceAuthorizationRequest
    @POST("v1/connections/google/requests/{id}") suspend fun finishServiceAuthorization(@Header("Authorization") auth:String,
        @Path("id") id:String,@Body request:ServiceAuthorizationCode):ServiceAuthorizationStatus
    @DELETE("v1/connections/{service}") suspend fun disconnectService(@Header("Authorization") auth:String,
        @Path("service") service:String):ServiceAuthorizationStatus
    @POST("v1/connections/read") suspend fun readService(@Header("Authorization") auth:String,
        @Body request:Map<String,String>):retrofit2.Response<com.google.gson.JsonObject>
    @retrofit2.http.Streaming
    @POST("v1/voice/preview") suspend fun voicePreview(@Header("Authorization") auth:String,
        @Body request:Map<String,String>):ResponseBody
    @GET("v1/ui/screens/{route}") suspend fun nativeScreen(@Header("Authorization") auth:String,
        @Path(value="route", encoded=true) route:String, @Header("If-None-Match") etag:String?):retrofit2.Response<ResponseBody>
    @POST("v1/work") suspend fun createWork(@Header("Authorization") auth:String,
        @Body body:CloudWorkCreate):CloudWork
    @GET("v1/work") suspend fun works(@Header("Authorization") auth:String):CloudWorks
    @GET("v1/work/{id}") suspend fun work(@Header("Authorization") auth:String,
        @Path("id") id:String):CloudWork
    @retrofit2.http.Streaming
    @GET("v1/work/{id}/assets/{asset}") suspend fun workAsset(@Header("Authorization") auth:String,
        @Path("id") id:String,@Path("asset") asset:String):okhttp3.ResponseBody
    @POST("v1/work/{id}/message") suspend fun workMessage(@Header("Authorization") auth:String,
        @Path("id") id:String,@Body body:CloudWorkMessage):CloudWorkAck
    @POST("v1/work/{id}/cancel") suspend fun cancelWork(@Header("Authorization") auth:String,
        @Path("id") id:String):CloudWorkAck
    @POST("v1/browser/session") suspend fun saveBrowserSession(@Header("Authorization") auth:String,
        @Body body:Map<String,String>):CloudBrowserSession
    @GET("v1/browser/sessions") suspend fun browserSessions(@Header("Authorization") auth:String):CloudBrowserSessions
    @POST("v1/browser/read") suspend fun readBrowser(@Header("Authorization") auth:String,
        @Body body:Map<String,String>):CloudBrowserRead
}

/** Mobile account credentials stay in this repository and account-scoped clients. */

data class CloudAccountSnapshot(
    val sessionId: String? = null,
    val approvalUrl: String? = null,
    val status: String = "disconnected",
    val expiresAt: Long = 0,
    val accountId: String? = null,
    val billing: CloudBilling? = null,
    val models: List<CloudModel> = emptyList()
)

class CloudAccountRepository(context: Context) {
    private val appContext = context.applicationContext
    private val store = EncryptedRecordStore(appContext, "dominion_cloud_session", MobileSession::class.java)
    private val lock = Mutex()
    /** Verified account from encrypted mobile session; no network or token is exposed. */
    fun savedAccountId():String? = runCatching{
        loadSession()?.verifiedAccountId?.takeIf{it.isNotBlank()}
    }.getOrNull()
    private val api = Retrofit.Builder().baseUrl("$CLOUD_ORIGIN/")
        .client(OkHttpClient.Builder().followRedirects(false).followSslRedirects(false)
            .retryOnConnectionFailure(false).connectTimeout(15,TimeUnit.SECONDS)
            .readTimeout(120,TimeUnit.SECONDS).callTimeout(130, TimeUnit.SECONDS).build())
        .addConverterFactory(GsonConverterFactory.create()).build().create(CloudApi::class.java)

    private fun loadSession(): MobileSession? = store.load()?.let {
        require(MobileSessionProtocol.validToken(it.token))
        // The authenticated local record contributes only its validated ID and token.
        // Derive the login address; never navigate to a stored address.
        it.copy(verificationUrl=MobileSessionProtocol.loginUrl(it.id))
    }

    suspend fun begin(): CloudAccountSnapshot = withContext(Dispatchers.IO) {
        lock.withLock {
            check(loadSession() == null) { "Disconnect existing session first" }
            val token = MobileSessionProtocol.token()
            val response = api.start(MobileLoginRequest(MobileSessionProtocol.hash(token)))
            require(response.status == "pending" && response.expires_in in 1..600)
            val pair = MobileSession(response.id, token, MobileSessionProtocol.approvalUrl(response.id, response.verification_uri))
            store.save(pair)
            CloudAccountSnapshot(pair.id, pair.verificationUrl, "pending", System.currentTimeMillis()/1000 + response.expires_in)
        }
    }

    internal suspend fun nativeGoogleConfig():String = withContext(Dispatchers.IO) {
        val config=api.publicConfig()
        check(config.mobile_session_api>=1){"Mobile authentication server update required"}
        check(config.mobile_google_login){"Native Google login is not configured"}
        requireNotNull(config.google_client_id).also{
            require(it.matches(Regex("[A-Za-z0-9_-]+\\.apps\\.googleusercontent\\.com")))
        }
    }

    internal suspend fun loginProviders():Set<String> = withContext(Dispatchers.IO){
        val config=api.publicConfig()
        check(config.mobile_session_api>=1){"Mobile authentication server update required"}
        if(!config.mobile_oauth_login)emptySet() else
            setOf("google","kakao","naver","apple").filter{config.providers?.get(it)==true}.toSet()
    }

    internal fun browserLoginUrl(pending:CloudAccountSnapshot,provider:String):String{
        require(pending.status=="pending")
        val id=requireNotNull(pending.sessionId)
        MobileSessionProtocol.approvalUrl(id,requireNotNull(pending.approvalUrl))
        return MobileSessionProtocol.browserLoginUrl(id,provider)
    }

    // Reuse a pending challenge after cancellation or process recreation.
    internal suspend fun beginLogin():CloudAccountSnapshot {
        val current=refreshIdentity()
        return if(current.status=="pending"||current.status=="approved")current else begin()
    }

    internal suspend fun finishGoogle(id:String,credential:String):CloudAccountSnapshot {
        withContext(Dispatchers.IO){lock.withLock{
            val pair=requireNotNull(loadSession()){"Login request expired"}
            check(pair.id==id&&credential.length in 1..10000)
            try{
                val result=api.mobileGoogle("Bearer "+pair.token,MobileGoogleRequest(id,credential))
                check(result.id==id&&result.status=="approved")
            }catch(e:kotlinx.coroutines.CancellationException){throw e}
            catch(e:Exception){
                // A lost HTTP response may follow a successful atomic approval.
                val status=api.status("Bearer "+pair.token)
                if(status.id!=id||status.status!="approved")throw e
            }
        }}
        return refreshIdentity()
    }

    // Only the server decides validity; refresh before expiry without
    // asking the user to sign in or changing the existing account namespace.
    private suspend fun mobileStatus(pair:MobileSession):CloudStatus {
        val auth="Bearer "+pair.token
        val status=api.status(auth)
        require(status.id==pair.id)
        if(status.status!="approved" || status.expires_at-System.currentTimeMillis()/1000>7L*86400)
            return status
        val renewed=try{api.renew(auth)}catch(e:retrofit2.HttpException){
            if(e.code()==401)return api.status(auth).also{require(it.id==pair.id)}
            throw e
        }
        require(renewed.id==pair.id&&renewed.status=="approved"&&renewed.expires_at>=status.expires_at)
        return renewed
    }

    // A network interruption does not log out a verified local account.
    // A confirmed server expiry/revocation is handled by the login screen.
    internal suspend fun maintainSession():String=withContext(Dispatchers.IO){lock.withLock{
        val pair=loadSession() ?: return@withLock "disconnected"
        if(pair.verifiedAccountId.isNullOrBlank())return@withLock "pending"
        try{mobileStatus(pair).status}catch(e:retrofit2.HttpException){
            if(e.code()==410)"expired" else throw e
        }
    }}

    // Sign-in is complete when the authenticated identity is verified. Usage
    // and provider catalogs are not prerequisites for entering the app.
    internal suspend fun refreshIdentity():CloudAccountSnapshot=refresh(includeUsage=false)
    suspend fun refresh():CloudAccountSnapshot=refresh(includeUsage=true)
    private suspend fun refresh(includeUsage:Boolean): CloudAccountSnapshot = withContext(Dispatchers.IO) {
        lock.withLock {
            val pair = loadSession() ?: return@withLock CloudAccountSnapshot()
            val auth = "Bearer ${pair.token}"
            val status = try { mobileStatus(pair) } catch (e: retrofit2.HttpException) {
                if (e.code() == 410) {
                    store.clear()
                    return@withLock CloudAccountSnapshot(status = "expired")
                }
                throw e
            }
            require(status.id == pair.id)
            when (status.status) {
                "pending" -> CloudAccountSnapshot(pair.id, pair.verificationUrl, status.status, status.expires_at)
                "approved" -> {
                    val identity = api.me(auth)
                    require(identity.app_session_id == pair.id && identity.scope == "free_inference")
                    require(identity.account_id.isNotBlank())
                    require(pair.verifiedAccountId == null || pair.verifiedAccountId == identity.account_id)
                    if (pair.verifiedAccountId == null) store.save(pair.copy(verifiedAccountId = identity.account_id))
                    // Account authentication is independent of optional billing/catalog availability.
                    val billing = if(includeUsage) kotlinx.coroutines.withTimeoutOrNull(5_000L) {
                        optionalCloud { api.billing(auth).verifiedFor(identity.account_id) }
                    } else null
                    val catalog = if(includeUsage) kotlinx.coroutines.withTimeoutOrNull(5_000L) {
                        optionalCloud { api.models(auth).data.filter { it.free } }
                    } else null
                    runCatching{
                        com.dominion.mobile.data.remote.PhoneBridge(appContext,identity.account_id)
                            .saveConfig(com.dominion.mobile.data.remote.PhoneBridgeConfig(CLOUD_ORIGIN,pair.token))
                    }
                    CloudAccountSnapshot(pair.id, status = "approved", expiresAt = status.expires_at,
                        accountId = identity.account_id, billing = billing,
                        models = catalog.orEmpty())
                }
                "revoked", "expired" -> {
                    store.clear()
                    CloudAccountSnapshot(status = status.status)
                }
                else -> error("Unknown cloud session state")
            }
        }
    }

    private suspend fun <T> optionalCloud(block:suspend ()->T):T? = try{block()}
    catch(e:kotlinx.coroutines.CancellationException){throw e}
    catch(e:retrofit2.HttpException){if(e.code()==401||e.code()==403)throw e else null}
    catch(_:java.io.IOException){null}

    private suspend fun approved(): Pair<MobileSession,CloudIdentity> {
        val pair=requireNotNull(loadSession()){"Account sign-in required"}
        val auth="Bearer "+pair.token
        val status=mobileStatus(pair)
        check(status.id==pair.id && status.status=="approved" && status.expires_at>System.currentTimeMillis()/1000)
        val identity=api.me(auth)
        check(identity.scope=="free_inference" && identity.app_session_id==pair.id &&
            identity.account_id.isNotBlank() && (pair.verifiedAccountId==null || pair.verifiedAccountId==identity.account_id))
        if(pair.verifiedAccountId==null)store.save(pair.copy(verifiedAccountId=identity.account_id))
        return pair to identity
    }

    suspend fun complete(model:String,messages:List<CloudChatMessage>):CloudCompletion =
        withContext(Dispatchers.IO) { lock.withLock {
            val (pair,identity)=approved()
            val auth="Bearer "+pair.token
            check(api.models(auth).data.any{it.free && it.id==model})
            val request=CloudCompletionRequest(model,messages).validated()
            val result=api.complete(auth,request).verified(model)
            check(approved().second.account_id==identity.account_id)
            result
        } }

    /** Internal bearer handoff for account-scoped clients in this process. The
     * token is never returned to UI state, logs, exports or notifications. */
    internal suspend fun <T> withSessionToken(block:suspend (String)->T):T =
        withContext(Dispatchers.IO){
            val snapshot=lock.withLock{
                if(savedAccountId()==null)approved()
                val pair=requireNotNull(loadSession()){"DOMINION Cloud login required"}
                require(!pair.verifiedAccountId.isNullOrBlank())
                pair
            }
            val result=block(snapshot.token)
            lock.withLock{check(loadSession()==snapshot){"Account session changed during request"}}
            result
        }

    internal suspend fun beginDictation(language:String,nativeAvailable:Boolean):DictationGrant = withSessionToken { token ->
        require(language in setOf("ko","en"))
        api.beginDictation("Bearer "+token,DictationStart(language,nativeAvailable)).checked()
    }
    suspend fun serviceConnections():ServiceConnectionCatalog=withSessionToken{token->
        api.serviceConnections("Bearer "+token).also{catalog->
            require(catalog.services.size<=24&&catalog.services.map{it.service}.distinct().size==catalog.services.size)
            catalog.services.forEach{require(it.service in ServiceAuthorizationRequest.GOOGLE_SERVICES&&it.name.length<=100&&it.account.orEmpty().length<=320)}
        }
    }
    suspend fun beginServiceAuthorization(service:String):ServiceAuthorizationRequest=withSessionToken{token->
        require(service in ServiceAuthorizationRequest.GOOGLE_SERVICES)
        api.beginServiceAuthorization("Bearer "+token,mapOf("service" to service)).checked().also{check(it.service==service)}
    }
    suspend fun finishServiceAuthorization(id:String,code:String)=withSessionToken{token->
        require(java.util.UUID.fromString(id).toString()==id&&code.length in 8..4096)
        check(api.finishServiceAuthorization("Bearer "+token,id,ServiceAuthorizationCode(code)).status=="connected")
    }
    suspend fun disconnectService(service:String)=withSessionToken{token->
        require(service in ServiceAuthorizationRequest.GOOGLE_SERVICES)
        check(api.disconnectService("Bearer "+token,service).status=="disconnected")
    }
    internal suspend fun readService(service:String,query:String):String=withSessionToken{token->
        require(service in ServiceAuthorizationRequest.GOOGLE_SERVICES&&query.length<=300)
        val response=api.readService("Bearer "+token,mapOf("service" to service,"query" to query))
        if(response.code()==409)return@withSessionToken com.google.gson.JsonObject().apply{
            addProperty("status","authentication_required");addProperty("service",service)
        }.toString()
        if(!response.isSuccessful)throw retrofit2.HttpException(response)
        requireNotNull(response.body()).also{check(it["status"]?.asString=="completed"&&it["service"]?.asString==service)}.toString()
    }
    suspend fun voicePresets():VoicePresetCatalog=withSessionToken{token->api.voicePresets("Bearer "+token).checked()}
    suspend fun previewVoice(preset:String,language:String):ByteArray=kotlinx.coroutines.withTimeout(20_000){withSessionToken{token->
        require(preset.matches(Regex("[a-z][a-z0-9-]{0,63}"))&&language in setOf("ko","en"))
        api.voicePreview("Bearer "+token,mapOf("preset" to preset,"language" to language)).use{body->
            require(body.contentLength()<=480044&&body.contentType()?.toString()?.startsWith("audio/wav")==true)
            val bytes=body.byteStream().use{input->
                val output=java.io.ByteArrayOutputStream();val chunk=ByteArray(8192)
                while(true){val count=input.read(chunk);if(count<0)break;require(output.size()+count<=480044);output.write(chunk,0,count)}
                output.toByteArray()
            }
            require(bytes.size>=44&&String(bytes,0,4,Charsets.US_ASCII)=="RIFF"&&String(bytes,8,4,Charsets.US_ASCII)=="WAVE")
            bytes
        }
    }}
    internal suspend fun finishDictation(grant:DictationGrant,seconds:Double,outcome:String) = withSessionToken { token ->
        require(seconds.isFinite()&&seconds in 0.0..grant.max_seconds.toDouble())
        require(outcome in setOf("completed","cancelled","no_speech","failed"))
        check(api.finishDictation("Bearer "+token,grant.session_id,
            DictationFinish(grant.session_token,seconds,outcome))["status"]=="ended")
    }

    internal suspend fun nativeScreen(route:String,etag:String?):NativeScreenReply = withSessionToken { token ->
        require(route.matches(Regex("[a-z][a-z0-9_/-]{0,119}")) && !route.contains(".."))
        val owner=requireNotNull(savedAccountId())
        val response=api.nativeScreen("Bearer "+token,route,etag?.takeIf{it.length<=96})
        val body=response.body()?.use { data ->
            require(data.contentLength()<=96000)
            data.byteStream().use{input->
                val bytes=java.io.ByteArrayOutputStream()
                val chunk=ByteArray(8192)
                while(true){val count=input.read(chunk);if(count<0)break;require(bytes.size()+count<=96000);bytes.write(chunk,0,count)}
                bytes.toString("UTF-8")
            }
        }
        response.errorBody()?.close()
        check(savedAccountId()==owner)
        NativeScreenReply(response.code(),response.headers()["etag"]?.takeIf{it.length<=96},body)
    }

    /** A previously verified inference grant is authorized by the Worker on
     * every completion. Do not perform redundant status/me/catalog requests per
     * model step; refresh/selection still check the real account and model list. */
    suspend fun completeForMobile(model:String,messages:List<CloudChatMessage>,maxTokens:Int=512,nativeTools:List<String>?=null):CloudCompletion =
        withSessionToken{token->
            val request=CloudCompletionRequest("dominion/free-auto",messages,max_tokens=maxTokens,native_tools=nativeTools).validated()
            api.complete("Bearer "+token,request).verified(request.model)
        }

    /** The phone transmits only bounded microphone PCM. STT/TTS models run in
     * DOMINION Cloud and cannot receive the mobile session token from callers. */
    /** Read-only cloud research job. State persists after app process death.
     * A stable client UUID makes submit/retry idempotent per verified owner. */
    suspend fun submitCloudTask(prompt:String,clientId:String):CloudTask=withContext(Dispatchers.IO){
        require(prompt.isNotBlank()&&prompt.length<=3500)
        require(java.util.UUID.fromString(clientId).toString()==clientId)
        lock.withLock{
            val pair=if(savedAccountId()==null)approved().first
                else requireNotNull(loadSession()){"DOMINION Cloud login required"}
            api.startCloudJob("Bearer "+pair.token,CloudTaskRequest(clientId,prompt)).checked()
        }
    }

    suspend fun cloudTask(id:String):CloudTask=withContext(Dispatchers.IO){
        require(java.util.UUID.fromString(id).toString()==id)
        lock.withLock{
            val pair=if(savedAccountId()==null)approved().first
                else requireNotNull(loadSession()){"DOMINION Cloud login required"}
            api.cloudJob("Bearer "+pair.token,id).checked(id)
        }
    }

    suspend fun cancelCloudTask(id:String):CloudTask=withContext(Dispatchers.IO){
        require(java.util.UUID.fromString(id).toString()==id)
        lock.withLock{
            val pair=if(savedAccountId()==null)approved().first
                else requireNotNull(loadSession()){"DOMINION Cloud login required"}
            api.cancelCloudJob("Bearer "+pair.token,id).checked(id)
        }
    }

    suspend fun directToolNames():Set<String> = withContext(Dispatchers.IO){
        lock.withLock{
            val pair=if(savedAccountId()==null)approved().first
                else requireNotNull(loadSession())
            val caps=try{api.agentCapabilities("Bearer "+pair.token)}
                catch(e:retrofit2.HttpException){if(e.code() in setOf(404,503))return@withLock emptySet<String>() else throw e}
            if(caps.direct_tools)caps.tools.toSet().intersect(setOf("web.search","browser.read","browser.links"))
            else emptySet()
        }
    }

    suspend fun directTool(tool:String,args:com.google.gson.JsonObject):String=withContext(Dispatchers.IO){
        require(tool in setOf("web.search","browser.read","browser.links"))
        val body=com.google.gson.JsonObject().apply{addProperty("tool",tool);add("args",args)}
        lock.withLock{
            val pair=if(savedAccountId()==null)approved().first
                else requireNotNull(loadSession())
            val result=api.runAgentTool("Bearer "+pair.token,body)
            require(result.tool==tool && result.status in setOf("ok","failed") &&
                result.source==(if(tool=="web.search")args["source"].asString else args["url"].asString) &&
                result.observed_at>0 && result.observation.length in 1..4000)
            check(result.status=="ok"){result.observation}
            result.observation
        }
    }

    suspend fun mobileVoiceCapabilities():CloudVoiceCapabilities=withContext(Dispatchers.IO){
        lock.withLock{
            val pair=if(savedAccountId()==null)approved().first
                else requireNotNull(loadSession()){"DOMINION Cloud login required"}
            api.voiceCapabilities("Bearer "+pair.token)
        }
    }

    suspend fun transcribeForMobile(wav:ByteArray,language:String):String=withContext(Dispatchers.IO){
        require(com.dominion.mobile.data.WaveAudio.isWave(wav)&&wav.size in 8044..640044)
        require(language in setOf("ko","en"))
        lock.withLock{
            val pair=if(savedAccountId()==null)approved().first
                else requireNotNull(loadSession()){"DOMINION Cloud login required"}
            val result=api.transcribeCloud("Bearer "+pair.token,language,
                wav.toRequestBody("audio/wav".toMediaType()))
            result.text.trim().also{require(it.isNotBlank()&&it.length<=5000)}
        }
    }

    suspend fun speakForMobile(text:String,language:String):ByteArray=withContext(Dispatchers.IO){
        require(text.isNotBlank()&&text.length<=700&&language in setOf("ko","en"))
        lock.withLock{
            val pair=if(savedAccountId()==null)approved().first
                else requireNotNull(loadSession()){"DOMINION Cloud login required"}
            val response=api.synthesizeCloud("Bearer "+pair.token,CloudSpeechText(text,language))
            response.use{body->
                val length=body.contentLength()
                require(length<0||length in 64..3000000){"Cloud voice audio too large"}
                body.byteStream().use{input->
                    val output=java.io.ByteArrayOutputStream()
                    val buffer=ByteArray(8192)
                    while(true){
                        val n=input.read(buffer)
                        if(n<0)break
                        require(output.size()+n<=3000000){"Cloud voice audio too large"}
                        output.write(buffer,0,n)
                    }
                    output.toByteArray().also{require(it.size>=64)}
                }
            }
        }
    }

    suspend fun saveBrowserSession(url:String,cookie:String):CloudBrowserSession=withContext(Dispatchers.IO){
        require(url.startsWith("https://")&&cookie.length in 1..16000)
        withSessionToken{api.saveBrowserSession("Bearer "+it,mapOf("url" to url,"cookie" to cookie))}
    }

    suspend fun browserSessions(): List<CloudBrowserSession> = withContext(Dispatchers.IO){
        withSessionToken{api.browserSessions("Bearer "+it)}.sessions.orEmpty()
    }

    suspend fun readBrowser(url:String):CloudBrowserRead=withContext(Dispatchers.IO){
        require(url.startsWith("https://"))
        withSessionToken{api.readBrowser("Bearer "+it,mapOf("url" to url))}
    }

    suspend fun createWork(clientId:String,kind:String,title:String,request:String,
        metadata:Map<String,String> = emptyMap()):CloudWork=withContext(Dispatchers.IO){
        require(java.util.UUID.fromString(clientId).toString()==clientId)
        val body=CloudWorkCreate(clientId,kind,title.take(160),request.take(3500),metadata)
        withSessionToken{token->
            val auth="Bearer "+token
            val receipt=api.createWork(auth,body)
            // Duplicate POST receipts intentionally omit kind/title. Resolve the same ID, never resubmit.
            val full=if(receipt.kind.isBlank()){
                require(java.util.UUID.fromString(receipt.id).toString()==receipt.id)
                api.work(auth,receipt.id).checked().also{check(it.id==receipt.id)}
            }else receipt.checked()
            check(full.kind==body.kind&&full.title==body.title.trim())
            full
        }
    }

    suspend fun works(): List<CloudWork> = withContext(Dispatchers.IO){
        withSessionToken{api.works("Bearer "+it)}.work.orEmpty().map{it.checked()}
    }

    suspend fun work(id:String):CloudWork=withContext(Dispatchers.IO){
        require(id.matches(Regex("[a-f0-9-]{36}")))
        withSessionToken{api.work("Bearer "+it,id).checked()}
    }

    suspend fun downloadWorkAsset(workId:String,assetId:String):ByteArray=withContext(Dispatchers.IO){
        require(workId.matches(Regex("[a-f0-9-]{36}"))&&assetId.matches(Regex("[a-f0-9-]{36}")))
        val body=withSessionToken{api.workAsset("Bearer "+it,workId,assetId)}
        body.use{
            require(it.contentLength() in -1..8L*1024*1024)
            val output=java.io.ByteArrayOutputStream()
            val input=it.byteStream()
            val buffer=ByteArray(8192)
            while(true){
                val n=input.read(buffer);if(n<0)break
                require(output.size()+n<=8*1024*1024){"Work asset too large"}
                output.write(buffer,0,n)
            }
            output.toByteArray().also{bytes->require(bytes.isNotEmpty())}
        }
    }

    suspend fun workMessage(id:String,text:String,clientId:String):Boolean=withContext(Dispatchers.IO){
        require(id.matches(Regex("[a-f0-9-]{36}"))&&text.isNotBlank()&&text.length<=3000)
        require(java.util.UUID.fromString(clientId).toString()==clientId)
        withSessionToken{api.workMessage("Bearer "+it,id,CloudWorkMessage(clientId,text))}.status=="queued"
    }

    suspend fun cancelWork(id:String):Boolean=withContext(Dispatchers.IO){
        require(id.matches(Regex("[a-f0-9-]{36}")))
        withSessionToken{api.cancelWork("Bearer "+it,id)}.status=="cancelled"
    }

    suspend fun realtimeCall(conversationId:String,sessionId:String,callId:String,video:Boolean):RealtimeCallGrant =
        withContext(Dispatchers.IO){
            val account=requireNotNull(savedAccountId()){"DOMINION Cloud login required"}
            val request=RealtimeCallRequest(account,conversationId,sessionId,callId,video)
            withSessionToken{token->api.openRealtime("Bearer "+token,request).verified(request)}
        }

    suspend fun pushConfig():CloudPushConfig?=withContext(Dispatchers.IO){
        try{
            withSessionToken{token->api.pushConfig("Bearer "+token).checked()}
        }catch(e:retrofit2.HttpException){
            if(e.code() in setOf(404,503))null else throw e
        }
    }

    suspend fun registerPushToken(token:String)=withContext(Dispatchers.IO){
        require(token.length in 20..400&&token.none{it.isISOControl()||it.isWhitespace()})
        val wrapped="fcm:"+token
        withSessionToken{ bearer->
            check(api.registerPush("Bearer "+bearer,mapOf("token" to wrapped)).ok){"FCM registration rejected"}
        }
    }

    suspend fun disconnect(): CloudAccountSnapshot = withContext(Dispatchers.IO) {
        lock.withLock {
            val pair = loadSession() ?: return@withLock CloudAccountSnapshot()
            // Revoke this mobile account session.
            check(api.disconnect("Bearer ${pair.token}", emptyMap()).status == "revoked")
            store.clear()
            CloudAccountSnapshot()
        }
    }
}
