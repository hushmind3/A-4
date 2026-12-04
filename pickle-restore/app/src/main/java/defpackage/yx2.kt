package defpackage

class yx2(@JvmField val a: DoubleArray) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is yx2 && a === other.a)
    override fun hashCode(): Int = a.contentHashCode()
    override fun toString(): String = "NumberArray(value=${a.contentToString()})"
}
