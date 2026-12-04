package defpackage

class ay2(@JvmField val a: LinkedHashMap<*, *>) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is ay2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "ParamsMap(value=$a)"
}
