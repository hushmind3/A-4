package com.dominion.mobile.platform.audio

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

class DeviceRecognitionUnavailable:Exception("기기 음성 인식을 사용할 수 없습니다")

/** Use only Android's explicitly on-device service, never its network recognizer.
 * It may be absent or lack the requested language. No voice model is installed here. */
internal object DeviceRecognition : DeviceRecognitionModule {
    override fun available(context:Context):Boolean=runCatching{
        SpeechRecognizer.isOnDeviceRecognitionAvailable(context)
    }.getOrDefault(false)

    override suspend fun listen(context:Context,language:String,onPartial:(String)->Unit):String=
        recognize(context,language,null,onPartial)

    override suspend fun listenUntil(context:Context,language:String,stop:AtomicBoolean,onPartial:(String)->Unit):String=
        recognize(context,language,stop,onPartial)

    private suspend fun recognize(context:Context,language:String,stop:AtomicBoolean?,onPartial:(String)->Unit):String=
        withContext(Dispatchers.Main.immediate){
            if(!available(context))throw DeviceRecognitionUnavailable()
            val recognizer=try{SpeechRecognizer.createOnDeviceSpeechRecognizer(context)}
                catch(_:Exception){throw DeviceRecognitionUnavailable()}
            AndroidRecognitionSession.listen(recognizer,language,stop,preferOffline=true,onPartial=onPartial)
        }
}

/** Shared partial/final, stop, cancellation and late-callback lifecycle. Provider
 * selection stays outside this runner; no audio or transcript is persisted here. */
internal object AndroidRecognitionSession {
    suspend fun listen(recognizer:SpeechRecognizer,language:String,stop:AtomicBoolean?,preferOffline:Boolean,
        onPartial:(String)->Unit):String=withContext(Dispatchers.Main.immediate){
            val result=CompletableDeferred<String>()
            val active=AtomicBoolean(true)
            var heard=false
            fun first(bundle:Bundle?)=bundle?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                ?.firstOrNull()?.trim().orEmpty()
            try{
                recognizer.setRecognitionListener(object:RecognitionListener{
                    override fun onReadyForSpeech(params:Bundle?){}
                    override fun onBeginningOfSpeech(){if(active.get())heard=true}
                    override fun onRmsChanged(rmsdB:Float){}
                    override fun onBufferReceived(buffer:ByteArray?){}
                    override fun onEndOfSpeech(){}
                    override fun onError(error:Int){
                        if(!active.get()||result.isCompleted)return
                        val failure=when{
                            !heard&&error in setOf(SpeechRecognizer.ERROR_LANGUAGE_NOT_SUPPORTED,
                                SpeechRecognizer.ERROR_LANGUAGE_UNAVAILABLE,SpeechRecognizer.ERROR_CLIENT,
                                SpeechRecognizer.ERROR_SERVER_DISCONNECTED)->DeviceRecognitionUnavailable()
                            error in setOf(SpeechRecognizer.ERROR_NO_MATCH,SpeechRecognizer.ERROR_SPEECH_TIMEOUT)->NoSpeechDetected()
                            else->IllegalStateException("음성 인식 중단 · 다시 말씀해 주세요")
                        }
                        result.completeExceptionally(failure)
                    }
                    override fun onResults(results:Bundle?){
                        if(!active.get()||result.isCompleted)return
                        val text=first(results)
                        if(text.isBlank())result.completeExceptionally(NoSpeechDetected())
                        else result.complete(text.take(5000))
                    }
                    override fun onPartialResults(partialResults:Bundle?){
                        if(!active.get()||result.isCompleted)return
                        val text=first(partialResults)
                        if(text.isNotBlank()){heard=true;onPartial(text.take(5000))}
                    }
                    override fun onEvent(eventType:Int,params:Bundle?){}
                })
                recognizer.startListening(Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply{
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE,if(language=="ko")"ko-KR" else "en-US")
                    putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS,true)
                    putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE,preferOffline)
                    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS,1)
                })
                withTimeoutOrNull(25_000L){
                    if(stop!=null){
                        while(!result.isCompleted&&!stop.get())delay(40)
                        if(!result.isCompleted){
                            recognizer.stopListening()
                            return@withTimeoutOrNull withTimeoutOrNull(3000L){result.await()}
                        }
                    }
                    result.await()
                }?:throw NoSpeechDetected()
            }finally{
                active.set(false)
                recognizer.cancel()
                recognizer.destroy()
                result.cancel()
            }
        }
}
