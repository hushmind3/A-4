package defpackage

// Original src/sources/defpackage/msa.java: SocialContactsResult.
// R8 reordered the primary constructor to (contactsCount, matches, candidates);
// the secondary constructor keeps that Java-visible signature while the
// properties stay in source order.
data class msa(
    @JvmField val a: List<jsa>,
    @JvmField val b: List<esa>,
    @JvmField val c: Int
) {
    constructor(contactsCount: Int, matches: List<jsa>, candidates: List<esa>) :
        this(matches, candidates, contactsCount)

    override fun toString(): String =
        "SocialContactsResult(matches=$a, candidates=$b, contactsCount=$c)"
}
