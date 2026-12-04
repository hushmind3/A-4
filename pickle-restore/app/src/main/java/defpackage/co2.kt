package defpackage

/**
 * Chat system-event presentation and all locale variants.
 * Source: src/sources/defpackage/co2.java.
 * Original constructor mask and the nine event payload fields are unchanged.
 */
data class co2(
    @JvmField val a: String,
    @JvmField val b: qd2?,
    @JvmField val c: qd2?,
    @JvmField val d: String,
    @JvmField val e: List<*>,
    @JvmField val f: String,
    @JvmField val g: String,
    @JvmField val h: Int,
    @JvmField val i: String
) {
    companion object {
        @JvmField val j = setOf(
            "member_added", "member_removed", "room_renamed", "social_departure",
            "chat_turn_incomplete", "chat_response_interrupted"
        )
        @JvmField val k = setOf("chat_turn_incomplete", "chat_response_interrupted")
        @JvmField val l = setOf(
            "credit_ticket_auto_used", "credit_ticket_used", "credit_balance_auto_used"
        )
    }

    constructor(
        a: String, b: qd2?, c: qd2?, d: String?, e: List<*>?,
        f: String?, g: String?, h: Int, i: String?, mask: Int
    ) : this(
        a, b,
        if ((mask and 4) != 0) null else c,
        if ((mask and 8) != 0) "" else d!!,
        if ((mask and 16) != 0) emptyList<Any>() else e!!,
        if ((mask and 32) != 0) "" else f!!,
        if ((mask and 64) != 0) "" else g!!,
        if ((mask and 128) != 0) 0 else h,
        if ((mask and 256) != 0) "" else i!!
    )

    private fun localized(english: String, korean: String, japanese: String): String =
        when (y10.c.a) {
            "ko" -> korean
            "ja" -> japanese
            else -> english
        }

    // Original poe.c / w16.Z: display name, then handle, then localized deleted user.
    private fun displayName(profile: qd2?): String {
        if (profile != null) {
            if (profile.c.isNotEmpty()) return profile.c
            if (profile.b.isNotEmpty()) return "@" + profile.b
        }
        return localized("Deleted user", "탈퇴한 사용자", "退会したユーザー")
    }

    fun a(period: String): String {
        val actor = displayName(b)
        return when (a) {
            "chat_response_interrupted" ->
                if (f == "provider_blocked") localized(
                    "Response declined. Try a different request.",
                    "답변할 수 없는 요청이에요. 다른 요청을 해 주세요.",
                    "このお願いには答えられません。別のお願いをしてみてください。"
                ) else localized("Response interrupted", "답변이 중단됐어요", "応答が中断されました")
            "chat_turn_incomplete" ->
                localized("Response interrupted", "답변이 중단됐어요", "応答が中断されました")
            "social_departure" -> localized(
                d + " called their Pickle. This conversation has ended.",
                d + "님이 피클을 불러서 대화가 끝났어요.",
                d + "さんがピクルを呼び戻しました。この会話は終了しました。"
            )
            "credit_ticket_used" -> localized(
                "1 " + g + " was used", g + " 1장을 사용했어요", g + "を1枚使いました"
            )
            "credit_balance_auto_used" -> localized(
                "You've reached today's limit, so extra usage credits are being used automatically.",
                "일일 한도에 도달해 크레딧을 자동으로 사용하고 있어요.",
                "今日の上限に達したため、追加クレジットを自動で使っています。"
            )
            "member_removed" -> {
                if (c != null && c.a == b?.a) {
                    localized(actor + " left", actor + "님이 나갔어요", actor + "が退出しました")
                } else {
                    val target = displayName(c)
                    localized(
                        actor + " removed " + target,
                        actor + "님이 " + target + "님을 내보냈어요",
                        actor + "が" + target + "をグループから外しました"
                    )
                }
            }
            "room_renamed" -> localized(
                actor + " renamed the group to " + d,
                actor + "님이 그룹 이름을 바꿨어요: " + d,
                actor + "がグループ名を「" + d + "」に変更しました"
            )
            "member_added" -> {
                val target = displayName(c)
                localized(
                    actor + " added " + target,
                    actor + "님이 " + target + "님을 초대했어요",
                    actor + "が" + target + "を追加しました"
                )
            }
            "credit_ticket_auto_used" -> {
                val unit = g
                when (if (i.isNotEmpty()) i else period) {
                    "day" -> localized(
                        "You reached today's limit, so 1 " + unit + " was used automatically",
                        "일일 한도에 도달해 " + unit + " 1장을 자동으로 사용했어요",
                        "1日の上限に達したため、" + unit + "を1枚自動で使いました"
                    )
                    "week" -> localized(
                        "You reached this week's limit, so 1 " + unit + " was used automatically",
                        "이번 주 한도에 도달해 " + unit + " 1장을 자동으로 사용했어요",
                        "今週の上限に達したため、" + unit + "を1枚自動で使いました"
                    )
                    "year" -> localized(
                        "You reached this year's limit, so 1 " + unit + " was used automatically",
                        "올해 한도에 도달해 " + unit + " 1장을 자동으로 사용했어요",
                        "今年の上限に達したため、" + unit + "を1枚自動で使いました"
                    )
                    "month" -> localized(
                        "You reached this month's limit, so 1 " + unit + " was used automatically",
                        "이번 달 한도에 도달해 " + unit + " 1장을 자동으로 사용했어요",
                        "今月の上限に達したため、" + unit + "を1枚自動で使いました"
                    )
                    else -> localized(
                        "1 " + unit + " was used automatically",
                        unit + " 1장을 자동으로 사용했어요",
                        unit + "を1枚自動で使いました"
                    )
                }
            }
            else -> ""
        }
    }

    override fun toString(): String =
        "ChatSystemEvent(event=" + a + ", actor=" + b + ", target=" + c +
        ", title=" + d + ", inputSeqs=" + e + ", reason=" + f +
        ", label=" + g + ", ticketsRemaining=" + h + ", period=" + i + ")"
}
