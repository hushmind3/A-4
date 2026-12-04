package defpackage

class tw2(@JvmField val a: String, @JvmField val b: ArrayList<sw2>) {
    fun a(): a28 = when (a) { "vertical" -> a28(0.5, 1.0); "diagonal" -> a28(1.0, 1.0); else -> a28(1.0, 0.5) }
    fun b(): a28 = when (a) { "vertical" -> a28(0.5, 0.0); "diagonal" -> a28(0.0, 0.0); else -> a28(0.0, 0.5) }
    override fun equals(other: Any?) = this === other || (other is tw2 && a == other.a && b == other.b)
    override fun hashCode() = a.hashCode() * 31 + b.hashCode()
    override fun toString() = "CompiledGradient(axis=$a, stops=$b)"
}
