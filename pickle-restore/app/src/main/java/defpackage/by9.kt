package defpackage

// Original by9.java.
class by9(@JvmField val b: String, @JvmField val c: String, @JvmField val d: String, @JvmField val e: String, @JvmField val f: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is by9 && b == other.b && c == other.c && d == other.d && e == other.e && f == other.f)
    override fun hashCode(): Int = ((((b.hashCode()) * 31 + c.hashCode()) * 31 + d.hashCode()) * 31 + e.hashCode()) * 31 + f.hashCode()
    override fun toString(): String = "Report(kind=$b, userId=$c, postId=$d, commentId=$e, displayName=$f)"
}
