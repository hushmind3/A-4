package com.dominion.mobile.platform.audio

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.speech.RecognitionService
import android.speech.SpeechRecognizer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicBoolean

/** Matches the recovered native recognition-service selection boundary: prefer
 * the installed Google recognizer, otherwise the user's enabled system service.
 * No Google Cloud API key, external recognizer activity or local model install. */
internal object SystemDictationRecognition : DictationRecognitionModule {
    private fun google(context:Context):ComponentName? = runCatching {
        context.packageManager.queryIntentServices(Intent(RecognitionService.SERVICE_INTERFACE)
            .setPackage("com.google.android.googlequicksearchbox"),0)
            .mapNotNull { it.serviceInfo }.firstOrNull {
                it.enabled && it.exported && it.permission=="android.permission.BIND_SPEECH_RECOGNITION_SERVICE"
            }?.let { ComponentName(it.packageName,it.name) }
    }.getOrNull()

    override fun available(context:Context):Boolean = runCatching {
        google(context)!=null || SpeechRecognizer.isRecognitionAvailable(context)
    }.getOrDefault(false)

    override suspend fun listenUntil(context:Context,language:String,stop:AtomicBoolean,onPartial:(String)->Unit):String =
        withContext(Dispatchers.Main.immediate) {
            if(!available(context))throw DeviceRecognitionUnavailable()
            val recognizer=try {
                google(context)?.let { SpeechRecognizer.createSpeechRecognizer(context,it) }
                    ?: SpeechRecognizer.createSpeechRecognizer(context)
            } catch(_:Exception){throw DeviceRecognitionUnavailable()}
            AndroidRecognitionSession.listen(recognizer,language,stop,preferOffline=false,onPartial=onPartial)
        }
}
