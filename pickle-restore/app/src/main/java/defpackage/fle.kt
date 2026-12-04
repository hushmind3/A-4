package defpackage

import android.view.KeyEvent
import java.util.ArrayList
import java.util.LinkedHashMap
import kotlin.Function1
/**
 * Original: src/sources/defpackage/fle.java
 * Conversation text normalization, attachments and wire-message projection.
 */
abstract class fle {
    companion object {
        @JvmField val a: ub6 = ub6(0)

        @JvmStatic fun a(input: String): String {
            var text = input
            if (text.contains("<bubble>") || text.contains("</bubble>")) {
                val sections = ArrayList<String>()
                val matcher = r32.d.findAll(text).iterator()
                var start = 0
                while (matcher.hasNext()) {
                    val token = matcher.next()
                    val segment = text.substring(start, token.range.first).trim()
                    if (segment.isNotEmpty()) sections.add(segment)
                    start = token.range.last + 1
                }
                val trailing = text.substring(start).trim()
                if (trailing.isNotEmpty()) sections.add(trailing)
                text = sections.joinToString("\n\n")
            }
            if (text.contains('<') || text.contains('[')) {
                val parsed = ChatMarkdownFenceTracker()
                val lines = ArrayList<String>()
                for (line in text.split("\n")) {
                    var current = line as String
                    val hadEmptyStack = parsed.a.isEmpty()
                    val balanced = parsed.b(current) != null
                    if (hadEmptyStack && !balanced) {
                        val transformer: (String) -> String = ChatLinkMarkupSanitizer::sanitize
                        if (current.contains('`')) {
                            val chars = current.toCharArray()
                            val converted = StringBuilder()
                            val plain = StringBuilder()
                            var cursor = 0
                            while (cursor < chars.size) {
                                val ch = chars[cursor]
                                if (ch == '\\' && cursor + 1 < chars.size) {
                                    plain.append(ch)
                                    plain.append(chars[cursor + 1])
                                    cursor += 2
                                    continue
                                }
                                if (ch != '`') {
                                    plain.append(ch)
                                    cursor++
                                    continue
                                }
                                var closeOfOpening = cursor
                                while (closeOfOpening < chars.size && chars[closeOfOpening] == '`') closeOfOpening++
                                val count = closeOfOpening - cursor
                                var next = closeOfOpening
                                var ending: Int? = null
                                while (next < chars.size) {
                                    if (chars[next] != '`') {
                                        next++
                                        continue
                                    }
                                    var end = next
                                    while (end < chars.size && chars[end] == '`') end++
                                    if (end - next == count) {
                                        ending = end
                                        break
                                    }
                                    next = end
                                }
                                if (ending == null) {
                                    plain.append(chars, cursor, count)
                                    cursor = closeOfOpening
                                } else {
                                    converted.append(transformer.invoke(plain.toString()) as String)
                                    converted.append(chars, cursor, ending - cursor)
                                    plain.setLength(0)
                                    cursor = ending
                                }
                            }
                            converted.append(transformer.invoke(plain.toString()) as String)
                            current = converted.toString()
                        } else {
                            current = transformer.invoke(current) as String
                        }
                    }
                    lines.add(current)
                }
                text = lines.joinToString("\n")
            }
            return text.trim()
        }

        @JvmStatic fun b(input: String): String {
            val lines = input.split("\n")
            val output = ArrayList<String>()
            for (element in lines) {
                val item = element as String
                val trimmed = item.trim(' ')
                if (!trimmed.startsWith("[file attached: ") || !trimmed.endsWith("]")) {
                    output.add(item)
                }
            }
            return output.joinToString("\n").trim()
        }

        @JvmStatic fun c(
            value: f72, parts: List<*>?, pending: hn2?, running: d72?, hidden: Set<*>?
        ): cz1? {
            val original = d(requireNotNull(value.e) { "Chat mirror row missing wire message" }) ?: return null
            val next = cz1.a(original, null, null, null, parts, hidden, null, null, null,
                null, value.b, value.c, value.d, -100663297, 49)
            if (next.b != bz1.AGENT_REQUEST) return next
            val status = if (running != null) running.b else if (pending != null) pending.c else "pending"
            val message = running?.c ?: pending?.d
            val children = running?.d ?: pending?.f ?: emptyList<Any?>()
            return cz1.a(next, null, null, null, null, null, status, message,
                children, pending?.e, null, null, null, 536870911, 62)
        }

        @JvmStatic fun d(message: sm2): cz1? {
            val kindName = message.a
            val kind: bz1 = bz1.X.firstOrNull { it.a == kindName } ?: return null
            val time = message.d
            val id = message.b
            val sequence = message.e
            val channel = message.f
            val segments = message.j
            val origin = message.o
            val empty = emptyList<Any?>()

            when (kind.ordinal) {
                0, 1 -> {
                    val notice = message.notice
                    val assistant = kind == bz1.ASSISTANT
                    if (assistant && notice != null && co2.l.contains(notice.a)) {
                        return cz1(id, bz1.SYSTEM, "", time, 0, null, null,
                            co2(notice.a, null, null, null, null, null, notice.e ?: "",
                                notice.d ?: 0, notice.g ?: "", 60),
                            sequence, "chat", null, null, null, null, null, null, null, null,
                            null, null, null, null, null, null, null, -912, 63)
                    }
                    val raw = message.c ?: ""
                    val withBreaks = java.util.Objects.equals(channel, "chat") || segments != null
                    val content = if (!assistant) b(raw)
                        else if (withBreaks) a(raw)
                        else {
                            val stripped = VoiceMarkupSanitizer.strip(raw)
                            if (!stripped.contains("  ")) stripped.trim()
                            else r32.g.replace(stripped, " ").trim()
                        }

                    val imageMeta = message.u ?: emptyMap()
                    val imageSources = message.g ?: empty
                    val images = ArrayList<Any?>(imageSources.size)
                    for (image in imageSources) images.add(ChatPhotoMetadata.image(image as String, imageMeta[image] as j12?))

                    val fileMeta = message.v ?: emptyMap()
                    val videoMeta = message.w ?: emptyMap()
                    val fileSources = message.h ?: empty
                    val attachments = ArrayList<Any?>(fileSources.size)
                    for (filename in fileSources) {
                        val name = filename as String
                        attachments.add(ChatPhotoMetadata.file(name, fileMeta[name] as vz1?, videoMeta[name] as io2?))
                    }
                    val pages = message.i ?: empty
                    if (content.isEmpty() && images.isEmpty() && attachments.isEmpty() &&
                        pages.isEmpty() && message.k == null) return null

                    val kindChannel = channel ?: "voice"
                    val lines = if (assistant && segments != null) g(raw, segments) else null
                    val inlineImages = if (assistant) message.p ?: emptyMap() else emptyMap()
                    val inlineFileIds: Map<Any?, Any?> = if (assistant) {
                        val keys = message.q ?: emptyMap()
                        val translated = LinkedHashMap<Any?, Any?>(ChatPhotoMetadata.mapCapacity(keys.size))
                        for ((key, value) in keys) {
                            val filename = value as String
                            translated[key] = ChatPhotoMetadata.file(filename,
                                fileMeta[filename] as vz1?, videoMeta[filename] as io2?)
                        }
                        translated
                    } else emptyMap()
                    val inlinePages = if (assistant) message.r ?: emptyMap() else emptyMap()
                    val inlineRefs = if (assistant) message.s ?: emptyMap() else emptyMap()
                    val inlineCards = if (assistant) message.t ?: emptyMap() else emptyMap()

                    return cz1(id, kind, content, time, 0, message.x, message.y,
                        null, sequence, kindChannel, images, attachments, pages, lines,
                        inlineImages, inlineFileIds, inlinePages, inlineRefs, inlineCards,
                        if (assistant) imageMeta else emptyMap(),
                        if (assistant) message.disclosure else null, message.k,
                        if (kind == bz1.USER) message.context else null, null, null, -8388464, 63)
                }
                2 -> return cz1(id, kind, "", time, message.l ?: 0,
                    null, null, null, sequence, "voice", null, null, null, null,
                    null, null, null, null, null, null, null, null, null, null, null,
                    -800, 63)
                3 -> {
                    val request = message.m ?: return null
                    val sources = request.j ?: empty
                    val entries = ArrayList<pa2>(sources.size)
                    for (source in sources) {
                        entries.add(pa2(source as String, null, null, null, false,
                            null, null, null, null, 510))
                    }
                    return cz1(id, kind, "", time, 0, null, null, null,
                        sequence, "chat", entries, null, null, null, null, null, null,
                        null, null, null, null, null, null, request, null, -268437264, 63)
                }
                4 -> {
                    val path = message.n
                    if (path != null && origin != null) {
                        return cz1(id, kind, "", time, 0, null, null, null,
                            sequence, channel ?: "voice", null, null, null, null,
                            null, null, null, null, null, null, null, null, null, null,
                            u5b(path, origin), -784, 47)
                    }
                }
                5 -> {
                    val label = message.z
                    if (label != null && co2.j.contains(label) &&
                        (message.actor != null || co2.k.contains(label))) {
                        return cz1(id, kind, "", time, 0, null, null,
                            co2(label, message.actor, message.target, origin ?: "",
                                message.inputSeqs ?: empty, message.reason ?: "",
                                null, 0, null, 448),
                            sequence, "chat", null, null, null, null, null, null, null,
                            null, null, null, null, message.k, null, null, null,
                            -2098064, 63)
                    }
                }
                else -> throw NoWhenBranchMatchedException()
            }
            return null
        }

        @JvmStatic fun e(key: Int, event: KeyEvent): Boolean =
            event.keyCode == key

        @JvmStatic fun f(callback: q75, owner: Function1<Any?, Any?>): ss9 {
            // Original fle.f: the x53(2, ...) list-saver validation, expressed
            // with the installed Compose SaverScope instead of internal tr9/xr9.
            val decorator: q75 = { scope, value ->
                @Suppress("UNCHECKED_CAST")
                val list = callback.invoke(scope, value) as List<Any?>
                val saverScope = scope as androidx.compose.runtime.saveable.SaverScope
                for ((index, item) in list.withIndex()) {
                    if (item != null && !saverScope.canBeSaved(item)) {
                        throw IllegalArgumentException("item at index $index can't be saved: $item")
                    }
                }
                if (list.isEmpty()) null else ArrayList(list)
            }
            return ss9(decorator, owner)
        }

        @JvmStatic fun g(input: String, separators: List<*>): ArrayList<String> {
            val count = input.length
            val positions: List<Int> = if (separators.isEmpty()) {
                listOf(0)
            } else {
                ArrayList<Int>(separators.size).also { results ->
                    for (item in separators) {
                        results.add(maxOf(0, minOf((item as Number).toInt(), count)))
                    }
                }
            }
            val sorted = ArrayList<Int>(positions)
            var index = 1
            while (index < sorted.size) {
                if (sorted[index] < sorted[index - 1]) sorted[index] = sorted[index - 1]
                index++
            }
            val result = ArrayList<String>(10)
            for (startIndex in sorted.indices) {
                val from = sorted[startIndex]
                val to = if (startIndex + 1 < sorted.size) sorted[startIndex + 1] else count
                result.add(if (from < to) a(input.substring(from, to)) else "")
            }
            return result
        }
    }
}
