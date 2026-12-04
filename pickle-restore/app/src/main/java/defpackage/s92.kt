package defpackage

import java.time.Instant
import java.time.LocalDateTime
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.util.ArrayList
import kotlin.Function1
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.MapSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.longOrNull

/** Original src/sources/defpackage/s92.java: database bind and message reconstruction paths. */
abstract class s92 {
    // Only the app-owned six-field constructor of the R8-mixed qq9 is used here.
    private class SystemEvent(val a: String, val b: qd2?, val c: qd2?,
                              val d: String?, val e: List<Int>?, val f: String?)

    companion object {
        @JvmField val a = MapSerializer(String.serializer(), String.serializer())
        @JvmField val b = MapSerializer(String.serializer(), cb0.serializer())
        @JvmField val c = setOf("rooms", "messages", "reactions", "reaction_overlay",
            "card_states", "card_answer_overlay", "hidden_parts", "profiles")
        @JvmField val d = setOf("rooms", "messages", "pushed_messages", "hidden_parts", "profiles")

        @JvmStatic fun a(cursor: ho9, args: Array<out Any?>) {
            var i = 0
            while (i < args.size) {
                val obj = args[i]
                i++
                when (obj) {
                    null -> cursor.X(i)
                    is String -> cursor.v(i, obj)
                    is Long -> cursor.y(i, obj)
                    is Int -> cursor.y(i, obj.toLong())
                    is Double -> cursor.m(i, obj)
                    is Float -> cursor.m(i, obj.toDouble())
                    is Boolean -> cursor.y(i, if (obj) 1L else 0L)
                    is ByteArray -> cursor.Q(obj, i)
                    else -> {
                        throw IllegalArgumentException("unsupported bind " + obj::class)
                    }
                }
            }
        }

        @JvmStatic fun <T> b(raw: String?, serializer: KSerializer<T>): T? {
            if (raw == null) return null
            return try { ko2.a.decodeFromString(serializer, raw) } catch (error: Throwable) { null }
        }

        @JvmStatic fun c(fields: JsonObject, json: Json, name: String): qd2? {
            val raw = fields[name] as? JsonObject ?: return null
            return try { json.decodeFromJsonElement(qd2.serializer(), raw) }
            catch (error: Throwable) { null }
        }

        @Suppress("UNCHECKED_CAST")
        @JvmStatic fun d(serializer: KSerializer<*>, value: Any?): String? =
            if (value != null) ko2.a.encodeToString(serializer as KSerializer<Any>, value) else null

        @JvmStatic fun e(row: th3): f72 {
            val systemText = row.f("system")
            val event: SystemEvent? = if (systemText == null) null else {
                val system = try { ko2.a.parseToJsonElement(systemText) as JsonObject }
                    catch (error: Throwable) { null }
                val eventType = (system?.get("event") as? JsonPrimitive)?.contentOrNull
                if (system == null || eventType == null) null else {
                    val actor = c(system, ko2.a, "actor")
                    val target = c(system, ko2.a, "target")
                    val title = (system["title"] as? JsonPrimitive)?.contentOrNull
                    val seqs: List<Int>? = try {
                        // Non-primitive elements invalidate the list; invalid numbers are skipped.
                        (system["input_seqs"] as JsonArray?)?.mapNotNull { element ->
                            val sequence = (element as JsonPrimitive).longOrNull
                            sequence?.takeIf { it in Int.MIN_VALUE.toLong()..Int.MAX_VALUE.toLong() }?.toInt()
                        }
                    } catch (error: Throwable) { null }
                    val reason = (system["reason"] as? JsonPrimitive)?.contentOrNull
                    SystemEvent(eventType, actor, target, title, seqs, reason)
                }
            }

            val kind = row.f("kind") ?: ""
            val id = row.f("id") ?: ""
            val text = row.f("text")
            val timestamp = row.b("at") ?: 0.0
            val sequence = row.d("seq")
            val channel = row.f("channel")
            val str = String.serializer()
            val attachments = b(row.f("attachments"), ListSerializer(str))
            val files = b(row.f("files"), ListSerializer(str))
            val pages = b(row.f("pages"), ListSerializer(da2.serializer()))
            val parts = b(row.f("parts"), ListSerializer(Int.serializer()))
            val replyTo = b(row.f("reply_to"), gf2.Companion.serializer())
            val duration = row.b("duration_s")?.toInt()
            val request = b(row.f("request"), bh.Companion.serializer())
            val path = row.f("path")
            val title = event?.d ?: row.f("title")
            val inlineImages = b(row.f("inline_images"), a)
            val inlineFiles = b(row.f("inline_files"), a)
            val inlinePages = b(row.f("inline_pages"), MapSerializer(str, da2.Companion.serializer()))
            val references = b(row.f("app_references"), a)
            val cardText = row.f("app_reference_cards")
            val cards = if (cardText != null) q96.b(cardText)?.d() else null
            val imageMeta = b(row.f("image_meta"), MapSerializer(str, j12.Companion.serializer()))
            val fileMeta = b(row.f("file_meta"), MapSerializer(str, vz1.Companion.serializer()))
            val videoMeta = b(row.f("video_meta"), MapSerializer(str, io2.Companion.serializer()))
            val mine = row.e("mine")?.let { it != 0L }

            val message = sm2(kind, id, text, timestamp, sequence, channel,
                attachments, files, pages, parts, replyTo, duration, request, path, title,
                inlineImages, inlineFiles, inlinePages, references, cards, imageMeta, fileMeta,
                videoMeta, mine,
                b(row.f("sender"), qd2.Companion.serializer()),
                event?.a,
                event?.b,
                event?.c,
                event?.e,
                event?.f,
                b(row.f("input_context"), tl2.Companion.serializer()),
                b(row.f("notice"), fo2.Companion.serializer()),
                b(row.f("disclosure"), a))

            val order = row.e("local_order") ?: 0L
            val originName = row.f("origin")
            var origin: g72? = null
            for (option in g72.g) {
                if (option.a == originName) {
                    origin = option
                    break
                }
            }
            return f72(order, origin ?: g72.SYNC, row.f("send_state"), row.f("send_error"), message)
        }

        @JvmStatic fun f(cursor: th3): ArrayList<f72> {
            val messages = ArrayList<f72>()
            while (cursor.a.p0()) messages.add(e(cursor))
            return messages
        }

        @JvmStatic fun g(raw: String): Double? {
            val value = raw.trim()
            if (value.isEmpty()) return null
            val offset: Instant? = try { OffsetDateTime.parse(value).toInstant() }
            catch (error: Throwable) { null }
            val instant: Instant? = offset ?: try { Instant.parse(value) }
            catch (error: Throwable) { null }
            val resolved: Instant? = instant ?: try { LocalDateTime.parse(value).toInstant(ZoneOffset.UTC) }
            catch (error: Throwable) { null }
            return resolved?.let { it.epochSecond + (it.nano.toDouble() / 1.0E9) }
        }

        // Preserve the original primary failure and suppress a close failure.
        private fun closeFinally(cursor: AutoCloseable, cause: Throwable?) {
            if (cause == null) cursor.close()
            else try { cursor.close() } catch (closeError: Throwable) {
                if (cause !== closeError) cause.addSuppressed(closeError)
            }
        }

        @JvmStatic fun h(db: bo9, statement: String, args: Array<out Any?>, callback: Function1<Any?, Any?>): Any? {
            val cursor = db.t0(statement)
            try {
                a(cursor, args)
                val output = callback.invoke(th3(cursor))
                closeFinally(cursor, null)
                return output
            } catch (error: Throwable) {
                try { throw error }
                catch (original: Throwable) {
                    closeFinally(cursor, error)
                    throw original
                }
            }
        }

        @JvmStatic fun i(db: bo9, statement: String, vararg args: Any?): Int? {
            val cursor = db.t0(statement)
            try {
                a(cursor, args)
                val value = if (!cursor.p0() || cursor.isNull(0)) null else cursor.getLong(0).toInt()
                closeFinally(cursor, null)
                return value
            } catch (error: Throwable) {
                try { throw error }
                catch (original: Throwable) {
                    closeFinally(cursor, error)
                    throw original
                }
            }
        }

        @JvmStatic fun j(db: bo9, statement: String, vararg args: Any?): String? {
            val cursor = db.t0(statement)
            try {
                a(cursor, args)
                val value = if (!cursor.p0() || cursor.isNull(0)) null else cursor.S(0)
                closeFinally(cursor, null)
                return value
            } catch (error: Throwable) {
                try { throw error }
                catch (original: Throwable) {
                    closeFinally(cursor, error)
                    throw original
                }
            }
        }

        @JvmStatic fun k(db: bo9, statement: String, vararg args: Any?): Int {
            val cursor = db.t0(statement)
            try {
                a(cursor, args)
                cursor.p0()
                closeFinally(cursor, null)
                val changes = db.t0("SELECT changes()")
                try {
                    val output = if (changes.p0()) changes.getLong(0).toInt() else 0
                    closeFinally(changes, null)
                    return output
                } catch (error: Throwable) {
                    try { throw error }
                    catch (original: Throwable) {
                        closeFinally(changes, error)
                        throw original
                    }
                }
            } catch (error: Throwable) {
                try { throw error }
                catch (original: Throwable) {
                    closeFinally(cursor, error)
                    throw original
                }
            }
        }
    }
}
