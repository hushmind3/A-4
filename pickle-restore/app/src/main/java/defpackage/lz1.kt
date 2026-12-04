package defpackage

import java.util.ArrayList

/**
 * Assistant SSE event decoded before transient UI display and database persistence.
 */
public final class lz1 : rz1 {
    @JvmField
    public val a: Int?

    @JvmField
    public val b: String?

    @JvmField
    public val c: String?

    @JvmField
    public val d: Double

    @JvmField
    public val e: String?

    @JvmField
    public val f: List<*>?

    @JvmField
    public val g: List<*>?

    @JvmField
    public val h: List<*>?

    @JvmField
    public val i: List<*>?

    @JvmField
    public val j: gf2?

    public constructor(
        num: Int?,
        str: String?,
        str2: String?,
        d: Double,
        str3: String?,
        list: List<*>?,
        list2: List<*>?,
        list3: List<*>?,
        arrayList: ArrayList<*>?,
        gf2Var: gf2?,
    ) {
        this.a = num
        this.b = str
        this.c = str2
        this.d = d
        this.e = str3
        this.f = list
        this.g = list2
        this.h = list3
        this.i = arrayList
        this.j = gf2Var
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is lz1) {
            return false
        }
        return this.a == other.a &&
            this.b!!.equals(other.b) &&
            this.c!!.equals(other.c) &&
            java.lang.Double.compare(this.d, other.d) == 0 &&
            this.e == other.e &&
            this.f!!.equals(other.f) &&
            this.g!!.equals(other.g) &&
            this.h!!.equals(other.h) &&
            this.i == other.i &&
            this.j == other.j
    }

    override fun hashCode(): Int {
        var result = (this.a?.hashCode() ?: 0) * 31
        result = (this.b!!.hashCode() + result) * 31
        result = (this.c!!.hashCode() + result) * 31
        result = (java.lang.Double.hashCode(this.d) + result) * 31
        result = ((this.e?.hashCode() ?: 0) + result) * 31
        result = (this.f!!.hashCode() + result) * 31
        result = (this.g!!.hashCode() + result) * 31
        result = (this.h!!.hashCode() + result) * 31
        result = ((this.i?.hashCode() ?: 0) + result) * 31
        return result + (this.j?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "Assistant(seg=$a, id=$b, text=$c, at=$d, channel=$e, attachments=$f, files=$g, pages=$h, parts=$i, replyTo=$j)"
}
