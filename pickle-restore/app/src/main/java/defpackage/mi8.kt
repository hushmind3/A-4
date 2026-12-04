package defpackage

// App-authored original src/sources/defpackage/mi8.java.
class mi8(@JvmField val a: String?, @JvmField val b: Int) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is mi8 && a!!.equals(other.a) && b == other.b)
    override fun hashCode(): Int = a!!.hashCode() * 31 + java.lang.Integer.hashCode(b)
    override fun toString(): String = "PhoneCodeIssued(pendingId=$a, expiresIn=$b)"
}
