package defpackage

/** AppKeyTicket: enrollment request response. Original w10.java. */
class w10(@JvmField val a: String, @JvmField val b: Int) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is w10 && a == other.a && b == other.b)

    override fun hashCode(): Int = a.hashCode() * 31 + b

    override fun toString(): String = "AppKeyTicket(keyTicket=$a, expiresIn=$b)"
}
