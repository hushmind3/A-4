package com.dominion.mobile.data.remote

import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.HttpUrl.Companion.toHttpUrl
import java.util.concurrent.TimeUnit

/** Transport only: no approval, journaling or automatic redial. */
interface PhoneTransportModule {
    suspend fun health(config: PhoneBridgeConfig): PhoneBridgeHealth
    suspend fun instruction(config: PhoneBridgeConfig, call: PhoneBridgeCall, text: String): Boolean
    suspend fun request(config: PhoneBridgeConfig, call: PhoneBridgeCall, method: String): PhoneBridgeReceipt?
}

/** Immutable routing table. Keep old providers registered until pending calls reconcile. */
class PhoneTransportModules(
    private val selectedId: String = DEFAULT_ID,
    replacements: Map<String, PhoneTransportModule> = emptyMap()
) {
    companion object { const val DEFAULT_ID = "http-v1" }
    private val providers = mapOf(DEFAULT_ID to HttpPhoneTransport()) + replacements.toMap()
    init {
        require(DEFAULT_ID !in replacements)
        require(replacements.keys.all { it.matches(Regex("[a-zA-Z0-9._-]{1,64}")) })
        require(selectedId in providers)
    }
    internal fun selected(): String = selectedId
    internal fun resolve(id: String?): PhoneTransportModule =
        requireNotNull(providers[id ?: DEFAULT_ID]) { "Recorded phone provider unavailable; no automatic reroute" }
}

internal class HttpPhoneTransport : PhoneTransportModule {
    private val gson=Gson()
    private val http=OkHttpClient.Builder().followRedirects(false).followSslRedirects(false)
        .connectTimeout(8,TimeUnit.SECONDS).readTimeout(25,TimeUnit.SECONDS).callTimeout(30,TimeUnit.SECONDS)
        .retryOnConnectionFailure(false).build()
    override suspend fun health(config:PhoneBridgeConfig):PhoneBridgeHealth=withContext(Dispatchers.IO){
        val checked=config.checked()
        val path=if(checked.origin==CLOUD_ORIGIN)"/v1/phone/health" else "/v1/health"
        val request=Request.Builder().url(checked.origin+path)
            .header("Authorization","Bearer "+checked.token).get().build()
        http.newCall(request).execute().use{response->
            check(response.isSuccessful){"전화 어댑터 응답 "+response.code}
            val body=requireNotNull(response.body)
            check(body.contentLength() in -1..2048)
            val source=body.source()
            source.request(2049)
            check(source.buffer.size<=2048)
            gson.fromJson(source.readUtf8(),PhoneBridgeHealth::class.java).checked()
        }
    }
    override suspend fun instruction(config:PhoneBridgeConfig,call:PhoneBridgeCall,text:String):Boolean=withContext(Dispatchers.IO){
        val checked=config.checked()
        val clean=text.trim()
        require(call.id.matches(Regex("[a-f0-9-]{36}"))&&clean.length in 1..500&&clean.none{it=='\u0000'})
        val base=if(checked.origin==CLOUD_ORIGIN)"/v1/phone/calls" else "/v1/calls"
        val request=Request.Builder().url(checked.origin+base+"/"+call.id+"/instruction")
            .header("Authorization","Bearer "+checked.token)
            .post(gson.toJson(mapOf("text" to clean)).toRequestBody("application/json".toMediaType())).build()
        http.newCall(request).execute().use{response->
            check(response.isSuccessful){"전화 지시 응답 "+response.code}
            true
        }
    }
    override suspend fun request(config:PhoneBridgeConfig,call:PhoneBridgeCall,method:String):PhoneBridgeReceipt?=withContext(Dispatchers.IO){
        val checked=config.checked()
        require(call.id.matches(Regex("[a-f0-9-]{36}"))&&call.number.matches(Regex("\\+82[1-9][0-9]{7,10}"))&&call.goal.length in 3..800)
        val base=if(checked.origin==CLOUD_ORIGIN)"/v1/phone/calls" else "/v1/calls"
        val endpoint=checked.origin+base+when(method){"start"->"";"cancel"->"/"+call.id+"/cancel";"status"->"/"+call.id;else->error("Invalid action")}
        val request=Request.Builder().url(endpoint).header("Authorization","Bearer "+checked.token).apply{
            if(method!="status")post((if(method=="start")gson.toJson(call) else "{}").toRequestBody("application/json".toMediaType()))
        }.build()
        http.newCall(request).execute().use{response->
            if(method=="status"&&response.code==404)return@withContext null
            check(response.isSuccessful){"전화 서버 응답 "+response.code}
            val body=requireNotNull(response.body)
            check(body.contentLength() in -1..32768)
            val source=body.source()
            source.request(32769)
            check(source.buffer.size<=32768)
            val receipt=gson.fromJson(source.readUtf8(),PhoneBridgeReceipt::class.java)
            check(receipt.id==call.id&&receipt.status in setOf("queued","dialing","connected","cancel_requested",
                "reported","ended","failed","cancelled","unknown","expired"))
            val rows=receipt.utterances.orEmpty()
            require(rows.size<=200&&rows.map{it.seq}.distinct().size==rows.size&&
                rows.all{it.seq>0&&it.speaker in setOf("ai","callee")&&it.text.isNotBlank()&&it.text.length<=800&&it.created>0})
            receipt
        }
    }
}

internal object PhoneTransportContract {
    fun checkCall(call:PhoneBridgeCall) {
        require(java.util.UUID.fromString(call.id).toString()==call.id && call.approved &&
            call.number.matches(Regex("\\+82[1-9][0-9]{7,10}")) && call.goal.length in 3..800)
    }
    fun checkReceipt(call:PhoneBridgeCall,method:String,receipt:PhoneBridgeReceipt?):PhoneBridgeReceipt? {
        if(receipt==null){check(method=="status");return null}
        check(receipt.id==call.id && receipt.status in setOf("queued","dialing","connected","cancel_requested",
            "reported","ended","failed","cancelled","unknown","expired"))
        require(receipt.answered in 0..1 && receipt.consent in 0..1)
        require(listOfNotNull(receipt.summary,receipt.evidence,receipt.reason).all{it.length<=32768})
        val rows=receipt.utterances.orEmpty()
        require(rows.size<=200 && rows.map{it.seq}.distinct().size==rows.size &&
            rows.all{it.seq>0&&it.speaker in setOf("ai","callee")&&it.text.isNotBlank()&&it.text.length<=800&&it.created>0})
        return receipt
    }
}
