package defpackage

import android.app.Activity
import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.net.Uri
import androidx.core.content.FileProvider
import androidx.exifinterface.media.ExifInterface
import androidx.media3.common.ParserException
import java.io.ByteArrayInputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

/**
 * Original src/sources/defpackage/pae.java, app-facing part only.
 *
 * Omitted library-owned members:
 * - field `a`: coroutine segment sentinel (bf instance); no active app reference.
 * - `b`: kotlinx.coroutines segment allocation loop (y8a/d43/k40 internals).
 * - `d`/`e`: Compose path hit-test/ellipse helpers (go/ko are merged Compose
 *   graphics internals); no active app reference.
 *
 * The original image decode used the merged ExifInterface port qp4. The
 * installed androidx.exifinterface:exifinterface 1.4.2 class is the same API.
 */
object pae {
    /**
     * pae.a: decode image bytes, downsample to maxSize, and apply the EXIF
     * orientation as a rotation. Original qp4 is ExifInterface.
     */
    @JvmStatic
    @Throws(IOException::class)
    fun a(
        data: ByteArray,
        length: Int,
        options: BitmapFactory.Options?,
        maxSize: Int
    ): Bitmap {
        var opts = options
        if (maxSize != -1) {
            if (opts == null) {
                opts = BitmapFactory.Options()
            }
            opts.inJustDecodeBounds = true
            BitmapFactory.decodeByteArray(data, 0, length, opts)
            opts.inJustDecodeBounds = false
            opts.inSampleSize = 1
            var largest = maxOf(opts.outWidth, opts.outHeight)
            while (largest > maxSize) {
                opts.inSampleSize *= 2
                largest /= 2
            }
        }
        val decoded = BitmapFactory.decodeByteArray(data, 0, length, opts)
        if (opts != null) {
            opts.inSampleSize = 1
        }
        if (decoded == null) {
            throw ParserException.createForMalformedContainer(
                "Could not decode image data",
                IllegalStateException()
            )
        }

        val orientation = ByteArrayInputStream(data).use { input ->
            ExifInterface(input).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1)
        }
        var rotation = 0
        when (orientation) {
            3, 4 -> rotation = 180
            5, 8 -> rotation = 270
            6, 7 -> rotation = 90
        }
        if (rotation == 0) {
            return decoded
        }
        val matrix = Matrix()
        matrix.postRotate(rotation.toFloat())
        return Bitmap.createBitmap(
            decoded,
            0,
            0,
            decoded.width,
            decoded.height,
            matrix,
            false
        )
    }

    /** pae.c: write a PNG into cache/attachment-capture and expose it via FileProvider. */
    @JvmStatic
    fun c(context: Context, bitmap: Bitmap, name: String): Uri? {
        val directory = File(context.cacheDir, "attachment-capture")
        if (!(directory.isDirectory || directory.mkdirs())) {
            return null
        }
        val file = File(directory, name)
        val compressed = try {
            FileOutputStream(file).use { output ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, output)
            }
        } catch (_: Throwable) {
            false
        }
        if (!compressed) {
            return null
        }
        return try {
            FileProvider.getUriForFile(
                context,
                context.packageName + ".attachment-capture",
                file
            )
        } catch (_: Throwable) {
            null
        }
    }

    /** pae.f: start an explicit-package intent, returning false on any failure. */
    @JvmStatic
    fun f(context: Context, intent: Intent, targetPackage: String?): Boolean {
        intent.setPackage(targetPackage)
        if (context !is Activity) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        if (context.packageManager.resolveActivity(
                intent,
                PackageManager.MATCH_DEFAULT_ONLY
            ) == null
        ) {
            return false
        }
        return try {
            context.startActivity(intent)
            true
        } catch (_: Throwable) {
            false
        }
    }

    /** pae.g: share text/image through a chooser. */
    @JvmStatic
    fun g(context: Context, text: String, uri: Uri?): Boolean {
        val chooser = Intent.createChooser(h(uri, text), null)
        if (context !is Activity) {
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            context.startActivity(chooser)
            true
        } catch (_: Throwable) {
            false
        }
    }

    /** pae.h: ACTION_SEND intent for plain text or a PNG attachment. */
    @JvmStatic
    fun h(uri: Uri?, text: String): Intent {
        val intent = Intent(Intent.ACTION_SEND)
        intent.putExtra(Intent.EXTRA_TEXT, text)
        if (uri == null) {
            intent.type = "text/plain"
            return intent
        }
        intent.type = "image/png"
        intent.putExtra(Intent.EXTRA_STREAM, uri)
        intent.clipData = ClipData.newRawUri(null, uri)
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        return intent
    }

    /** pae.i: share through the package-targeted start path. */
    @JvmStatic
    fun i(
        context: Context,
        text: String,
        uri: Uri?,
        targetPackage: String
    ): Boolean = f(context, h(uri, text), targetPackage)
}
