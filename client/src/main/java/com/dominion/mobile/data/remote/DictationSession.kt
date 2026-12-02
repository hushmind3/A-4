package com.dominion.mobile.data.remote

import java.net.URI
import java.util.UUID

data class DictationStart(val language_hint:String,val native_available:Boolean)
data class DictationConnection(val url:String,val protocol:String="a4-dictation/v1")
data class DictationGrant(val session_id:String,val provider:String,val max_seconds:Int,
    val session_token:String,val sample_rate:Int,val expires_at:Long,val connection:DictationConnection?=null) {
    fun checked():DictationGrant=apply {
        require(UUID.fromString(session_id).toString()==session_id)
        require(provider in setOf("native","deepgram","soniox")&&max_seconds in 1..60&&sample_rate==16000)
        require(session_token.matches(Regex("[A-Za-z0-9_-]{43}")))
        val remaining=expires_at-System.currentTimeMillis()
        require(remaining in 1000..120000)
        if(provider!="native"){
            val origin=URI(CLOUD_ORIGIN)
            val url=URI(requireNotNull(connection).url)
            require(connection.protocol=="a4-dictation/v1"&&url.scheme=="wss"&&url.host==origin.host&&
                url.port in setOf(-1,443)&&url.userInfo==null&&url.rawQuery==null&&url.fragment==null&&
                url.path=="/v1/voice/dictation/stream/"+session_id)
        }else require(connection==null)
    }
    override fun toString()="DictationGrant(provider=$provider, maxSeconds=$max_seconds)"
}
data class DictationFinish(val session_token:String,val stream_seconds:Double,val outcome:String) {
    override fun toString()="DictationFinish(outcome=$outcome, seconds=$stream_seconds)"
}

/** Server grants select a recognition adapter, independently of realtime calls.
 * Credentials stay in this boundary and are never part of character/LLM state. */
interface DictationSessionModule {
    suspend fun begin(language:String,nativeAvailable:Boolean):DictationGrant
    suspend fun finish(grant:DictationGrant,seconds:Double,outcome:String)
}
