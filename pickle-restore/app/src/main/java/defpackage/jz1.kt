package defpackage

import kotlinx.serialization.json.JsonObject

/**
 * src/sources/defpackage/jz1.java, verified against jz1.smali.
 * All eight recognized message kinds, envelope validity, and source serializer are retained.
 */
abstract class jz1 {
    companion object {
        @JvmField val a: Set<String> = setOf("member_added", "member_removed", "room_renamed")

        @JvmStatic fun a(key: String, fields: Map<String, v96>): List<String> =
            fields[key]?.b()?.mapNotNull { it.e() } ?: emptyList()

        @JvmStatic fun b(record: wy0, message: sm2?): p22? {
            @Suppress("UNCHECKED_CAST")
            val fields = record.c as Map<String, v96>
            val kind = fields["kind"]?.e() ?: return null
            val seq = fields["seq"]?.c()?.toInt()
            var element: ln2? = null

            if (seq != null) {
                when (kind) {
                    "agent_request_state" -> {
                        val id = fields["id"]?.e()
                        val state = fields["state"]?.e()
                        if (id != null && state != null) {
                            val ids = fields["option_ids"]?.b()?.mapNotNull { it.e() }
                            // Original ko2.a uses the configured wire serializer and returns
                            // null on decode errors. Do not substitute Json.Default.
                            val payload = (record.b as JsonObject)["answer_message"]
                            val answer = payload?.let {
                                ko2.a(sm2.serializer(), it) as? sm2
                            }
                            element = in2(hn2(seq, id, state, fields["option_id"]?.e(),
                                fields["screenshot"]?.e(), ids, answer))
                        }
                    }
                    "reaction" -> {
                        val targetId = fields["target_id"]?.e()
                        val actor = fields["actor"]?.e()
                        val emoji = fields["emoji"]?.e()
                        val at = fields["at"]?.c()
                        if (targetId != null && actor != null && emoji != null && at != null) {
                            element = kn2(ao2(seq, targetId,
                                fields["part"]?.c()?.toInt() ?: 0, actor, emoji, at))
                        }
                    }
                    "assistant", "agent_request", "user", "call", "system", "subagent" -> {
                        if (message != null && message.a == kind) {
                            val valid = when (kind) {
                                "subagent" -> message.n != null && message.o != null
                                "agent_request" -> message.m != null
                                "system" -> {
                                    val event = message.z
                                    event == "chat_response_interrupted" ||
                                        event == "social_departure" ||
                                        event !in a || message.actor != null
                                }
                                else -> true
                            }
                            if (valid) element = jn2(message)
                        }
                    }
                }
            }
            return p22(kind, fields["channel"]?.e(), seq, element,
                fields["prev_seq"]?.c()?.toInt())
        }
    }
}
