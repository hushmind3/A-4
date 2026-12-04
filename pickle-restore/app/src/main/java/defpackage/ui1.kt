package defpackage

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import kotlin.math.min

/**
 * Original: src/sources/defpackage/ui1.java (classes.dex) and
 * apktool/smali/ui1.smali.
 *
 * R8 merged app image helpers with androidx.compose.ui.focus internals and
 * vector-drawable attribute arrays. The Compose members are library code and
 * are not restored here:
 *   int[] a/b/c/d          -> android.R attr arrays used by vector parsing
 *   b(a25, boolean)        -> FocusTargetNode focus move
 *   i/j/k/l(a25, int)      -> focus traversal/enter/exit helpers
 *   implements t81         -> Compose marker interface
 *
 * App-owned portrait/image helpers restored 1:1:
 *   a : strip query/fragment from an absolute Uri, keep the raw string on failure
 *   d : decode + downsample + scale a cached portrait byte array
 *   f : read bitmap bounds without allocating pixels
 *   g : http(s) check used by avatar/image loaders
 *   h : pick the next bucket from oa9.n (144/216/324/486/729)
 */
object ui1 {

    @JvmStatic
    fun a(str: String): String {
        val uri: Uri? = try {
            Uri.parse(str)
        } catch (th: Throwable) {
            null
        }
        if (uri == null || uri.scheme == null) return str
        return uri.buildUpon().clearQuery().fragment(null).build().toString()
    }

    @JvmStatic
    fun d(bytes: ByteArray, maxDimension: Int): Bitmap? {
        val bounds = f(bytes) ?: return null
        val options = BitmapFactory.Options()
        if (maxDimension > 0) {
            var sampleSize = 1
            while (true) {
                val nextSampleSize = sampleSize * 2
                val minSide = min(
                    (bounds.a as Number).toInt(),
                    (bounds.b as Number).toInt(),
                )
                if (minSide / nextSampleSize < maxDimension) break
                sampleSize = nextSampleSize
            }
            options.inSampleSize = sampleSize
        }
        val decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options) ?: return null
        if (maxDimension == 0) return decoded
        val minSide = min(decoded.width, decoded.height)
        if (minSide <= maxDimension) return decoded
        val scale = maxDimension.toDouble() / minSide.toDouble()
        val scaled = Bitmap.createScaledBitmap(
            decoded,
            Math.max(1, Math.round(decoded.width * scale).toInt()),
            Math.max(1, Math.round(decoded.height * scale).toInt()),
            true,
        )
        if (scaled !== decoded) {
            decoded.recycle()
        }
        return scaled
    }

    @JvmStatic
    fun f(bytes: ByteArray): vb8? {
        val options = BitmapFactory.Options()
        options.inJustDecodeBounds = true
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
        val width = options.outWidth
        if (width <= 0 || options.outHeight <= 0) return null
        return vb8(width, options.outHeight)
    }

    @JvmStatic
    fun g(str: String): Boolean =
        str.startsWith("https://") || str.startsWith("http://")

    @JvmStatic
    fun h(d: Double?): Int {
        if (d == null || d <= 0.0) return 0
        val iterator = oa9.n.iterator()
        var next: Int? = null
        while (true) {
            if (!iterator.hasNext()) {
                next = null
                break
            }
            next = iterator.next()
            if (next >= d - 0.5) break
        }
        return next ?: 0
    }
}
