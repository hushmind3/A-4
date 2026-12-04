package defpackage

// Original src/sources/defpackage/esa.java: SocialContactCandidate.
// R8 reordered the primary constructor to (id, name, hasPhoto, initial, phone);
// the secondary constructor keeps that Java-visible signature while the
// properties stay in source order.
data class esa(
    @JvmField val a: String,
    @JvmField val b: String,
    @JvmField val c: String,
    @JvmField val d: String,
    @JvmField val e: Boolean
) {
    constructor(id: String, name: String, hasPhoto: Boolean, initial: String, phone: String) :
        this(id, name, initial, phone, hasPhoto)

    override fun toString(): String =
        "SocialContactCandidate(id=$a, name=$b, initial=$c, phone=$d, hasPhoto=$e)"
}
