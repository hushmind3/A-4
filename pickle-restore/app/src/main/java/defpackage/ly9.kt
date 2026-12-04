package defpackage

// Original ly9.java.
class ly9(@JvmField val b: String?, @JvmField val c: String?) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is ly9 && b == other.b && c == other.c)
    override fun hashCode(): Int = ((b?.hashCode() ?: 0)) * 31 + (c?.hashCode() ?: 0)
    override fun toString(): String = "Tasks(name=$b, title=$c)"
}
