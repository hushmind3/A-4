package defpackage

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

/**
 * Original pp5.invoke() case 12: real props, frame clips and framing maps.
 * Reader is original cg4 mode 12 backed by Android AssetManager.
 */
internal object AvatarActivitiesLoader {
    fun load(reader: (String) -> ByteArray): p36 {
        val root = json(reader("jaum-activities.json"))
        val fps = root["fps"]?.jsonPrimitive?.content?.toFloat() ?: 0f
        if (fps <= 0f) {
            throw IllegalStateException("jaum-activities.json이 assets에 없다")
        }
        val placements = required(root, "placements").jsonObject
        val propsData = required(root, "props").jsonObject
        val props = LinkedHashMap<String, l56>()

        for ((id, value) in propsData) {
            val fields = value.jsonObject
            val size = fields["size"]?.let(::floats)
            val anchor = fields["anchor"]?.let(::floats)
            val ppu = fields["px_per_unit"]?.jsonPrimitive?.content?.toFloat() ?: 0f
            val outline = fields["outline"]?.let(::floats)
            val texture = fields["texture"]?.jsonPrimitive?.content
            val attach = fields["attach"]?.jsonPrimitive?.content
            if (size == null || size.size != 2 || anchor == null || anchor.size != 2 ||
                ppu <= 0f || outline == null || outline.size < 6 ||
                outline.size % 2 != 0 || outline.size / 2 > 96 ||
                texture == null || attach == null
            ) {
                throw IllegalStateException("jaum-activities.json의 소품 ${id}가 불완전하다")
            }
            val light = fields["light"]?.jsonObject?.let { node ->
                val at = floats(required(node, "at"))
                val rgb = floats(required(node, "color"))
                if (at.size != 2 || rgb.size != 3) {
                    throw IllegalStateException("jaum-activities.json의 소품 ${id}가 불완전하다")
                }
                k56(
                    uy4(at[0], at[1]),
                    required(node, "z").jsonPrimitive.content.toFloat(),
                    required(node, "radius").jsonPrimitive.content.toFloat(),
                    wy4(rgb[0], rgb[1], rgb[2]),
                    required(node, "white").jsonPrimitive.content.toFloat()
                )
            }
            val vertices = ArrayList<uy4>(outline.size / 2)
            for (index in outline.indices step 2) {
                vertices.add(uy4(outline[index], outline[index + 1]))
            }
            props[id] = l56(
                id, texture, uy4(size[0], size[1]), ppu, vertices,
                attach == "ground", uy4(anchor[0], anchor[1]), light,
                sampleTable(placements[id]?.jsonObject, 4, ::quad, id)
            )
        }

        val activities = LinkedHashMap<String, q36>()
        for ((id, raw) in required(root, "activities").jsonObject) {
            val fields = raw.jsonObject
            val motionName = required(fields, "motion").jsonPrimitive.content
            val propName = fields["prop"]?.jsonPrimitive?.content
            val motion: JsonObject? = try {
                json(reader("motions/${motionName}.json"))
            } catch (_: Throwable) {
                null // Original pp5 treats motion asset/parsing failure as invalid clip.
            }
            val frames = motion?.get("frames")?.jsonPrimitive?.content?.toInt() ?: 0
            val body = motion?.get("body")?.let(::floats)
            val eyes = motion?.get("eyes")?.let(::floats)
            val light = motion?.get("light")?.let(::floats)
            val prop = motion?.get("prop")?.let(::floats)
            if (frames <= 0 || body == null || body.size != frames * 8 ||
                eyes == null || eyes.size != frames * 5 ||
                (light != null && light.size != frames) ||
                (prop != null && prop.size != frames * 3) ||
                (propName != null && !props.containsKey(propName))
            ) {
                throw IllegalStateException(
                    "모션 클립 ${motionName}.json이 assets에 없거나 서식이 다르다"
                )
            }

            // v3b.b: accept true/false only, unlike Kotlin's lenient toBoolean().
            val rawBool = required(fields, "carries_prop").jsonPrimitive
            val carries = when (rawBool.content) {
                "true" -> true
                "false" -> false
                else -> throw IllegalStateException(
                    "${rawBool} does not represent a Boolean"
                )
            }
            val clip = JaumMotionFrames(
                frames, body.toFloatArray(), eyes.toFloatArray(),
                light?.toFloatArray() ?: floatArrayOf(),
                prop?.toFloatArray() ?: floatArrayOf()
            )
            activities[id] = q36(id, clip, propName, carries)
        }

        val framing = LinkedHashMap<String, LinkedHashMap<c56, LinkedHashMap<a56, wy4>>>()
        for ((key, value) in required(root, "framing").jsonObject) {
            framing[key] = sampleTable(value.jsonObject, 3, ::triple, key)
        }
        return p36(fps, props, activities, framing)
    }

    private fun json(bytes: ByteArray): JsonObject =
        Json.parseToJsonElement(String(bytes, Charsets.UTF_8)).jsonObject

    private fun required(fields: JsonObject, key: String): JsonElement = fields.getValue(key)

    private fun floats(value: JsonElement): ArrayList<Float> =
        ArrayList(value.jsonArray.map { it.jsonPrimitive.content.toFloat() })

    private fun quad(values: ArrayList<Float>): xy4 =
        xy4(values[0], values[1], values[2], values[3])

    private fun triple(values: ArrayList<Float>): wy4 =
        wy4(values[0], values[1], values[2])

    /** Original ibe.k: require all (12 materials × 14 glyphs) keys and exact vector size. */
    private fun <T> sampleTable(
        source: JsonObject?, count: Int, convert: (ArrayList<Float>) -> T, label: String
    ): LinkedHashMap<c56, LinkedHashMap<a56, T>> {
        val table = LinkedHashMap<c56, LinkedHashMap<a56, T>>()
        for (material in c56.values()) {
            val row = source?.get(material.a)?.jsonObject
            val values = LinkedHashMap<a56, T>()
            for (glyph in a56.values()) {
                val sample = row?.get(glyph.a)?.let(::floats)
                if (sample == null || sample.size != count) {
                    throw IllegalStateException(
                        "jaum-activities.json에 ${material.a} ${glyph.a}의 표 값이 없다"
                    )
                }
                values[glyph] = convert(sample)
            }
            table[material] = values
        }
        return table
    }
}
