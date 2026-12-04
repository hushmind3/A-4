package defpackage

import android.media.MediaPlayer
import kotlinx.coroutines.CancellableContinuation
import kotlin.coroutines.resume

// Source: src/sources/defpackage/hac.java
class hac(@JvmField val a: CancellableContinuation<Boolean>) : MediaPlayer.OnPreparedListener {
    override fun onPrepared(mediaPlayer: MediaPlayer?) {
        if (a.isActive) {
            a.resume(true)
        }
    }
}
