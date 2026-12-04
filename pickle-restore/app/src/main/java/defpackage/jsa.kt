package defpackage

// Original src/sources/defpackage/jsa.java: SocialContactMatchEntry.
data class jsa(
    @JvmField val a: qd2,
    @JvmField val b: String,
    @JvmField val c: String
) {
    override fun toString(): String =
        "SocialContactMatchEntry(profile=$a, relationship=$b, contactName=$c)"
}
