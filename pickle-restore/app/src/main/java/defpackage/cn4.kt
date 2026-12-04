package defpackage
class cn4(@JvmField val a: String) : en4 {
    override fun getId(): String = "component:$a"
    override fun equals(other: Any?): Boolean = this === other || (other is cn4 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Component(name=$a)"
}
