package defpackage

import java.util.ArrayList
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import java.util.concurrent.CancellationException
import com.pickle.client.protocol.account.AccountApiRequestError

/**
 * PARTIAL restoration of original nz9. Sources:
 * src/sources/defpackage/nz9.java and apktool/smali_classes2/nz9.smali.
 *
 * All 121 action registry entries, their callback classes and discriminator
 * numbers are restored exactly. Original c is transcribed below; Compose a/b and suspending f
 * remain unported and MUST NOT be claimed completed.
 */
abstract class nz9 {
    companion object {
        /** Original c / zy9: action result projection and request-error mapping. */
        @JvmStatic fun c(action: Function1<Any?, Any?>?, completion: lc3<*>?): Any? {
            val state = if (completion is zy9 && (completion.b and Int.MIN_VALUE) != 0) {
                completion.apply { b -= Int.MIN_VALUE }
            } else zy9(completion)
            var result = state.a
            try {
                when (state.b) {
                    0 -> {
                        CoroutineResultAbi.throwOnFailure(result)
                        state.b = 1
                        result = action!!.invoke(state)
                        if (result === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) return result
                    }
                    1 -> CoroutineResultAbi.throwOnFailure(result)
                    else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
                val fields = result as Map<*, *>
                if (fields.isEmpty()) return zx5.e
                val projected = LinkedHashMap<Any?, JsonElement>()
                for ((key, value) in fields) projected[key] = (value as v96).g()
                return e2f.y(projected)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (failure: Exception) {
                return e2f.n((failure as? AccountApiRequestError)?.a ?: "transport")
            }
        }

        @JvmField val a: androidx.compose.runtime.ProvidableCompositionLocal<Any?> = androidx.compose.runtime.staticCompositionLocalOf(ok9(9))
        @JvmField val b: zx5 = e2f.n("invalid_params")
        @JvmField val c: zx5 = e2f.n("unhandled_kind")
        @JvmField val d: v89 = v89("^[0-9A-F]{6}$")
        @JvmField val e = setOf("hidden", "small", "normal", "large", "xlarge")
        @JvmField val f = java.util.Arrays.asList("share_strangers", "share_friends", "map_visibility", "disclosure_default_invited", "disclosure_default_address_book", "disclosure_default_unknown")
        @JvmField val g = setOf("up", "down")
        @JvmField val h = y87().apply { put("character_say", i48(4, null)) }.b()
        @JvmField val i = buildHandlers()

        private fun buildHandlers(): y87 {
            val result = y87()
            result.put("request_handoff", fz9(3, null, 12))
            result.put("cancel_handoff", fz9(3, null, 20))
            result.put("end_phone_call", fz9(3, null, 23))
            result.put("acknowledge_handoff_result", kz9(3, null, 4))
            result.put("create_scheduled_action", kz9(3, null, 15))
            result.put("delete_scheduled_action", kz9(3, null, 23))
            result.put("toggle_scheduled_action", lz9(3, null, 0))
            result.put("memory_archive_now", cz9(3, null, 5))
            result.put("bgm_command", lz9(3, null, 15))
            result.put("charge_energy", hz9(3, null, 0))
            result.put("credit_ticket_use", fz9(3, null, 8))
            result.put("credit_ticket_auto_use", fz9(3, null, 10))
            result.put("credit_balance_use", cz9(3, null, 2))
            result.put("credit_settings", fz9(3, null, 11))
            result.put("mark_seen", jz9(3, null, 0))
            result.put("redraw_color_combo", hz9(3, null, 1))
            result.put("set_color_combo", jz9(3, null, 1))
            result.put("level_up_character", hz9(3, null, 2))
            result.put("level_down_character", hz9(3, null, 3))
            result.put("preview_character_voice", fz9(3, null, 13))
            result.put("welcome_chat_now", cz9(3, null, 3))
            result.put("start_focus_session", bz9(3, null, 5))
            result.put("edit_episode", fz9(3, null, 14))
            result.put("delete_episode", fz9(3, null, 15))
            result.put("profile_update", fz9(3, null, 16))
            result.put("profile_link_update", fz9(3, null, 17))
            result.put("profile_phone_request", fz9(3, null, 18))
            result.put("profile_phone_verify", fz9(3, null, 19))
            result.put("profile_photo_delete", cz9(3, null, 4))
            result.put("region_waitlist_join", fz9(3, null, 21))
            result.put("invite_code_use", fz9(3, null, 22))
            result.put("onboarding_consents", a91(3, null, 4))
            result.put("onboarding_region_check", a91(3, null, 5))
            result.put("invite_waitlist_join", a91(3, null, 6))
            result.put("invite_code_claim", a91(3, null, 7))
            result.put("onboarding_complete", a91(3, null, 8))
            result.put("bio_generate", a91(3, null, 9))
            result.put("x_bio_read", a91(3, null, 10))
            result.put("onboarding_bio_continue", a91(3, null, 11))
            result.put("vault_put_login", fz9(3, null, 24))
            result.put("vault_delete_login", fz9(3, null, 25))
            result.put("vault_put_address", fz9(3, null, 26))
            result.put("vault_delete_address", fz9(3, null, 27))
            result.put("vault_put_phone", fz9(3, null, 28))
            result.put("vault_delete_phone", fz9(3, null, 29))
            result.put("vault_put_payment_card", kz9(3, null, 0))
            result.put("vault_delete_payment_card", kz9(3, null, 1))
            result.put("save_character_name", kz9(3, null, 2))
            result.put("save_character_voice", kz9(3, null, 3))
            result.put("save_character_settings", kz9(3, null, 5))
            result.put("set_character_body", kz9(3, null, 6))
            result.put("select_character_avatar", kz9(3, null, 7))
            result.put("delete_character_avatar", kz9(3, null, 8))
            result.put("save_connection_sharing", kz9(3, null, 9))
            result.put("save_connection_permission", kz9(3, null, 10))
            result.put("save_clone_brief", kz9(3, null, 11))
            result.put("save_notification_settings", kz9(3, null, 12))
            result.put("review_submission_submit", kz9(3, null, 13))
            result.put("user_report", kz9(3, null, 14))
            result.put("offer_like", kz9(3, null, 16))
            result.put("offer_reject", kz9(3, null, 17))
            result.put("offer_reject_undo", kz9(3, null, 18))
            result.put("offer_seen", bz9(3, null, 6))
            result.put("set_guide_dismissed", bz9(3, null, 7))
            result.put("set_language", bz9(3, null, 8))
            result.put("hide_room_messages", kz9(3, null, 19))
            result.put("set_room_notifications", kz9(3, null, 20))
            result.put("set_room_pinned", kz9(3, null, 21))
            result.put("leave_room", kz9(3, null, 22))
            result.put("open_character_room_with_draft", bz9(3, null, 9))
            result.put("open_direct_room", kz9(3, null, 24))
            result.put("open_character_direct_room", kz9(3, null, 25))
            result.put("user_chat_request_send", kz9(3, null, 26))
            result.put("chat_request_accept", kz9(3, null, 27))
            result.put("chat_request_decline", kz9(3, null, 28))
            result.put("set_device_preference", bz9(3, null, 10))
            result.put("home_widget_add", iz9(3, null, 1))
            result.put("request_store_review", kz9(3, null, 29))
            result.put("set_appearance", bz9(3, null, 11))
            result.put("copy_text", bz9(3, null, 12))
            result.put("open_chat_file", lz9(3, null, 1))
            result.put("share_chat_file", lz9(3, null, 2))
            result.put("save_chat_file", lz9(3, null, 3))
            result.put("copy_chat_file", lz9(3, null, 4))
            result.put("open_chat_file_message", bz9(3, null, 13))
            result.put("account_market_update", lz9(3, null, 5))
            result.put("account_consents", lz9(3, null, 6))
            result.put("extra_conversation_rename", lz9(3, null, 7))
            result.put("extra_conversation_store", lz9(3, null, 8))
            result.put("extra_conversation_delete", lz9(3, null, 9))
            result.put("profile_photo_take", cz9(3, null, 6))
            result.put("profile_photo_choose", cz9(3, null, 7))
            result.put("friend_request_send", lz9(3, null, 10))
            result.put("friend_request_accept", lz9(3, null, 11))
            result.put("friend_request_decline", lz9(3, null, 12))
            result.put("activity_seen", cz9(3, null, 8))
            result.put("friend_remove", lz9(3, null, 13))
            result.put("friend_block", mz9(3, null))
            result.put("friend_unblock", lz9(3, null, 14))
            result.put("share_profile_link", bz9(3, null, 0))
            result.put("share_invite_link", qz(result, null, 5))
            result.put("share_screenshot", x06(3, null, 1))
            result.put("invite_contact", x06(3, null, 2))
            result.put("contacts_match", cz9(3, null, 0))
            result.put("contacts_sync", cz9(3, null, 1))
            result.put("contact_save", fz9(3, null, 0))
            result.put("contact_delete", fz9(3, null, 1))
            result.put("contact_group_save", fz9(3, null, 2))
            result.put("contact_group_delete", fz9(3, null, 3))
            result.put("contact_group_move", fz9(3, null, 4))
            result.put("contacts_candidate_query", bz9(3, null, 1))
            result.put("storekit_reload", iz9(3, null, 0))
            result.put("dismiss_contact_match", bz9(3, null, 2))
            result.put("dismiss_contact_candidate", bz9(3, null, 3))
            result.put("user_search", fz9(3, null, 5))
            result.put("user_lookup", fz9(3, null, 6))
            result.put("save_friend_settings", fz9(3, null, 7))
            result.put("offer_accept", bz9(3, null, 4))
            result.put("scan_friend_qr", qz(result, null, 6))
            result.put("issue_report", fz9(3, null, 9))
            return result.b()
        }

        @JvmStatic fun d(result: kcb): zx5 =
            if (result.a()) zx5.e else e2f.n(result.b ?: "failed")

        @JvmStatic fun e(key: String, values: Map<*, *>): Boolean? {
            val v = values[key] as? JsonPrimitive ?: return null
            if (v.isString) return null
            return when {
                v.content.equals("true", ignoreCase = true) -> true
                v.content.equals("false", ignoreCase = true) -> false
                else -> null
            }
        }

        @JvmStatic fun g(fallback: String, values: Map<*, *>): String {
            val message = k("message", values)
            return if (message.isNullOrEmpty()) fallback else "$message $fallback"
        }

        @JvmStatic fun h(key: String, values: Map<*, *>): Double? {
            val v = values[key] as? JsonPrimitive ?: return null
            if (v.isString) return null
            return v.content.toDoubleOrNull()
        }

        @JvmStatic fun i(code: String?): zx5 =
            if (code == null) zx5.e else e2f.n(code)

        @JvmStatic fun j(code: ova): zx5 =
            when (code.ordinal) {
                0 -> zx5.e
                1 -> b
                2 -> e2f.n("transport")
                else -> throw NoWhenBranchMatchedException()
            }

        @JvmStatic fun k(key: String, values: Map<*, *>): String? {
            val v = values[key] as? JsonPrimitive ?: return null
            return if (v.isString) v.content else null
        }

        @JvmStatic fun l(key: String, values: Map<*, *>): ArrayList<String>? {
            val v = values[key] as? JsonArray ?: return null
            val r = ArrayList<String>()
            for (entry in v) {
                val value = entry as? JsonPrimitive
                if (value != null && value.isString) r.add(value.content)
            }
            return r
        }
    }
}
