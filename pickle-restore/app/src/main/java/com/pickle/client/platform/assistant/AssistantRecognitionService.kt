package com.pickle.client.platform.assistant

import android.R
import android.content.AttributionSource
import android.content.ComponentName
import android.content.Context
import android.content.ContextParams
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.content.res.XmlResourceParser
import android.os.Build
import android.speech.ModelDownloadListener
import android.speech.RecognitionService
import android.speech.SpeechRecognizer
import android.util.Xml
import defpackage.o60
import defpackage.p60
import org.xmlpull.v1.XmlPullParser

/**
 * Restores the system speech-recognition proxy owned by the Pickle client.
 * Uses the Android recognition provider, not a replacement recognition engine.
 */
class AssistantRecognitionService : RecognitionService() {
    @JvmField var a: SpeechRecognizer? = null
    @JvmField val b: LinkedHashMap<AttributionSource, SpeechRecognizer> = LinkedHashMap()

    fun a(context: Context): SpeechRecognizer? {
        val services = packageManager.queryIntentServices(
            Intent("android.speech.RecognitionService"),
            PackageManager.GET_META_DATA
        ).map { it.serviceInfo }
        val eligible = ArrayList<ServiceInfo>()
        for (service in services) {
            if (service.packageName == packageName || !service.exported) continue
            val parser: XmlResourceParser? =
                service.loadXmlMetaData(packageManager, "android.speech")
            var selectable = true
            if (parser != null) {
                try {
                    while (parser.eventType != XmlPullParser.START_TAG &&
                        parser.eventType != XmlPullParser.END_DOCUMENT
                    ) {
                        parser.next()
                    }
                    if (parser.name != "recognition-service") {
                        selectable = false
                    } else if (Build.VERSION.SDK_INT >= 31) {
                        val attrs = packageManager
                            .getResourcesForApplication(service.applicationInfo)
                            .obtainAttributes(
                                Xml.asAttributeSet(parser),
                                intArrayOf(R.attr.selectableAsDefault)
                            )
                        try {
                            selectable = attrs.getBoolean(0, true)
                        } finally {
                            attrs.recycle()
                        }
                    }
                } finally {
                    parser.close()
                }
            }
            if (selectable) eligible.add(service)
        }
        val selected = eligible.firstOrNull {
            it.packageName == "com.google.android.googlequicksearchbox"
        } ?: eligible.firstOrNull() ?: return null
        return SpeechRecognizer.createSpeechRecognizer(
            context, ComponentName(selected.packageName, selected.name)
        )
    }

    fun b(attributionSource: AttributionSource): SpeechRecognizer? {
        b[attributionSource]?.let { return it }
        val context = createContext(
            ContextParams.Builder().setNextAttributionSource(attributionSource).build()
        )
        return a(context)?.also { b[attributionSource] = it }
    }

    override fun onCancel(callback: Callback) {
        a?.cancel()
        a?.destroy()
        a = null
    }

    override fun onCheckRecognitionSupport(
        intent: Intent,
        attributionSource: AttributionSource,
        supportCallback: SupportCallback
    ) {
        val recognizer = b(attributionSource)
        if (recognizer == null) {
            supportCallback.onError(5)
        } else {
            recognizer.checkRecognitionSupport(intent, mainExecutor, p60(supportCallback))
        }
    }

    override fun onDestroy() {
        a?.destroy()
        a = null
        b.values.forEach { it.destroy() }
        b.clear()
        super.onDestroy()
    }

    override fun onStartListening(intent: Intent, callback: Callback) {
        a?.destroy()
        a = null
        val context = if (Build.VERSION.SDK_INT >= 31) {
            createContext(
                ContextParams.Builder()
                    .setNextAttributionSource(callback.callingAttributionSource)
                    .build()
            )
        } else {
            this
        }
        val recognizer = a(context)
        if (recognizer == null) {
            try {
                callback.error(5)
            } catch (_: Throwable) {
                // The original callback path also ignores failures delivering error 5.
            }
        } else {
            a = recognizer
            recognizer.setRecognitionListener(o60(callback))
            recognizer.startListening(intent)
        }
    }

    override fun onStopListening(callback: Callback) {
        a?.stopListening()
    }

    override fun onTriggerModelDownload(
        intent: Intent,
        attributionSource: AttributionSource,
        listener: ModelDownloadListener
    ) {
        val recognizer = b(attributionSource)
        if (recognizer == null) listener.onError(5)
        else recognizer.triggerModelDownload(intent, mainExecutor, listener)
    }

    override fun onTriggerModelDownload(intent: Intent, attributionSource: AttributionSource) {
        b(attributionSource)?.triggerModelDownload(intent)
    }
}
