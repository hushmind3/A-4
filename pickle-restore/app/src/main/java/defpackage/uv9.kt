package defpackage

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job

class uv9(@JvmField val a: CoroutineScope) {
    @JvmField var b: Job? = null
    @JvmField var c: (() -> Unit)? = null
    @JvmField var d: (() -> Job?)? = null
    @JvmField var e = false
    @JvmField var f = false
    fun a() { f = true; b?.cancel(); c?.invoke() }
}
