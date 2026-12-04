package defpackage

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonPrimitive

// Original ry9.java: route identity, argument encoding, definition projection.
interface ry9 {
    fun a(): String = when (this) {
        is dx9 -> "chatVoiceCall"
        is hy9 -> "scheduledActions"
        is hx9 -> "connections"
        is ix9 -> "connectionsEnabled"
        is wx9 -> "profileEdit"
        is iw9 -> "account"
        is qx9 -> "notifications"
        is jw9 -> "activityFeed"
        is zx9 -> "profileNameEdit"
        is xx9 -> "profileHandleEdit"
        is ay9 -> "profilePhoneEdit"
        is vx9 -> "profileBirthdayEdit"
        is ky9 -> "socialLinks"
        is jx9 -> "dataPrivacy"
        is gx9 -> "connectionSharing"
        is ox9 -> "issueReport"
        is px9 -> "legalInfo"
        is lw9 -> "appearance"
        is mw9 -> "blockedUsers"
        is tw9 -> "characterEdit"
        is ax9 -> "characterVisibility"
        is xw9 -> "characterRoamingRange"
        is yw9 -> "characterSharing"
        is zw9 -> "characterSharingExclusions"
        is uw9 -> "characterNameEdit"
        is sw9 -> "characterCustomize"
        is vw9 -> "characterPhoto"
        is oy9 -> "vault"
        is nw9 -> "browserHelp"
        is iy9 -> "settings"
        is cx9 -> "chatRoom"
        is qy9 -> "widget"
        is lx9 -> "handoffPlan"
        is mx9 -> "handoffProgress"
        is nx9 -> "handoffResult"
        is ey9 -> "scheduledActionDetail"
        is gy9 -> "scheduledActionRunLog"
        is dy9 -> "scheduledActionBrief"
        is fy9 -> "scheduledActionResult"
        is bx9 -> "chatArchive"
        is ly9 -> "tasks"
        is rx9 -> "page"
        is sx9 -> "pageDetail"
        is fx9 -> "connectionDetail"
        is jy9 -> "socialLinkEdit"
        is yx9 -> "profileLinks"
        is my9 -> "userProfile"
        is tx9 -> "peerCharacterProfile"
        is cy9 -> "roomInfo"
        is ww9 -> "characterProfile"
        is kw9 -> "appReference"
        is py9 -> "vaultCardEdit"
        is rw9 -> "bubbles"
        is pw9 -> "bubble"
        is qw9 -> "bubbleEdit"
        is ow9 -> "browserLiveView"
        is ux9 -> "phoneRegionPicker"
        is ny9 -> "userProfileMenu"
        is by9 -> "report"
        is kx9 -> b
        else -> throw NoWhenBranchMatchedException()
    }

    fun b(): Map<String, JsonElement> = when (this) {
        is cx9 -> mapOf("room_id" to ex9.a(b))
        is qy9 -> mapOf("path" to ex9.a(b), "title" to ex9.a(c), "origin" to ex9.a(d))
        is lx9 -> mapOf("name" to ex9.a(b))
        is mx9 -> mapOf("name" to ex9.a(b), "title" to ex9.a(c))
        is nx9 -> mapOf("name" to ex9.a(b))
        is ey9 -> mapOf("name" to ex9.a(b), "title" to ex9.a(c), "header_title" to ex9.a(d), "active" to JsonPrimitive(e))
        is gy9 -> mapOf("name" to ex9.a(b), "run_id" to ex9.a(c), "date_text" to ex9.a(d))
        is dy9 -> mapOf("name" to ex9.a(b))
        is fy9 -> mapOf("name" to ex9.a(b), "run_id" to ex9.a(c))
        is bx9 -> mapOf("tab" to ex9.a(b), "room_id" to ex9.a(c))
        is ly9 -> mapOf("name" to ex9.a(b), "title" to ex9.a(c))
        is rx9 -> mapOf("path" to ex9.a(b), "title" to ex9.a(c))
        is sx9 -> mapOf("path" to ex9.a(b), "title" to ex9.a(c))
        is fx9 -> mapOf("source" to ex9.a(b), "label" to ex9.a(c))
        is jy9 -> mapOf("kind" to ex9.a(b), "label" to ex9.a(c))
        is yx9 -> mapOf("user_id" to ex9.a(b))
        is my9 -> mapOf("user_id" to ex9.a(b))
        is tx9 -> mapOf("user_id" to ex9.a(b))
        is cy9 -> mapOf("room_id" to ex9.a(b))
        is ww9 -> mapOf("section" to ex9.a(b))
        is kw9 -> mapOf("url" to ex9.a(b), "message_id" to ex9.a(c))
        is py9 -> mapOf("request_id" to ex9.a(b), "name" to ex9.a(c))
        is rw9 -> mapOf("day" to ex9.a(b))
        is pw9 -> mapOf("path" to ex9.a(b))
        is qw9 -> mapOf("path" to ex9.a(b))
        is ow9 -> mapOf("request_id" to ex9.a(b))
        is ux9 -> mapOf("selected" to ex9.a(b))
        is ny9 -> mapOf("user_id" to ex9.a(b))
        is by9 -> mapOf("kind" to ex9.a(b), "user_id" to ex9.a(c), "post_id" to ex9.a(d), "comment_id" to ex9.a(e), "display_name" to ex9.a(f))
        is kx9 -> c
        is dx9, is hy9, is hx9, is ix9, is wx9, is iw9, is qx9, is jw9, is zx9, is xx9, is ay9, is vx9, is ky9, is jx9, is gx9, is ox9, is px9, is lw9, is mw9, is tw9, is ax9, is xw9, is yw9, is zw9, is uw9, is sw9, is vw9, is oy9, is nw9, is iy9 -> emptyMap()
        else -> throw NoWhenBranchMatchedException()
    }

    fun c(bundle: sv2): wx3? = bundle.d[a()] as? wx3
    fun d(bundle: sv2): gv9 {
        val definition = c(bundle) ?: return fv9(this)
        val excluded = definition.n.toSet()
        val args = LinkedHashMap<String, JsonElement>()
        for ((key, value) in b()) if (key !in excluded) args[key] = value
        return ev9(a(), args)
    }
    companion object { @JvmField val a = ex9.a }
}
