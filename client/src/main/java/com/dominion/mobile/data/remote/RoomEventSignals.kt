package com.dominion.mobile.data.remote

import com.google.gson.JsonObject

internal fun JsonObject.string(name: String): String? =
    get(name)?.takeIf { it.isJsonPrimitive && it.asJsonPrimitive.isString }?.asString

internal fun JsonObject.obj(name: String): JsonObject? =
    get(name)?.takeIf { it.isJsonObject }?.asJsonObject

/** Never display global event payloads: they merely invalidate verified room reads. */
internal fun affectsRoom(event: JsonObject, roomId: String, sessionId: String): Boolean {
    fun sameSession(row: JsonObject): Boolean =
        (row.string("sessionId") ?: row.string("session_id")) == sessionId
    return when (event.string("type")) {
        "message" -> event.obj("message")?.let { row ->
            val room = row.obj("metadata")?.string("roomId")
            sameSession(row) && (room == null || room == roomId)
        } == true
        "approval" -> event.obj("approval")?.let(::sameSession) == true
        "record" -> event.obj("record")?.let { row ->
            when (event.string("kind")) {
                "room" -> row.string("id") == roomId
                "job" -> sameSession(row) && row.obj("input")?.string("roomId") == roomId
                "execution", "execution_operation" -> sameSession(row) &&
                    (row.string("roomId") == null || row.string("roomId") == roomId)
                else -> false
            }
        } == true
        else -> false
    }
}
