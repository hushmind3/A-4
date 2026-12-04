package defpackage

// Original src/sources/defpackage/pva.java: SocialSearchResult.
data class pva(
    @JvmField val a: String,
    @JvmField val b: qd2?,
    @JvmField val c: String,
    @JvmField val d: String,
    @JvmField val e: String?
) {
    // R8-folded one-argument constructor: (handle, null, "none", "not_found", null).
    constructor(a: String) : this(a, null, "none", "not_found", null)

    override fun toString(): String =
        "SocialSearchResult(handle=$a, user=$b, relationship=$c, characterChat=$d, contactId=$e)"
}
