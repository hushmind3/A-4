package defpackage

/** Exact application-used branch of original wle.java c(String).
 * Strips HTML-like markup followed by speech cue brackets, without trimming
 * or changing text that contains neither '<' nor '['.
 */
object VoiceMarkupSanitizer {
    @JvmStatic fun strip(text: String): String =
        if ('<' in text || '[' in text) r32.f.replace(r32.e.replace(text, ""), "") else text
}
