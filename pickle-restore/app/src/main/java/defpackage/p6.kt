package defpackage

import okhttp3.OkHttpClient
import okhttp3.Request

/** Original p6.java: continuation frame for the app's authenticated s6.g sender. */
class p6(completion: lc3<*>?) : mc3(completion) {
    @JvmField var a: v6? = null
    @JvmField var b: v6? = null
    @JvmField var c: OkHttpClient? = null
    @JvmField var d: Request? = null
    @JvmField var e: Long = 0L
    @JvmField var f: Any? = null
    @JvmField var g: Int = 0

    override fun invokeSuspend(value: Any?): Any? {
        f = value
        g = g or Int.MIN_VALUE
        return s6.g(0L, null, this, null, null)
    }
}
