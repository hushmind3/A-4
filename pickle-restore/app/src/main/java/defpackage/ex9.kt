package defpackage

import java.util.Locale
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive

// Original ex9.java and ex9.smali b().
class ex9 {
    companion object {
        @JvmField val a = ex9()
        @JvmField val b: Set<String> = setOf("user", "agent")
        @JvmStatic fun a(value: String?): JsonPrimitive = if (value == null) JsonNull else JsonPrimitive(value)
        @JvmStatic fun b(route: String, params: Map<String, JsonElement>, bundle: sv2): ry9? {
            fun optional(key: String): String? = c(key, params)
            fun s(key: String): String = optional(key) ?: ""
            val known = when (route) {
                "chatVoiceCall" -> dx9.b
                "scheduledActions" -> hy9.b
                "connections" -> hx9.b
                "connectionsEnabled" -> ix9.b
                "profileEdit" -> wx9.b
                "account" -> iw9.b
                "notifications" -> qx9.b
                "activityFeed" -> jw9.b
                "profileNameEdit" -> zx9.b
                "profileHandleEdit" -> xx9.b
                "profilePhoneEdit" -> ay9.b
                "profileBirthdayEdit" -> vx9.b
                "socialLinks" -> ky9.b
                "dataPrivacy" -> jx9.b
                "connectionSharing" -> gx9.b
                "issueReport" -> ox9.b
                "legalInfo" -> px9.b
                "appearance" -> lw9.b
                "blockedUsers" -> mw9.b
                "characterEdit" -> tw9.b
                "characterVisibility" -> ax9.b
                "characterRoamingRange" -> xw9.b
                "characterSharing" -> yw9.b
                "characterSharingExclusions" -> zw9.b
                "characterNameEdit" -> uw9.b
                "characterCustomize" -> sw9.b
                "characterPhoto" -> vw9.b
                "vault" -> oy9.b
                "browserHelp" -> nw9.b
                "settings" -> iy9.b
                "chatRoom" -> cx9(s("room_id"))
                "widget" -> run {
                    val path = s("path")
                    val title = optional("title") ?: d(path.split('/').lastOrNull { it.isNotEmpty() } ?: path)
                    val origin = optional("origin")?.takeIf { it in b } ?: "user"
                    qy9(path, title, origin)
                }
                "handoffPlan" -> lx9(s("name"))
                "handoffProgress" -> mx9(s("name"), optional("title"))
                "handoffResult" -> nx9(s("name"))
                "scheduledActionDetail" -> ey9(s("name"), optional("title"), optional("header_title"),
                    (params["active"] as? JsonPrimitive)?.takeUnless { it.isString }
                        ?.content?.let { when { it.equals("true", true) -> true; it.equals("false", true) -> false; else -> null } } ?: true)
                "scheduledActionRunLog" -> gy9(s("name"), s("run_id"), s("date_text"))
                "scheduledActionBrief" -> dy9(s("name"))
                "scheduledActionResult" -> fy9(s("name"), s("run_id"))
                "chatArchive" -> bx9(optional("tab") ?: "media", s("room_id"))
                "tasks" -> ly9(optional("name"), optional("title"))
                "page" -> rx9(s("path"), optional("title"))
                "pageDetail" -> sx9(s("path"), optional("title"))
                "connectionDetail" -> fx9(s("source"), s("label"))
                "socialLinkEdit" -> jy9(s("kind"), s("label"))
                "profileLinks" -> yx9(s("user_id"))
                "userProfile" -> my9(s("user_id"))
                "peerCharacterProfile" -> tx9(s("user_id"))
                "roomInfo" -> cy9(s("room_id"))
                "characterProfile" -> ww9(optional("section"))
                "appReference" -> kw9(s("url"), s("message_id"))
                "vaultCardEdit" -> py9(optional("request_id"), optional("name")?.takeIf { it.isNotEmpty() })
                "bubbles" -> rw9(optional("day"))
                "bubble" -> pw9(s("path"))
                "bubbleEdit" -> qw9(s("path"))
                "browserLiveView" -> ow9(s("request_id"))
                "phoneRegionPicker" -> ux9(s("selected"))
                "userProfileMenu" -> ny9(s("user_id"))
                "report" -> by9(s("kind"), s("user_id"), s("post_id"), s("comment_id"), s("display_name"))
                else -> null
            }
            if (known != null) return known
            val definition = bundle.d[route] as? wx3 ?: return null
            if (definition.a != vx3.d && definition.a != vx3.e) return null
            if (!bundle.a(route)) return null
            return kx9(route, params)
        }
        @JvmStatic fun c(key: String, params: Map<String, JsonElement>): String? =
            (params[key] as? JsonPrimitive)?.takeIf { it.isString }?.content
        @JvmStatic fun d(value: String): String {
            val replaced = value.replace('-', ' ')
            if (replaced.isEmpty()) return replaced
            return replaced.substring(0, 1).uppercase(Locale.ROOT) + replaced.substring(1)
        }
    }
}
