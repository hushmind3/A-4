package defpackage

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

/**
 * Source: src/sources/defpackage/pp5.java, invoke() case 13.
 * Parse real jaum-cells.json and preserve the material/glyph/recolor contract.
 * No synthetic pp5/SDK stand-ins and no generated placeholder cells.
 */
internal object AvatarCellsLoader {
    fun load(reader: (String) -> ByteArray): p46 {
        val root = Json.parseToJsonElement(
            String(reader("jaum-cells.json"), Charsets.UTF_8)
        ).jsonObject
        val version = root["version"]?.jsonPrimitive?.content?.toInt()
        val exponent = root["eye_exponent"]?.jsonPrimitive?.content?.toFloat()
        if (version != 5 || exponent == null || exponent <= 1f) {
            throw IllegalStateException("jaum-cells.json이 assets에 없거나 version 5이 아니다")
        }

        val materials = required(root, "materials").jsonObject
        val plainInputs = required(root, "plain_inputs").jsonObject
        val cells = required(root, "cells").jsonObject
        val encodings = LinkedHashMap<c56, k46>()
        val inputs = LinkedHashMap<c56, n46>()
        val shapes = LinkedHashMap<c56, LinkedHashMap<a56, j46>>()

        for (material in c56.values()) {
            val name = material.a
            val encoding = materials[name]?.jsonObject?.get("encoding")?.jsonObject
            val mMax = encoding?.get("m_max")?.jsonPrimitive?.content?.toFloat()
            val wMax = encoding?.get("w_max")?.jsonPrimitive?.content?.toFloat()
            val hMax = encoding?.get("h_max")?.jsonPrimitive?.content?.toFloat() ?: 0f
            val plain = plainInputs[name]?.jsonObject
            if (mMax == null || wMax == null || mMax <= 0f || wMax <= 0f || plain == null) {
                throw IllegalStateException("jaum-cells.json에 ${name}의 부호화 또는 평면 색 입력이 없다")
            }
            encodings[material] = k46(mMax, wMax, hMax)

            val colors = required(plain, "sheet_colors").jsonObject
            val colorFingerprints = LinkedHashMap<a56, String>()
            for (glyph in a56.values()) {
                val signature = colors[glyph.a]?.jsonPrimitive?.content
                    ?: throw IllegalStateException(
                        "jaum-cells.json에 ${name} ${glyph.a}의 시트 색 지문이 없다"
                    )
                colorFingerprints[glyph] = signature
            }
            val sha256Matcap = required(plain, "matcap_sha256").jsonPrimitive.content
            val sha256Outline = required(plain, "outlines_sha256").jsonPrimitive.content
            val surface = required(plain, "surface").jsonObject
            val surfaceParams = LinkedHashMap<String, List<Float>>()
            for ((key, value) in surface) {
                surfaceParams[key] = if (value is JsonArray) {
                    floats(value)
                } else {
                    listOf(value.jsonPrimitive.content.toFloat())
                }
            }
            inputs[material] = n46(sha256Matcap, sha256Outline, surfaceParams, colorFingerprints)

            val perGlyph = LinkedHashMap<a56, j46>()
            val materialCells = cells[name]?.jsonObject
            for (glyph in a56.values()) {
                val cell = materialCells?.get(glyph.a)?.jsonObject
                val rect = cell?.get("rect")?.let { floats(it) }
                val size = cell?.get("size")?.let { ints(it) }
                val eyes = cell?.get("eyes")?.jsonObject
                val left = eyes?.get("left")?.jsonObject?.let(::eye)
                val right = eyes?.get("right")?.jsonObject?.let(::eye)
                val eyeColor = cell?.get("eye_color")?.let { floats(it) }
                val valid = rect != null && rect.size == 4 &&
                    size != null && size.size == 2 && size[0] > 0 && size[1] > 0 &&
                    rect[2] > rect[0] && rect[3] > rect[1] &&
                    left != null && right != null && eyeColor != null && eyeColor.size == 3
                if (!valid) {
                    throw IllegalStateException("jaum-cells.json에 ${name} ${glyph.a}의 셀이 없다")
                }

                // Kotlin smart cast of nullable locals is safe after the same branch guard.
                val shapeRect = rect!!
                val imageSize = size!!
                val eyeRgb = eyeColor!!
                val recolor = required(cell!!, "recolor").jsonObject
                val palette = LinkedHashMap<q46, o46>()
                for (tone in q46.values()) {
                    val v = recolor[tone.a]?.let { floats(it) }
                    if (v == null || v.size != 5 || v[0] <= 0f || v[1] < 0f) {
                        throw IllegalStateException(
                            "jaum-cells.json에 ${name} ${glyph.a}의 ${tone.a} 재착색 보정이 없다"
                        )
                    }
                    palette[tone] = o46(v[0], v[1], wy4(v[2], v[3], v[4]))
                }
                val haloNode = cell["halo"]?.jsonObject
                val halo = if (haloNode == null) null else {
                    val haloRect = haloNode["rect"]?.let { floats(it) }
                    val haloSize = haloNode["size"]?.let { ints(it) }
                    if (haloRect == null || haloRect.size != 4 ||
                        haloSize == null || haloSize.size != 2 ||
                        haloSize[0] <= 0 || haloSize[1] <= 0 ||
                        haloRect[2] <= haloRect[0] || haloRect[3] <= haloRect[1] ||
                        exponent <= 0f
                    ) {
                        throw IllegalStateException(
                            "jaum-cells.json의 ${name} ${glyph.a} 후광 맵 항목이 불완전하다"
                        )
                    }
                    m46(
                        xy4(haloRect[0], haloRect[1], haloRect[2], haloRect[3]),
                        listOf(haloSize[0], haloSize[1])
                    )
                }
                perGlyph[glyph] = j46(
                    xy4(shapeRect[0], shapeRect[1], shapeRect[2], shapeRect[3]),
                    listOf(imageSize[0], imageSize[1]),
                    left!!, right!!, wy4(eyeRgb[0], eyeRgb[1], eyeRgb[2]),
                    palette, halo
                )
            }
            shapes[material] = perGlyph
        }
        // Original source parses margin for validation, but does not store it on p46.
        required(root, "margin").jsonPrimitive.content.toFloat()
        return p46(exponent, encodings, inputs, shapes)
    }

    private fun required(data: JsonObject, key: String): JsonElement = data.getValue(key)

    private fun floats(data: JsonElement): ArrayList<Float> =
        ArrayList(data.jsonArray.map { it.jsonPrimitive.content.toFloat() })

    private fun ints(data: JsonElement): ArrayList<Int> =
        ArrayList(data.jsonArray.map { it.jsonPrimitive.content.toInt() })

    /** Source vbe.b: invalid eyes are treated as missing, not replaced. */
    private fun eye(data: JsonObject): l46? {
        val center = data["center"]?.let(::floats) ?: return null
        val size = data["size"]?.let(::floats) ?: return null
        val tilt = data["tilt"]?.jsonPrimitive?.content?.toFloat() ?: return null
        val highlight = data["highlight"]?.let(::floats) ?: return null
        if (center.size != 2 || size.size != 2 ||
            size[0] <= 0f || size[1] <= 0f ||
            kotlin.math.abs(tilt) > Float.MAX_VALUE ||
            highlight.size != 4 || highlight[2] <= 0f || highlight[3] <= 0f
        ) return null
        return l46(
            uy4(center[0], center[1]),
            uy4(size[0], size[1]),
            tilt,
            xy4(highlight[0], highlight[1], highlight[2], highlight[3])
        )
    }
}
