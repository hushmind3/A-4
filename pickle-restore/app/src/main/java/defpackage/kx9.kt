package defpackage
import kotlinx.serialization.json.JsonElement

class kx9(@JvmField val b: String, @JvmField val c: Map<String, JsonElement>) : ry9 {
    override fun equals(other: Any?): Boolean = this === other || (other is kx9 && b == other.b && c == other.c)
    override fun hashCode(): Int = b.hashCode() * 31 + c.hashCode()
    override fun toString(): String = "Definition(route=$b, params=$c)"
}
