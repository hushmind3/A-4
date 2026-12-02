package com.dominion.mobile.platform.audio

import android.content.Context
import com.dominion.mobile.data.remote.DictationSessionModule
import com.dominion.mobile.data.remote.DictationGrant
import kotlinx.coroutines.*
import java.util.concurrent.atomic.AtomicBoolean

interface DictationInputModule {
    suspend fun listen(context:Context,language:String,stop:AtomicBoolean,isCurrent:()->Boolean,
        onCapturing:(Boolean)->Unit,onPartial:(String)->Unit):String
}

/** One operation owns negotiation, recognition, final text and outcome reporting.
 * Provider fallback is allowed only before the first adapter consumes speech. */
internal class SessionDictationInput(private val sessions:DictationSessionModule,
    private val native:DictationRecognitionModule,
    private val streaming:StreamingDictationModule=CloudStreamingDictation) : DictationInputModule {
    override suspend fun listen(context:Context,language:String,stop:AtomicBoolean,isCurrent:()->Boolean,
        onCapturing:(Boolean)->Unit,onPartial:(String)->Unit):String {
        require(language in setOf("ko","en"))
        check(isCurrent())
        var nativeAvailable=native.available(context)
        repeat(2){
            val grant=withTimeout(6000){sessions.begin(language,nativeAvailable).checked()}
            var outcome="failed"
            var capturedMs=0L
            var beganAt:Long?=null
            suspend fun capturing(value:Boolean)=withContext(Dispatchers.Main.immediate){
                if(value)beganAt=android.os.SystemClock.elapsedRealtime()
                else beganAt?.let{start->capturedMs+=android.os.SystemClock.elapsedRealtime()-start;beganAt=null}
                onCapturing(value)
            }
            try{
                check(isCurrent()&&!stop.get())
                val result=withTimeout((grant.max_seconds+12)*1000L){
                    if(grant.provider=="native"){
                        if(!nativeAvailable)throw DeviceRecognitionUnavailable()
                        capturing(true)
                        native.listenUntil(context,language,stop){if(isCurrent())onPartial(it)}
                    }else streaming.listen(context,grant,stop,isCurrent,{capturing(it)}){
                        if(isCurrent())onPartial(it)
                    }
                }.trim()
                check(isCurrent())
                if(result.isEmpty())throw NoSpeechDetected()
                outcome="completed"
                return result
            }catch(unavailable:DeviceRecognitionUnavailable){
                // The native adapter promises no speech has been consumed.
                if(grant.provider!="native"||!nativeAvailable||stop.get())throw unavailable
                nativeAvailable=false
            }catch(empty:NoSpeechDetected){outcome="no_speech";throw empty}
            catch(cancelled:CancellationException){outcome="cancelled";throw cancelled}
            finally{
                withContext(NonCancellable){
                    capturing(false)
                    withTimeoutOrNull(3000){
                        try{sessions.finish(grant,(capturedMs/1000.0).coerceAtMost(grant.max_seconds.toDouble()),outcome)}
                        catch(cancelled:CancellationException){throw cancelled}
                        catch(_:Exception){/* Reporting never replaces the actual recognition result. */}
                    }
                }
            }
        }
        error("음성 인식 세션을 시작하지 못했습니다.")
    }
}

interface StreamingDictationModule {
    suspend fun listen(context:Context,grant:DictationGrant,stop:AtomicBoolean,isCurrent:()->Boolean,
        onCapturing:suspend (Boolean)->Unit,onPartial:(String)->Unit):String
}
