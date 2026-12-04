package defpackage
import kotlinx.serialization.json.JsonElement

class nw2(@JvmField val a: JsonElement) : qw2() {
    override fun equals(other: Any?): Boolean = this === other || (other is nw2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Literal(value=$a)"
}
