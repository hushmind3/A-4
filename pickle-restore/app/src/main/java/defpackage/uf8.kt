package defpackage
import kotlinx.serialization.json.JsonElement

class uf8(@JvmField val a: JsonElement) : wf8() {
    override fun equals(other: Any?): Boolean = this === other || (other is uf8 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Value(value=$a)"
}
