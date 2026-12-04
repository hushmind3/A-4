package defpackage

import android.graphics.Bitmap

// Direct transcription of src/sources/defpackage/mv8.java.
class mv8(@JvmField val a: Boolean, @JvmField val b: Bitmap?, @JvmField val c: Boolean) {
    constructor() : this(false, null, false)

    companion object {
        @JvmStatic fun a(value: mv8, bitmap: Bitmap?, mask: Int): mv8 =
            mv8(value.a, if (mask and 2 != 0) value.b else bitmap,
                if (mask and 4 != 0) value.c else true)
    }

    override fun equals(other: Any?): Boolean =
        this === other || other is mv8 && a == other.a && b == other.b && c == other.c
    override fun hashCode(): Int =
        java.lang.Boolean.hashCode(c) + (java.lang.Boolean.hashCode(a) * 31 + (b?.hashCode() ?: 0)) * 31
    override fun toString(): String = "State(cropPresented=$a, cropSource=$b, uploading=$c)"
}
