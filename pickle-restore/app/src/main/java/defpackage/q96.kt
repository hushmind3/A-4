package defpackage

import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.*

class q96 {
    companion object {
        @JvmField val a = q96()
        @JvmField val b = Json {
            encodeDefaults = true
            ignoreUnknownKeys = true
            isLenient = true
            explicitNulls = true
        }
        @JvmStatic fun a(value: JsonElement): v96 = when (value) {
            JsonNull -> r96.a
            is JsonPrimitive -> if (value.isString) u96(value.content)
                else value.booleanOrNull?.let { p96(it) }
                    ?: value.doubleOrNull?.let { s96(it) }
                    ?: u96(value.content)
            is JsonArray -> o96(value.map { a(it) })
            is JsonObject -> t96(value.mapValues { a(it.value) })
        }
        @JvmStatic fun b(text: String): v96? = runCatching { a(b.parseToJsonElement(text)) }.getOrNull()
        @JvmStatic fun c(bytes: ByteArray): v96? = runCatching { a(b.parseToJsonElement(bytes.decodeToString())) }.getOrNull()
    }
    fun serializer(): KSerializer<v96> = z96.a
}
