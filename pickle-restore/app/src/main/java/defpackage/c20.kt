package defpackage

// Original Profile(handle,environment) value; no constructor default values.
class c20(@JvmField val a: String?, @JvmField val b: mda?) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is c20 && a!!.equals(other.a) && b === other.b)
    override fun hashCode(): Int = a!!.hashCode() * 31 + b!!.hashCode()
    override fun toString(): String = "Profile(handle=$a, environment=$b)"
}
