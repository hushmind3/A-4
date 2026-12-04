package defpackage
import kotlinx.serialization.json.JsonElement
class pu9(etag: String?, value: JsonElement) {
    @JvmField val a = value
    @JvmField val b = etag
    override fun equals(other: Any?): Boolean = this === other || (other is pu9 && a == other.a && b == other.b)
    override fun hashCode(): Int = a.hashCode() * 31 + (b?.hashCode() ?: 0)
    override fun toString(): String = "ValidatedScreenData(value=$a, etag=$b)"
}
