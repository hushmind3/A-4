package defpackage

class fob(@JvmField val a: Double) : hob {
    override fun equals(other: Any?) = this === other || (other is fob && java.lang.Double.compare(a,other.a) == 0)
    override fun hashCode(): Int = a.hashCode()
    override fun toString() = "Adaptive(alpha=$a)"
}
