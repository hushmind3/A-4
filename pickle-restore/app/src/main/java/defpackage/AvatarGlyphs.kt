package defpackage

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

/**
 * Original i56 + the app-owned outline loader branch in pp5.invoke() case 15.
 * Loads the real jaum-outlines.json through the registered asset callback,
 * never substitutes sample glyphs or a fallback outline.
 */
class i56(@JvmField val a: LinkedHashMap<a56, b56>) {
    companion object {
        @Volatile @JvmField var b: ((String) -> ByteArray)? = null

        // Original kab(b75) is SynchronizedLazyImpl: no failed initialization is cached.
        @JvmField val c: Lazy<i56> = lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
            val reader = b ?: throw IllegalStateException(
                "jaum-outlines.json의 자원 읽기가 설치되지 않았다"
            )
            val raw = reader("jaum-outlines.json")
            val parsed = Json.parseToJsonElement(String(raw, Charsets.UTF_8)).jsonObject
            val glyphs = parsed["glyphs"]
                ?: throw IllegalStateException("jaum-outlines.json에 glyphs가 없다")
            val descriptions = glyphs.jsonObject
            val shapes = LinkedHashMap<a56, b56>()

            for (glyph in a56.values()) {
                val shape = descriptions[glyph.a]
                    ?: throw IllegalStateException("jaum-outlines.json에 ${glyph.a}의 모양이 없다")
                val properties = shape.jsonObject
                val outline = requiredArray(properties, "outline").map { point ->
                    floatArray(point)
                }
                val bounds = floatArray(required(properties, "bounds"))
                val eyeCenter = floatArray(required(properties, "eye_center"))
                val eyeSize = floatArray(required(properties, "eye_size"))
                val portraitOffset = floatArray(required(properties, "portrait_offset"))
                val portraitScale = required(properties, "portrait_scale")
                    .jsonPrimitive.content.toFloat()
                val invalid = outline.size < 3 || outline.size > 128 ||
                    bounds.size != 4 || eyeCenter.size != 2 || eyeSize.size != 2 ||
                    portraitOffset.size != 2 || portraitScale <= 0f
                if (invalid) {
                    throw IllegalStateException("jaum-outlines.json에 ${glyph.a}의 모양이 없다")
                }

                shapes[glyph] = b56(
                    ArrayList(outline.map { uy4(it[0], it[1]) }),
                    xy4(bounds[0], bounds[1], bounds[2], bounds[3]),
                    portraitScale,
                    uy4(portraitOffset[0], portraitOffset[1]),
                    uy4(eyeCenter[0], eyeCenter[1]),
                    required(properties, "eye_spacing").jsonPrimitive.content.toFloat(),
                    uy4(eyeSize[0], eyeSize[1])
                )
            }
            i56(shapes)
        }

        private fun required(fields: JsonObject, name: String): JsonElement =
            fields.getValue(name)

        private fun requiredArray(fields: JsonObject, name: String): JsonArray =
            required(fields, name).jsonArray

        /** Source mce.c: every coordinate passes through Float.parseFloat. */
        private fun floatArray(item: JsonElement): ArrayList<Float> =
            ArrayList(item.jsonArray.map { it.jsonPrimitive.content.toFloat() })
    }
}
