package defpackage

import androidx.compose.runtime.DisposableEffectResult
import androidx.compose.runtime.DisposableEffectScope
import kotlinx.coroutines.cancel

/** APK original c34.java. Preserve the R8-merged callback signatures until the shared coroutine ABI is mapped. */
class c34(@JvmField val a: Int, @JvmField val b: ye3) : (Any?) -> Any? {
    override fun invoke(input: Any?): Any? = when (a) {
        0 -> a3b(input as n24, b)
        else -> {
            (input as DisposableEffectScope).javaClass
            // Original fc case 18 disposes by cancelling the captured scope.
            object : DisposableEffectResult {
                override fun dispose() { b.cancel() }
            }
        }
    }
}
