package defpackage

/**
 * Direct Kotlin transcription of APK src/sources/defpackage/nfb.java.
 * Original field names, required property keys, order and exceptions preserved.
 */
class nfb(definition: yw2) {
    @JvmField val a: Double
    @JvmField val b: Double
    @JvmField val c: String?
    @JvmField val d: String
    @JvmField val e: Double
    @JvmField val f: Double
    @JvmField val g: Double

    init {
        val attributes = definition.b
        a = attributes.getValue("completion_interval_ms").h()!!
        b = attributes.getValue("haptic_step").h()!!
        val pressed = attributes["pressed_local"] as hy2?
        c = pressed?.i()
        val progress = attributes.getValue("progress_local").i()
        d = progress!!
        e = attributes.getValue("rubber_band").h()!!
        f = attributes.getValue("threshold_ratio").h()!!
        g = attributes.getValue("travel").h()!!
    }
}
