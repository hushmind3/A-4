package defpackage
import kotlinx.serialization.json.JsonElement
class ev9(@JvmField val a: String, @JvmField val b: LinkedHashMap<String, JsonElement>) : gv9 {
    override fun equals(other: Any?): Boolean = this === other || (other is ev9 && a == other.a && b == other.b)
    override fun hashCode(): Int = a.hashCode() * 31 + b.hashCode()
    override fun toString(): String = "Definition(route=$a, params=$b)"
}
