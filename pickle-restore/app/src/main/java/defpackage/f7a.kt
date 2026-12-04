package defpackage
import kotlinx.serialization.json.JsonElement
class f7a(@JvmField val a: String, @JvmField val b: Map<*, *>, @JvmField val c: e7a,
    @JvmField val d: JsonElement?) {
    override fun equals(other: Any?) = this === other || (other is f7a && a == other.a && b == other.b && c === other.c && d == other.d)
    override fun hashCode(): Int = ((a.hashCode() * 31 + b.hashCode()) * 31 + c.hashCode()) * 31 + (d?.hashCode() ?: 0)
    override fun toString(): String = "SecureProgramDocument(source=$a, signatures=$b, origin=$c, release=$d)"
}
