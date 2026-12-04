package defpackage

import android.media.MediaPlayer
import kotlinx.coroutines.CancellableContinuation
import kotlin.coroutines.resume

// Source: src/sources/defpackage/iac.java
class iac(@JvmField val a: CancellableContinuation<Boolean>) : MediaPlayer.OnErrorListener {
    override fun onError(mediaPlayer: MediaPlayer?, what: Int, extra: Int): Boolean {
        if (a.isActive) {
            a.resume(false)
        }
        return true
    }
}
