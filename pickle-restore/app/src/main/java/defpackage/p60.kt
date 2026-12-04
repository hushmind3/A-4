package defpackage

import android.speech.RecognitionService
import android.speech.RecognitionSupport
import android.speech.RecognitionSupportCallback

/**
 * Kotlin restoration of the Android speech support callback adapter.
 * Source and branch18 snapshot SHA: dc1dca1489bcd4a84659c5b830f2b5826b8ac829.
 */
class p60(@JvmField val a: RecognitionService.SupportCallback?) : RecognitionSupportCallback {
    override fun onError(error: Int) {
        a!!.onError(error)
    }

    override fun onSupportResult(support: RecognitionSupport) {
        a!!.onSupportResult(support)
    }
}
