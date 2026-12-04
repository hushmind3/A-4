package defpackage

import java.util.ArrayList
import java.util.LinkedHashMap
import kotlin.Function1
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * Original action/attachment dispatch helpers.
 * Source: src/sources/defpackage/ja.java (classes2.dex).
 * Calls preserve original action, expression, and UI-state contracts.
 */
abstract class ja {
    companion object {
        @JvmField
        val a: xx5

        init {
            (arrayOf(
                "pop", "push_screen", "replace_top", "pop_to_root", "select_tab",
                "enter_voice_call", "toggle_call_mute", "hang_up_call", "toggle_call_speaker",
                "minimize_call", "expand_call", "attachment_cancel", "attachment_retry",
                "live_video_command", "bgm_download", "open_photo_viewer", "send_text",
                "open_app_reference", "detach", "tell_character", "answer_card",
                "present_overlay", "dismiss_overlay", "tap_prompt", "scroll_to",
                "scroll_to_top", "set_local", "set_member", "haptic", "delay", "sequence",
                "remount", "reload", "reload_embedded", "load_next_page", "system_action",
                "sign_out", "sign_in_google", "sign_in_kakao", "sign_in_line",
                "delete_account", "reset_account_data", "retry_boot", "onboarding_advance",
                "onboarding_back", "onboarding_sound", "onboarding_submit",
                "onboarding_landing", "open_store_page", "purchase", "restore_purchases",
                "manage_subscriptions", "redeem_offer_code", "open_url", "open_os_settings",
                "request_permission", "os_sheet", "oauth_connect", "oauth_add_account",
                "secure_run", "submit_api_key", "integration_disconnect",
                "connection_disconnect", "request_source_access", "disable_source_access"
            )).toSet()
            a = xx5(zx5.e)
        }

        @JvmStatic
        fun a(handler: Function1<Any?, Any?>): wx5 = wx5(handler)

        @JvmStatic
        fun b(value: zx5): xx5 = xx5(value)

        @JvmStatic
        fun c(params: Map<*, *>, expressions: eo4): LinkedHashMap<Any?, JsonElement> {
            val values = LinkedHashMap<Any?, JsonElement>(cb7.d(params.size))
            for ((key, rawValue) in params) {
                val value = rawValue as hy2?
                val evaluated: JsonElement = when (value) {
                    is ey2 -> pr4.b(value.a.a, expressions)
                    is px2 -> pr4.b(value.a, expressions)
                    is jx2 -> JsonPrimitive(value.a)
                    is xx2 -> JsonPrimitive(value.a)
                    is fy2 -> JsonPrimitive(value.a)
                    else -> JsonNull
                }
                values[key] = evaluated
            }
            return values
        }

        @JvmStatic
        fun d(action: b75?): xx5 {
            if (action == null) return g()
            action.invoke()
            return a
        }

        @JvmStatic
        fun e(mount: ma, action: mv2, expressions: eo4): xx5 {
            val context = mount.c!!
            val transferred = LinkedHashMap<String, Any?>()
            val photosExpression = action.b("photos")
            val photos = if (photosExpression != null) pr4.b(photosExpression, expressions) else null
            val pathExpression = action.b("path")
            val photoPaths: List<String>
            val selectedIndex: Int

            if (photos != null) {
                val pathFieldExpression = action.b("path_field")
                val selectedField = pathFieldExpression?.let {
                    pr4.d(pr4.b(it, expressions))
                }.let { if (it.isNullOrEmpty()) "path" else it }

                val entries = r5f.c(photos) ?: emptyList()
                val paths = ArrayList<String>()
                for (entry in entries) {
                    var path = r5f.g(entry)
                    if (path == null) {
                        val asObject: JsonObject? = r5f.f(entry)
                        path = asObject?.get(selectedField)?.let { r5f.g(it) }
                    }
                    if (path != null) paths.add(path)
                }

                val requestedPath = pathExpression?.let { pr4.d(pr4.b(it, expressions)) }
                val index = if (requestedPath != null) {
                    val match = paths.indexOf(requestedPath)
                    if (match < 0) return xx5(e2f.n(""))
                    match
                } else {
                    val indexExpression = action.b("index")
                    val numericIndex = indexExpression?.let { r5f.e(pr4.b(it, expressions)) }
                    if (numericIndex == null ||
                        !java.lang.Double.valueOf(Math.rint(numericIndex)).equals(numericIndex)) {
                        -1
                    } else {
                        numericIndex.toInt()
                    }
                }
                if (index < 0 || index >= paths.size) return xx5(e2f.n(""))
                photoPaths = paths
                selectedIndex = index
            } else {
                if (pathExpression == null) return xx5(e2f.n(""))
                val requestedPath = pr4.d(pr4.b(pathExpression, expressions))
                if (requestedPath.isEmpty()) return xx5(e2f.n(""))
                val resolved = mount.i?.invoke(requestedPath) ?: return xx5(e2f.n(""))
                photoPaths = listOf(requestedPath)
                transferred[requestedPath] = resolved
                selectedIndex = 0
            }

            val environment = context.j as ej
            val isAlreadyHandled = environment.m as Function2<Any?, Any?, Any?>?
            if (isAlreadyHandled != null && isAlreadyHandled.invoke(photoPaths, selectedIndex) as Boolean) {
                return a
            }
            val createSelection = environment.l as Function6<Any?, Any?, Any?, Any?, Any?, Any?, Any?>? ?: return g()
            val runtime = mount.g ?: return xx5(e2f.n(""))
            val presentation = mount.h ?: return xx5(e2f.n(""))
            // Original b1(runtime, 1): clear the selected transition slot.
            val resetSelection: b75 = {
                (runtime.c as v0b).value = null
                Unit
            }
            val selected = createSelection.invoke(
                photoPaths,
                selectedIndex,
                transferred,
                presentation,
                action.e("shape") == "circle",
                resetSelection
            )
            selected!!.javaClass // Original getClass() null check before advancing local revision.
            val revision = runtime.a + 1
            runtime.a = revision
            (runtime.c as v0b).value = jy5(selected, revision)
            return a
        }

        @JvmStatic
        fun f(action: mv2, key: String, expressions: eo4): String? {
            val value = action.b(key) ?: return null
            return pr4.d(pr4.b(value, expressions))
        }

        @JvmStatic
        fun g(): xx5 = xx5(e2f.n("unprovided"))
    }
}
