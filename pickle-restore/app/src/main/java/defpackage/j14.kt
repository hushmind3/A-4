package defpackage

import android.content.Context
import android.media.AudioRecord

// Source: src/sources/defpackage/j14.java
class j14(@JvmField val a: Context) {
    @Volatile @JvmField var b: k11? = null
    @JvmField val c: Any = Any()
    @JvmField var d: AudioRecord? = null
    @JvmField var e: Thread? = null
    @Volatile @JvmField var f: Boolean = false

    fun a() {
        synchronized(c) {
            if (f) {
                f = false
                val record = d
                val thread = e
                d = null
                e = null
                if (record != null) {
                    try {
                        record.stop()
                    } catch (_: IllegalStateException) {
                    }
                }
                thread?.join(500L)
                record?.release()
            }
        }
    }
}
