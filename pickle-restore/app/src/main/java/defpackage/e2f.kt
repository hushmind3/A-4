package defpackage

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import com.google.android.gms.tasks.OnFailureListener
import java.nio.ByteBuffer
import java.security.KeyPairGenerator
import java.security.Provider
import java.util.ArrayList
import okio.ByteString
import okio.ByteString.Companion.decodeHex
import okio.ByteString.Companion.encodeUtf8
import okio.ByteString.Companion.toByteString

/**
 * Original: src/sources/defpackage/e2f.java, apktool/smali/e2f.smali.
 *
 * e2f is an R8 merge of unrelated dispatchers: the okio ByteString companion
 * helpers, the interpreter result/status helpers, the Compose Arrangement
 * singleton (case 13), an ML Kit OnFailureListener, an androidx window-bounds
 * callback, a Firebase component/executor callback, an ImageProxy converter
 * and the attachment reader/continuation. The app-facing members are kept
 * here; library-only callback implementations are not ported (see report).
 */
class e2f(@JvmField val a: Int) : OnFailureListener {

    companion object {
        @JvmField var b: e2f? = null
        @JvmField var f: iz? = null
        @JvmField val c = e2f(1)
        @JvmField val d = e2f(2)
        @JvmField val e = e2f(3)
        @JvmField val g = e2f(4)
        @JvmField val X = e2f(5)
        @JvmField val Y = e2f(6)
        @JvmField val Z = e2f(7)
        @JvmField val y1 = e2f(8)
        @JvmField val z1 = e2f(9)
        @JvmField val A1 = e2f(10)
        @JvmField val B1 = e2f(11)

        // j41 -> okio.ByteString. Odd-length input throws the same
        // IllegalArgumentException("Unexpected hex string: ...") as in3.m.
        @JvmStatic fun l(value: String): ByteString? = value.decodeHex()

        // j41 constructor + utf8 cache -> ByteString.encodeUtf8, which also
        // stores the source string in the utf8 field.
        @JvmStatic fun m(value: String): ByteString = value.encodeUtf8()

        @JvmStatic fun n(value: String): zx5 = zx5(value, null, false)

        // Smali-only synthetic helper (JADX omitted it); original body is n("").
        @JvmStatic fun o(): zx5 = n("")

        @JvmStatic fun q(value: String?): sh5? {
            for (status in sh5.g) {
                if (status.a == value) return status
            }
            return null
        }

        // Arrays.copyOf + ByteString(byte[]) -> ByteString.of(*bytes).
        @JvmStatic fun v(values: ByteArray): ByteString = ByteString.of(*values)

        // j41.d no-op, v5f.c bounds check, g40.v copy -> ByteArray.toByteString.
        @JvmStatic fun w(values: ByteArray): ByteString = values.toByteString()

        @JvmStatic fun x(value: Boolean): zx5 = zx5("", null, value)

        @JvmStatic fun y(map: Map<*, *>): zx5 = zx5("", map, true)
    }

    fun a(): Class<*> = ByteBuffer::class.java

    fun c(): Float = 0.0f

    // jz3 -> Density, ig6 -> LayoutDirection; iwc.f is exactly
    // Arrangement.SpaceBetween's placeSpaceBetween (case 13).
    fun e(screen: Density, count: Int, before: IntArray, kind: LayoutDirection, after: IntArray) {
        with(Arrangement.SpaceBetween) {
            screen.arrange(count, before, kind, after)
        }
    }

    fun g(): Boolean = false

    fun h(name: String, provider: Provider?): Any =
        if (provider == null) KeyPairGenerator.getInstance(name)
        else KeyPairGenerator.getInstance(name, provider)

    fun k(screen: Density, count: Int, before: IntArray, after: IntArray) {
        with(Arrangement.SpaceBetween) {
            screen.arrange(count, before, after)
        }
    }

    // wj7.e is hd5("MobileVisionBase", "", 0); its a(msg) returns msg unchanged.
    override fun onFailure(error: Exception) {
        val tag = "MobileVisionBase"
        if (Log.isLoggable(tag, 6)) {
            Log.e(tag, "Error preloading model resource", error)
        }
    }

    fun p(bytes: ByteArray): Any = ByteBuffer.wrap(bytes)

    fun t(): Any = ArrayList<Any>()

    override fun toString(): String =
        if (a == 13) "Arrangement#SpaceBetween" else super.toString()

    fun d(value: Long): Long = value
}
