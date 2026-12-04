package defpackage

import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/** Original xb5.java and q25 app role 1: one-second tap suppression. */
class xb5(@JvmField val a: ye3) {
    @JvmField val b: lr7 = mutableStateOf<Any?>(false)
    fun a() {
        if (b()) return
        b.value = true
        a.launch {
            delay(1000L)
            b.value = false
        }
    }
    fun b(): Boolean = b.value as Boolean
}
