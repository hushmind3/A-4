package defpackage

import android.os.Build
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognitionService

/**
 * Kotlin restoration of the Android system speech callback adapter.
 * Source and branch18 snapshot SHA: aee8226bc751b2543399cec76e276d0eefd2f08f.
 */
class o60(@JvmField val a: RecognitionService.Callback?) : RecognitionListener {
    override fun onBeginningOfSpeech() {
        try {
            a!!.beginningOfSpeech()
        } catch (_: Throwable) {
        }
    }

    override fun onBufferReceived(buffer: ByteArray?) {
        try {
            a!!.bufferReceived(buffer ?: ByteArray(0))
        } catch (_: Throwable) {
        }
    }

    override fun onEndOfSegmentedSession() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                a!!.endOfSegmentedSession()
            } catch (_: Throwable) {
            }
        }
    }

    override fun onEndOfSpeech() {
        try {
            a!!.endOfSpeech()
        } catch (_: Throwable) {
        }
    }

    override fun onError(error: Int) {
        try {
            a!!.error(error)
        } catch (_: Throwable) {
        }
    }

    override fun onLanguageDetection(bundle: Bundle) {
        val result = bundle
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                a!!.languageDetection(result)
            } catch (_: Throwable) {
            }
        }
    }

    override fun onPartialResults(bundle: Bundle?) {
        try {
            a!!.partialResults(bundle ?: Bundle())
        } catch (_: Throwable) {
        }
    }

    override fun onReadyForSpeech(bundle: Bundle?) {
        try {
            a!!.readyForSpeech(bundle ?: Bundle())
        } catch (_: Throwable) {
        }
    }

    override fun onResults(bundle: Bundle?) {
        try {
            a!!.results(bundle ?: Bundle())
        } catch (_: Throwable) {
        }
    }

    override fun onRmsChanged(rmsdB: Float) {
        try {
            a!!.rmsChanged(rmsdB)
        } catch (_: Throwable) {
        }
    }

    override fun onSegmentResults(bundle: Bundle) {
        val result = bundle
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                a!!.segmentResults(result)
            } catch (_: Throwable) {
            }
        }
    }

    override fun onEvent(eventType: Int, params: Bundle?) = Unit
}
