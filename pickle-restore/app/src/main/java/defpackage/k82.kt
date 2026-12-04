package defpackage

import kotlinx.serialization.json.JsonPrimitive

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

// Original: src/sources/defpackage/k82.java — room mute and like-state updates.
class k82(@JvmField val b: String, @JvmField val a: Int, @JvmField val c: Boolean) : (Any?) -> Any? {
    override fun invoke(value: Any?): Any? = when (a) {
        0 -> (value as brb).a(
            "rooms", b, "UPDATE rooms SET muted = ? WHERE room_id = ? AND muted <> ?",
            if (c) 1L else 0L, b, if (c) 1L else 0L
        )
        1 -> k83.i(value as JsonElement, k82(b, 4, c))
        2 -> k83.i(value as JsonElement, k82(b, 3, c))
        else -> {
            val existing = value as JsonObject
            if (k83.j(existing) != b) existing else {
                val liked = JsonPrimitive(if (a == 3) !c else c)
                JsonObject(if (existing.isEmpty()) mapOf("liked" to liked)
                else LinkedHashMap(existing).apply { put("liked", liked) })
            }
        }
    }
}
