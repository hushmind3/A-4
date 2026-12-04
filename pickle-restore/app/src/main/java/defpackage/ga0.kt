package defpackage

import android.graphics.Bitmap
import java.util.UUID

/**
 * Original src/sources/defpackage/ga0.java: AttachmentItem.
 *
 * The 12-parameter primary constructor is the original Kotlin data-class
 * contract (defaults for ref/animated/pixel sizes/duration/pasted). R8 had
 * removed the constant-default parameters ref and animated from the synthetic
 * default constructor in the APK; the 11-parameter secondary constructor below
 * reproduces that shipped constructor, which c73 uses for the over-long
 * message file.
 */
data class ga0(
    @JvmField val a: UUID,
    @JvmField val b: ha0,
    @JvmField val c: String,
    @JvmField val d: Bitmap?,
    @JvmField val e: ib0,
    @JvmField val f: String? = null,
    @JvmField val g: String,
    @JvmField val h: Int? = null,
    @JvmField val i: Int? = null,
    @JvmField val j: Boolean = false,
    @JvmField val k: Double? = null,
    @JvmField val l: Boolean = false,
) {
    constructor(
        a: UUID,
        b: ha0,
        c: String,
        d: Bitmap?,
        e: ib0,
        g: String,
        h: Int?,
        i: Int?,
        k: Double?,
        l: Boolean,
        mask: Int,
    ) : this(
        a,
        b,
        c,
        d,
        e,
        null,
        g,
        if (mask and 128 != 0) null else h,
        if (mask and 256 != 0) null else i,
        false,
        if (mask and 1024 != 0) null else k,
        if (mask and 2048 != 0) false else l,
    )

    override fun toString(): String =
        "AttachmentItem(id=$a, kind=$b, fileName=$c, previewImage=$d, status=$e, " +
            "ref=$f, uploadId=$g, pixelWidth=$h, pixelHeight=$i, animated=$j, " +
            "durationSeconds=$k, pasted=$l)"
}
