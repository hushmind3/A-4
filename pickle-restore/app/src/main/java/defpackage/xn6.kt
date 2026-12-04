package defpackage

import java.util.ArrayList
import java.util.Collections
import java.util.HashMap
import java.util.LinkedHashMap
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * Kotlin restoration of the app's phone transcript event and UI mapper.
 * Source and branch18 snapshot SHA: 7721cb1532832e342a454979cf1706d11b0a9af8.
 */
class xn6 {
    @JvmField val a: HashMap<Any?, Any?> = HashMap()

    // R8-merged Glide retriever members belong to the upstream SDK, not this app mapper.
    // Original Java and libs/upstream-reference/glide preserve that SDK implementation.
    constructor()

    fun b(event: JsonElement?): JsonElement? {
        val source = event as? JsonObject ?: return event
        val objectValue = q96.a(source)
        val callId = objectValue.h("call_id")?.e() ?: return event
        val callState = a[callId] as dj8? ?: return event
        val live = java.util.Objects.equals(objectValue.h("live")?.f(), java.lang.Boolean.TRUE)
        val lineValues = objectValue.h("lines")?.b() ?: emptyList<v96>()
        val finals = ArrayList<Any?>()

        for (lineValue in lineValues) {
            val line = lineValue as v96
            if (java.util.Objects.equals(line.h("overlay")?.f(), java.lang.Boolean.TRUE)) continue
            if (java.util.Objects.equals(line.h("live")?.f(), java.lang.Boolean.TRUE)) continue
            val mine = java.util.Objects.equals(line.h("speaker")?.e(), "me")
            val text = line.h("text")?.e() ?: ""
            val keys = line.h("keys")?.e() ?: ""
            finals.add(yi8(mine, text, keys))
        }

        val mergedLines = callState.a(finals, live)
        val serializedLines = ArrayList<JsonElement>(mergedLines.size)
        for (mergedValue in mergedLines) {
            val merged = mergedValue as aj8
            val line = merged.a!!
            val keys = line.d
            val map = linkedMapOf<String, JsonElement>(
                "id" to JsonPrimitive(line.a),
                "speaker" to JsonPrimitive(if (line.b) "me" else "them"),
                "text" to JsonPrimitive(line.c),
                "joins_previous" to JsonPrimitive(line.e),
                "joins_next" to JsonPrimitive(line.f)
            )
            if (keys!!.isNotEmpty()) map["keys"] = JsonPrimitive(keys)
            val lineId = merged.c
            if (lineId != null) map["line_id"] = JsonPrimitive(lineId.toString())
            when (merged.b!!.ordinal) {
                0 -> Unit
                1 -> map["overlay"] = JsonPrimitive(true)
                2 -> map["live"] = JsonPrimitive(true)
                else -> throw NoWhenBranchMatchedException()
            }
            serializedLines.add(JsonObject(map))
        }

        val jsonLines = JsonArray(serializedLines)
        val resultMap: Map<String, JsonElement> =
            if (source.isEmpty()) {
                Collections.singletonMap("lines", jsonLines)
            } else {
                LinkedHashMap(source).also { it["lines"] = jsonLines }
            }
        return JsonObject(resultMap)
    }

    fun c(roomId: String, includeLive: Boolean, lines: List<*>?): List<na2?>? {
        roomId.javaClass
        val callState = a[roomId] as dj8? ?: return lines as List<na2?>?
        val finals = ArrayList<Any?>()
        for (value in lines!!) {
            val line = value as na2
            finals.add(yi8(line.b, line.c, line.d))
        }
        val mergedLines = callState.a(finals, includeLive)
        val result = ArrayList<na2?>(mergedLines.size)
        for (value in mergedLines) result.add((value as aj8).a)
        return result
    }
}
