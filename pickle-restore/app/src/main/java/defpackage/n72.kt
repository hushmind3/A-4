package defpackage

/** Original src/sources/defpackage/n72.java, verified against n72.smali. */
class n72(
    @JvmField val a: String?,
    @JvmField val b: String?,
    @JvmField val c: String?,
    @JvmField val d: Double,
    @JvmField val e: String?,
    @JvmField val f: List<*>?,
    @JvmField val g: List<*>?,
    @JvmField val h: gf2?,
    @JvmField val i: tl2?,
    @JvmField val j: Map<*, *>?
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is n72) return false
        return a!!.equals(other.a) &&
            b!!.equals(other.b) &&
            c == other.c &&
            java.lang.Double.compare(d, other.d) == 0 &&
            e!!.equals(other.e) &&
            f!!.equals(other.f) &&
            g!!.equals(other.g) &&
            h == other.h &&
            i == other.i &&
            j!!.equals(other.j)
    }

    override fun hashCode(): Int {
        var value = a!!.hashCode()
        value = value * 31 + b!!.hashCode()
        value = value * 31 + (c?.hashCode() ?: 0)
        value = value * 31 + java.lang.Double.hashCode(d)
        value = value * 31 + e!!.hashCode()
        value = value * 31 + f!!.hashCode()
        value = value * 31 + g!!.hashCode()
        value = value * 31 + (h?.hashCode() ?: 0)
        value = value * 31 + (i?.hashCode() ?: 0)
        return value * 31 + j!!.hashCode()
    }

    override fun toString(): String =
        "ChatMirrorSendRow(id=$a, sendState=$b, sendError=$c, at=$d, text=$e, " +
            "attachments=$f, files=$g, replyTo=$h, context=$i, outbox=$j)"
}
