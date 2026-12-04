package defpackage

import androidx.compose.animation.core.FiniteAnimationSpec

/**
 * Direct Kotlin transcription of APK src/sources/defpackage/mfb.java.
 * Gesture controller's exact fields and snapshot curve selection.
 * No extra defaults, fallbacks or behavior changes.
 */
class mfb(
    @JvmField val a: ye3,
    @JvmField val b: ye3?,
    @JvmField val c: ci5,
    @JvmField val d: en7?,
    @JvmField val e: nfb?
) {
    @JvmField var f: Boolean = false
    @JvmField var g: Int = 0
    @JvmField var h: wza? = null
    @JvmField val i: String?
    @JvmField val j: FiniteAnimationSpec<Float>?

    init {
        i = d?.d
        val snapback = d?.b?.get("snapback")
        j = if (snapback != null) {
            fm7.a
            fm7.b(snapback, null, 3)
        } else {
            null
        }
    }

    /** Original mfb.a(double,String): scalar override or supplied value. */
    fun a(value: Double, key: String): Double =
        d?.c?.get(key) ?: value
}
