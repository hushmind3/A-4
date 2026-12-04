package defpackage

import java.util.ArrayList
import java.util.HashSet

/**
 * APK Java: src/sources/defpackage/c82.java
 * APK Smali: apktool/smali_classes2/c82.smali
 *
 * Chat mirror query callback: source constructors and all cases 0,1,2,3,
 * default are transcribed without changing the SQL, close order or results.
 */
class c82(
    @JvmField val b: q92?,
    @JvmField val c: String?,
    @JvmField val a: Int
) : kotlin.Function1<Any?, Any?> {
    constructor(store: q92?, roomId: String?) : this(store, roomId, 2)

    override fun invoke(input: Any?): Any? {
        val roomId = c
        val store = b

        return when (a) {
            0 -> {
                val transaction = (input as brb?)!!
                store!!
                q92.n(transaction, roomId)
                transaction.a(
                    "rooms", roomId,
                    "UPDATE rooms SET hidden_seq = max(\n    hidden_seq, cursor_seq, last_seq,\n    coalesce((SELECT max(seq) FROM messages WHERE room_id = ?), 0))\nWHERE room_id = ?",
                    roomId, roomId
                )
                transaction.a(
                    "hidden_parts", roomId,
                    "INSERT OR IGNORE INTO hidden_parts (room_id, message_id, part) SELECT room_id, id, 0 FROM messages WHERE room_id = ? AND seq IS NULL",
                    roomId
                )
                s92.i(transaction.a, "SELECT hidden_seq FROM rooms WHERE room_id = ?", roomId) ?: 0
            }
            1 -> {
                val transaction = (input as brb?)!!
                store!!
                q92.l(transaction, roomId)
                Unit
            }
            2 -> {
                val database = (input as bo9?)!!
                @Suppress("UNCHECKED_CAST")
                (s92.h(
                    database,
                    "SELECT * FROM messages WHERE room_id = ? AND origin = 'send' AND seq IS NULL ORDER BY local_order",
                    arrayOf(roomId),
                    q82(store, 11)
                ) as ArrayList<*>?)
            }
            3 -> {
                val database = (input as bo9?)!!
                store!!
                val query = database.t0(
                    "SELECT * FROM messages\nWHERE room_id = ? AND (attachments IS NOT NULL OR kind = 'agent_request'\n    OR (kind = 'assistant'\n        AND (inline_images IS NOT NULL OR text LIKE '%](attachments/%')))\nORDER BY COALESCE(seq, send_after_seq), (seq IS NULL), local_order"
                )
                try {
                    s92.a(query, arrayOf(roomId))
                    val row = th3(query)
                    val messages = ArrayList<f72>()
                    while (row.a.p0()) {
                        messages.add(s92.e(row))
                    }
                    MirrorSqlExecutor.closeFinally(query, null)

                    val seen = HashSet<String>()
                    val archive = ArrayList<os1>()
                    val senders = ArrayList<String>()
                    for (message in messages) {
                        val userId = message.e!!.y?.a
                        if (userId != null) {
                            senders.add(userId)
                        }
                    }
                    val profiles = q92.u(database, senders)

                    for (entry in messages) {
                        val message = entry.e!!
                        val role = message.a
                        val isOwnUser = role == "user" && message.x == false
                        var sender = message.y
                        val isUser = role == "user" && !isOwnUser
                        val at = message.d
                        val senderName: String? =
                            if (isOwnUser) {
                                // Original co2.j field read is retained.
                                val originalPhotoKinds = co2.j
                                if (sender != null) {
                                    val replacement = profiles[sender.a] as qd2?
                                    if (replacement != null) sender = replacement
                                }
                                MirrorSenderLabel.display(sender?.b, sender?.c, w16.Z.a())
                            } else null

                        val origin = nb2(at, senderName, isUser)
                        val compiled = fle.d(message)
                        val photos: List<pa2> =
                            if (compiled == null) {
                                emptyList()
                            } else {
                                val gathered = ArrayList<pa2>()
                                for (column in az1.c(compiled)) {
                                    gathered.addAll((column as dt1).b)
                                }
                                ArrayList(gathered).apply {
                                    // Original cz1.k contains ChatPhoto values; preserve cast failures.
                                    @Suppress("UNCHECKED_CAST")
                                    addAll(compiled.k as List<pa2>)
                                }
                            }
                        for (photo in photos) {
                            if (seen.add(photo.a)) {
                                archive.add(os1(photo, origin))
                            }
                        }
                    }
                    archive
                } catch (failure: Throwable) {
                    MirrorSqlExecutor.closeFinally(query, failure)
                    throw failure
                }
            }
            else -> {
                val database = (input as bo9?)!!
                store!!
                @Suppress("UNCHECKED_CAST")
                (s92.h(
                    database,
                    "SELECT * FROM messages\nWHERE room_id = ? AND (attachments IS NOT NULL OR files IS NOT NULL\n    OR pages IS NOT NULL OR kind = 'agent_request'\n    OR (kind = 'assistant' AND (inline_images IS NOT NULL\n        OR inline_files IS NOT NULL OR inline_pages IS NOT NULL\n        OR text LIKE '%](attachments/%')))\nORDER BY at DESC, (seq IS NULL) DESC, seq DESC, local_order DESC",
                    arrayOf(roomId),
                    q82(5)
                ) as List<*>?)
            }
        }
    }
}
