package defpackage

import java.util.LinkedHashMap

/**
 * APK original: src/sources/defpackage/d82.java.
 * Chat mirror outbox transaction callback, including 3 switch cases,
 * original SQL queries, serializer calls, row cleanup and close-on-error.
 */
class d82(
    @JvmField val b: String?,
    @JvmField val c: String?,
    @JvmField val d: String?,
    @JvmField val e: String?,
    @JvmField val a: Int
) : kotlin.Function1<Any?, Any?> {

    override fun invoke(input: Any?): Any? {
        val transaction = input as brb
        val roomId = b
        val messageId = c
        val key = d
        val detail = e

        return when (a) {
            0 -> {
                val store = transaction.a
                val query = store.t0(
                    "SELECT outbox FROM messages WHERE room_id = ? AND id = ? AND origin = 'send' AND seq IS NULL"
                )
                try {
                    s92.a(query, arrayOf(roomId, messageId))
                    val row = th3(query)
                    val outbox = if (row.a.p0()) row.f("outbox") ?: "" else null
                    iad.i(query, null)
                    var entries: Map<*, *> = emptyMap<Any?, Any?>()
                    var changed = false
                    if (outbox != null) {
                        val parsed = s92.b(
                            if (outbox.isNotEmpty()) outbox else null, s92.b
                        ) as Map<*, *>?
                        if (parsed != null) entries = parsed
                        if (entries.containsKey(key)) {
                            transaction.a(
                                "messages", roomId,
                                "UPDATE messages SET send_state = 'failed', send_error = ? WHERE room_id = ? AND id = ? AND origin = 'send' AND seq IS NULL",
                                detail, roomId, messageId
                            )
                            changed = true
                        }
                    }
                    changed
                } catch (failure: Throwable) {
                    iad.i(query, failure)
                    throw failure
                }
            }
            1 -> transaction.a(
                "messages", roomId,
                "UPDATE messages SET send_state = ?, send_error = ? WHERE room_id = ? AND id = ? AND origin = 'send' AND seq IS NULL",
                messageId, if (messageId == "failed") key else null, roomId, detail
            )
            else -> {
                val store = transaction.a
                val row = s92.h(
                    store,
                    "SELECT attachments, files, image_meta, video_meta, file_meta, outbox FROM messages WHERE room_id = ? AND id = ? AND origin = 'send' AND seq IS NULL",
                    arrayOf(roomId, messageId),
                    q82(9)
                ) as y82?
                if (row == null) {
                    null
                } else {
                    val match = "outbox:" + key
                    val codec = s92.b
                    val parsed = s92.b(row.f, codec) as Map<*, *>?
                    val rest = LinkedHashMap<Any?, Any?>(parsed ?: emptyMap<Any?, Any?>())
                    rest.remove(key)
                    val attachments = q92.j(match, detail, row.a)
                    val files = q92.j(match, detail, row.b)
                    val strings = w3b.a
                    transaction.a(
                        "messages", roomId,
                        "UPDATE messages SET attachments = ?, files = ?, image_meta = ?, video_meta = ?,\n    file_meta = ?, outbox = ?\nWHERE room_id = ? AND id = ? AND origin = 'send' AND seq IS NULL",
                        attachments,
                        files,
                        q92.i(match, detail, kotlinx.serialization.builtins.MapSerializer(strings, j12.Companion.serializer()), row.c),
                        q92.i(match, detail, kotlinx.serialization.builtins.MapSerializer(strings, io2.Companion.serializer()), row.d),
                        q92.i(match, detail, kotlinx.serialization.builtins.MapSerializer(strings, vz1.Companion.serializer()), row.e),
                        s92.d(codec, if (rest.isEmpty()) null else rest),
                        roomId,
                        messageId
                    )
                    rest.isEmpty()
                }
            }
        }
    }
}
