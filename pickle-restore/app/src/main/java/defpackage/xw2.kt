package defpackage

class xw2(@JvmField val a: qw2, @JvmField val b: String, @JvmField val c: LinkedHashMap<*, *>) {
    override fun equals(other: Any?): Boolean = this === other || (other is xw2 && a == other.a && b == other.b && c == other.c)
    override fun hashCode(): Int = ((a.hashCode()) * 31 + b.hashCode()) * 31 + c.hashCode()
    override fun toString(): String = "CompiledNavLanding(when=$a, route=$b, params=$c)"
}
