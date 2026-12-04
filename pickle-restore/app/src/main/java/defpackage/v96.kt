package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.*

@Serializable(with = z96::class)
interface v96 {
    fun a(): ByteArray = i().encodeToByteArray()
    fun b(): List<v96>? = (this as? o96)?.a
    fun c(): Double? = (this as? s96)?.a
    fun d(): Map<String,v96>? = (this as? t96)?.a
    fun e(): String? = (this as? u96)?.a
    fun f(): Boolean? = (this as? p96)?.a
    fun g(): JsonElement = when (this) {
        is r96 -> JsonNull
        is p96 -> JsonPrimitive(a)
        is s96 -> if (a != kotlin.math.floor(a) || a.isInfinite() || kotlin.math.abs(a) >= 1e15) JsonPrimitive(a) else JsonPrimitive(a.toLong())
        is u96 -> JsonPrimitive(a)
        is o96 -> JsonArray(a.map { it.g() })
        is t96 -> JsonObject(a.mapValues { it.value.g() })
        else -> throw NoWhenBranchMatchedException()
    }
    fun h(key: String): v96? = d()?.get(key)
    fun i(): String = q96.b.encodeToString(JsonElement.serializer(), g())
}
