package defpackage

/**
 * Original dt1.java: inline attachment column value and quote projection.
 * The constructors, first-available selection and label priority follow the
 * 5-field original source (not an alternate rendering model).
 */
data class dt1(
    @JvmField val a: String,
    @JvmField val b: List<pa2>,
    @JvmField val c: List<pa2>,
    @JvmField val d: List<da2>,
    @JvmField val e: List<s22>
) {
    constructor(
        id: String, photos: List<pa2>, files: List<pa2>,
        pages: List<da2>?, mask: Int
    ) : this(id, photos, files,
        if (mask and 8 != 0) emptyList() else requireNotNull(pages),
        emptyList())

    fun a(): String {
        if (b.isNotEmpty()) return w16.G1.a()!!
        if (c.isNotEmpty()) return w16.A1.a()!!
        if (d.isNotEmpty()) return w16.F1.a()!!
        val last = e.firstOrNull()
        return if (last == null || last.c) w16.G1.a()!! else w16.A1.a()!!
    }

    fun b(): sd2 {
        val photo = b.firstOrNull()
        if (photo != null) return sd2(w16.G1.a()!!, "photo", photo.a)
        val file = c.firstOrNull()
        if (file != null) return sd2(file.c(), "file", file.a)
        val page = d.firstOrNull()
        return if (page != null) sd2(page.a(), "page", page.a)
            else sd2(a(), 6)
    }

    override fun toString() =
        "ChatAttachmentColumn(id=$a, photos=$b, files=$c, pages=$d, unavailable=$e)"
}

/** Original uy1.java: inline attachments as a numbered chat feed part. */
data class uy1(
    @JvmField val a: Int, @JvmField val b: String, @JvmField val c: dt1
) : zy1 {
    override fun toString() = "InlineAttachments(part=$a, source=$b, column=$c)"
}
