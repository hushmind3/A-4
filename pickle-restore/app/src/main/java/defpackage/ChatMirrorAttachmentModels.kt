package defpackage

/** Original d72.java: chat mirror answer overlay, with original nullable option fields. */
data class d72(
    @JvmField val a: String,
    @JvmField val b: String,
    @JvmField val c: String?,
    @JvmField val d: List<String>?
) {
    override fun toString() = "ChatMirrorCardAnswerOverlay(id=$a, state=$b, optionId=$c, optionIds=$d)"
}

/** Original s22.java: Markdown inline attachment token. */
data class s22(
    @JvmField val a: String,
    @JvmField val b: String,
    @JvmField val c: Boolean
) {
    companion object {
        @JvmField val d: Regex = Regex("^[A-Za-z][A-Za-z0-9+.\\-]*!?:")
    }

    /** Original s22.a: explicit label wins, otherwise path basename. */
    fun a(): String = if (a.isNotEmpty()) a else b.substringAfterLast('/')

    override fun toString() = "ChatMarkdownAttachment(label=$a, path=$b, image=$c)"
}

/** Original sd2.java: ChatQuoteSource, including the synthetic mask constructor. */
data class sd2(
    @JvmField val a: String,
    @JvmField val b: String?,
    @JvmField val c: String?
) {
    constructor(value: String, mask: Int) :
        this(value, if (mask and 2 != 0) null else "card", null)

    override fun toString() = "ChatQuoteSource(text=$a, kind=$b, path=$c)"
}
