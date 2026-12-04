package defpackage

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.internal.InlinePrimitiveDescriptor
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.long

/**
 * Original src/sources/defpackage/f86.java and apktool/smali_classes2/f86.smali:
 * the R8-renamed kotlinx.serialization.json.JsonElementKt helper surface used
 * by f03/aia/ov9/r83/g53 and c73.
 *
 * Every body delegates to the official kotlinx-serialization-json 1.7.3 API
 * with the same branch order and error contract:
 * - a/b/c are JsonPrimitive(Boolean?/Number?/String?)
 * - d is the "Element <KClass> is not a <expected>" IllegalArgumentException
 * - e/i are the JsonPrimitive.int/long getters (including JsonDecodingException
 *   to NumberFormatException conversion)
 * - f/g/h are the jsonArray/jsonObject/jsonPrimitive casts
 * - the static descriptor is InlinePrimitiveDescriptor with the original
 *   "kotlinx.serialization.json.JsonUnquotedLiteral" name and w3b serializer
 *   (the original dkd.a helper is exactly this official constructor).
 */
@OptIn(InternalSerializationApi::class)
object f86 {
    @JvmField
    val a: SerialDescriptor =
        InlinePrimitiveDescriptor("kotlinx.serialization.json.JsonUnquotedLiteral", w3b.a)

    @JvmStatic
    fun a(bool: Boolean?): JsonPrimitive = if (bool == null) JsonNull else JsonPrimitive(bool)

    @JvmStatic
    fun b(number: Number?): JsonPrimitive = if (number == null) JsonNull else JsonPrimitive(number)

    @JvmStatic
    fun c(str: String?): JsonPrimitive = if (str == null) JsonNull else JsonPrimitive(str)

    @JvmStatic
    fun d(str: String, b: JsonElement): Nothing {
        throw IllegalArgumentException("Element ${b::class} is not a $str")
    }

    @JvmStatic
    fun e(d: JsonPrimitive): Int = d.int

    @JvmStatic
    fun f(b: JsonElement): JsonArray = b.jsonArray

    @JvmStatic
    fun g(b: JsonElement): JsonObject = b.jsonObject

    @JvmStatic
    fun h(b: JsonElement): JsonPrimitive = b.jsonPrimitive

    @JvmStatic
    fun i(d: JsonPrimitive): Long = d.long
}
