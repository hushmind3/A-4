package defpackage

import android.os.Bundle
import android.speech.RecognitionListener

/**
 * Kotlin restoration of the native dictation RecognitionListener adapter.
 * Source and branch18 snapshot SHA: de790c21eba8108a8052273c3d1f6240cd60ea5d.
 */
class r04(@JvmField val a: Int, @JvmField val b: c81?) : RecognitionListener {
    override fun onError(error: Int) {
        b!!.e(a, null, false, true)
    }

    override fun onPartialResults(bundle: Bundle?) {
        val results = bundle?.getStringArrayList("results_recognition") ?: return
        val text = results.firstOrNull() ?: return
        b!!.e(a, text, false, false)
    }

    override fun onReadyForSpeech(bundle: Bundle?) {
        val controller = b!!
        if (a != controller.a) return
        val callback = controller.h as y14? ?: return
        callback.invoke()
    }

    override fun onResults(bundle: Bundle?) {
        val results = bundle?.getStringArrayList("results_recognition")
        val text = results?.firstOrNull()
        b!!.e(a, text, true, true)
    }

    override fun onRmsChanged(rmsdB: Float) {
        val controller = b!!
        if (a != controller.a) return
        val callback = controller.g as x14? ?: return
        callback.invoke(java.lang.Float.valueOf(rmsdB))
    }

    override fun onBeginningOfSpeech() = Unit

    override fun onEndOfSpeech() = Unit

    override fun onBufferReceived(buffer: ByteArray?) = Unit

    override fun onEvent(eventType: Int, params: Bundle?) = Unit
}
