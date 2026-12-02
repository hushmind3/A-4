package com.dominion.mobile.platform.audio

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import androidx.core.content.ContextCompat
import com.dominion.mobile.data.SpeechEndpoint
import com.dominion.mobile.data.remote.DictationGrant
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import okhttp3.*
import okio.ByteString.Companion.toByteString
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger

/** PCM stays in a bounded memory buffer until this dictation operation closes.
 * Reconnect replays only audio after confirmed coverage, without recapturing.
 * The proxy grant cannot authorize calls, inference or another account. */
internal object CloudStreamingDictation : StreamingDictationModule {
    private val client=OkHttpClient.Builder().followRedirects(false).followSslRedirects(false)
        .retryOnConnectionFailure(false).connectTimeout(6,TimeUnit.SECONDS).readTimeout(0,TimeUnit.SECONDS).build()
    private sealed interface Event {
        data object Open:Event
        data class Message(val value:JsonObject):Event
        data object Lost:Event
    }
    private class Reconnect:Exception()
    private fun json(type:String)=JsonObject().apply{addProperty("type",type)}

    @SuppressLint("MissingPermission")
    override suspend fun listen(context:Context,grant:DictationGrant,stop:AtomicBoolean,isCurrent:()->Boolean,
        onCapturing:suspend (Boolean)->Unit,onPartial:(String)->Unit):String=coroutineScope {
        grant.checked()
        check(grant.provider!="native")
        require(ContextCompat.checkSelfPermission(context,Manifest.permission.RECORD_AUDIO)==PackageManager.PERMISSION_GRANTED)
        val maxSamples=grant.sample_rate*grant.max_seconds
        val pcm=ByteArray(maxSamples*2)
        val captured=AtomicInteger()
        val ended=AtomicBoolean(false)
        var capture:Job?=null
        var confirmed=0
        val finalText=StringBuilder()
        var provisional=""
        var exactJoin=false
        val delays=listOf(500L,1000L,2000L,4000L,8000L)
        suspend fun show()=withContext(Dispatchers.Main.immediate){
            if(isCurrent())onPartial((if(exactJoin)finalText.toString()+provisional else
                listOf(finalText.toString(),provisional).filter{it.isNotBlank()}.joinToString(" ")).take(5000))
        }
        fun startCapture(){
            if(capture!=null)return
            capture=launch(Dispatchers.IO){
                check(EngineVoiceAudio.acquireMicrophone()){"Microphone already in use"}
                var recorder:AudioRecord?=null
                try{
                    val minimum=AudioRecord.getMinBufferSize(grant.sample_rate,AudioFormat.CHANNEL_IN_MONO,AudioFormat.ENCODING_PCM_16BIT)
                    check(minimum>0)
                    val device=AudioRecord(MediaRecorder.AudioSource.VOICE_RECOGNITION,grant.sample_rate,
                        AudioFormat.CHANNEL_IN_MONO,AudioFormat.ENCODING_PCM_16BIT,maxOf(minimum*2,6400))
                    recorder=device
                    check(device.state==AudioRecord.STATE_INITIALIZED)
                    device.startRecording();check(device.recordingState==AudioRecord.RECORDSTATE_RECORDING)
                    onCapturing(true)
                    val chunk=ShortArray(320)
                    val endpoint=SpeechEndpoint(grant.sample_rate)
                    while(isActive&&!stop.get()&&captured.get()<maxSamples){
                        check(isCurrent())
                        val count=device.read(chunk,0,minOf(chunk.size,maxSamples-captured.get()),AudioRecord.READ_NON_BLOCKING)
                        check(count>=0){"Microphone read failed"}
                        if(count==0){delay(10);continue}
                        val offset=captured.get()
                        for(i in 0 until count){val sample=chunk[i].toInt();pcm[(offset+i)*2]=sample.toByte();pcm[(offset+i)*2+1]=(sample shr 8).toByte()}
                        captured.set(offset+count)
                        endpoint.accept(chunk,0,count)
                        if(endpoint.finished||endpoint.noSpeechTimeout)break
                    }
                }finally{
                    runCatching{recorder?.stop()};recorder?.release()
                    ended.set(true);EngineVoiceAudio.releaseMicrophone()
                    withContext(NonCancellable){onCapturing(false)}
                }
            }
        }
        try{
            for(attempt in 0..delays.size){
                currentCoroutineContext().ensureActive();check(isCurrent())
                check(System.currentTimeMillis()<grant.expires_at){"Dictation session expired"}
                val events=Channel<Event>(64)
                val request=Request.Builder().url(requireNotNull(grant.connection).url)
                    .header("Authorization","Bearer dict_"+grant.session_token).build()
                val socket=client.newWebSocket(request,object:WebSocketListener(){
                    private fun offer(value:Event,webSocket:WebSocket){if(events.trySend(value).isFailure)webSocket.cancel()}
                    override fun onOpen(webSocket:WebSocket,response:Response)=offer(Event.Open,webSocket)
                    override fun onMessage(webSocket:WebSocket,text:String){
                        if(text.length>24000){webSocket.cancel();offer(Event.Lost,webSocket);return}
                        try{offer(Event.Message(JsonParser.parseString(text).asJsonObject),webSocket)}
                        catch(_:Exception){webSocket.cancel();offer(Event.Lost,webSocket)}
                    }
                    override fun onClosing(webSocket:WebSocket,code:Int,reason:String){webSocket.close(code,null);offer(Event.Lost,webSocket)}
                    override fun onFailure(webSocket:WebSocket,t:Throwable,response:Response?){response?.close();offer(Event.Lost,webSocket)}
                })
                try{
                    withTimeout(6000){
                        if(events.receive()!=Event.Open)throw Reconnect()
                        check(socket.send(json("start").apply{addProperty("offset_samples",confirmed)}.toString()))
                        val ready=events.receive()
                        if(ready is Event.Message&&ready.value.get("type")?.asString=="error"&&ready.value.get("retryable")?.asBoolean!=true)
                            error("음성 인식 세션을 시작하지 못했습니다.")
                        if(ready !is Event.Message||ready.value.get("type")?.asString!="ready")throw Reconnect()
                    }
                    startCapture()
                    var sent=confirmed
                    var finishAt:Long?=null
                    var lastEvent=android.os.SystemClock.elapsedRealtime()
                    var keepAlive=lastEvent
                    while(true){
                        currentCoroutineContext().ensureActive();check(isCurrent())
                        val now=android.os.SystemClock.elapsedRealtime()
                        while(sent<captured.get()&&socket.queueSize()<64000){
                            val next=minOf(captured.get(),sent+800)
                            check(socket.send(pcm.copyOfRange(sent*2,next*2).toByteString()))
                            sent=next
                        }
                        if(ended.get()&&sent==captured.get()&&finishAt==null){
                            check(socket.send(json("finish").toString()));finishAt=now
                        }
                        if(now-keepAlive>=3000){check(socket.send(json("keepalive").toString()));keepAlive=now}
                        val event=withTimeoutOrNull(30){events.receive()}
                        if(event==Event.Lost)throw Reconnect()
                        if(event is Event.Message){
                            val value=event.value
                            if(value.get("type")?.asString!="alive")lastEvent=now
                            when(value.get("type")?.asString){
                                "transcript"->{
                                    val text=value.get("text")?.asString.orEmpty().take(5000)
                                    exactJoin=value.get("join")?.asString=="exact"
                                    val end=value.get("end_sample")?.asInt?:throw Reconnect()
                                    check(end in 0..sent)
                                    if(value.get("is_final")?.asBoolean==true){
                                        if(end>confirmed||exactJoin&&end==confirmed){
                                            if(text.isNotBlank()){
                                                if(!exactJoin&&finalText.isNotEmpty())finalText.append(' ')
                                                finalText.append(if(exactJoin)text else text.trim())
                                            }
                                            confirmed=end;provisional=""
                                            check(finalText.length<=5000)
                                        }
                                    }else if(end>=confirmed)provisional=text
                                    show()
                                }
                                "finished"->{
                                    check(provisional.isBlank()){"Recognition ended before final text"}
                                    val result=finalText.toString().trim()
                                    if(result.isBlank())throw NoSpeechDetected()
                                    return@coroutineScope result
                                }
                                "error"->if(value.get("retryable")?.asBoolean==true)throw Reconnect()else error("음성 인식 서비스가 이번 세션을 종료했습니다.")
                            }
                        }
                        if(finishAt?.let{now-it>6000}==true||finishAt==null&&now-lastEvent>10000)throw Reconnect()
                    }
                }catch(timeout:TimeoutCancellationException){if(!currentCoroutineContext().isActive)throw timeout}
                catch(reconnect:Reconnect){/* Keep captured PCM and confirmed text for the same grant. */}
                finally{socket.cancel();events.close()}
                if(attempt==delays.size)error("음성 인식 연결을 복구하지 못했습니다.")
                provisional="";show();delay(delays[attempt])
            }
            error("음성 인식 연결을 복구하지 못했습니다.")
        }finally{
            withContext(NonCancellable){capture?.cancelAndJoin();pcm.fill(0)}
        }
    }
}
