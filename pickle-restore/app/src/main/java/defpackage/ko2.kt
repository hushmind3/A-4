package defpackage

import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement

/** Original ko2.java, bi2 case 8 and w76 configuration; official kotlinx.serialization API. */
object ko2 {
    @JvmField val a = Json {
        encodeDefaults = false
        ignoreUnknownKeys = true
        isLenient = true
        explicitNulls = false
        coerceInputValues = true
    }

    @JvmStatic fun <T> a(serializer: KSerializer<T>, element: JsonElement): T? =
        try { a.decodeFromJsonElement(serializer, element) } catch (error: Throwable) { null }

    @JvmStatic fun <T> b(serializer: KSerializer<T>, bytes: ByteArray): T? =
        try { a.decodeFromString(serializer, bytes.decodeToString()) } catch (error: Throwable) { null }
}
