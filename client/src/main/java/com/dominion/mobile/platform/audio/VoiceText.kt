package com.dominion.mobile.platform.audio

/** Full-response adaptation of LiveKit Agents 1.9.0's filter_markdown and
 * filter_emoji (Apache-2.0). Original streaming buffering is unnecessary here:
 * transform BEFORE splitting into synthesis chunks. Korean emphasis boundaries,
 * arithmetic and snake_case follow the upstream rules.
 * Source: livekit/agents@8f2fa50721cbc9fb62f67efdb6f90cea5aac2dba,
 * livekit-agents/livekit/agents/voice/transcription/filters.py.
 * Modified for Kotlin and complete utterances; not a new conversation prompt.
 * License: LICENSE.livekit-agents and R.string.livekit_agents_license. */
internal object VoiceText {
    const val VERSION="livekit-filters/1.9.0-complete"
    private const val flush="\\u0e00-\\u0e7f\\u1100-\\u11ff\\u3040-\\u30ff\\u3130-\\u318f\\u3400-\\u4dbf\\u4e00-\\u9fff\\uac00-\\ud7af\\uf900-\\ufaff\\uff66-\\uff9d"
    private const val intraword="[^\\W$flush]"
    private val stars=Regex("""(?U)(?<!$intraword)(?<!\*)(\*{1,3})(?!\s)([^*\n]+?)(?<!\s)\1(?!$intraword)(?!\*)""")
    private val underscores=Regex("""(?U)(?<!\w)(_{1,3})(?!\s)([^_\n]+?)(?<!\s)\1(?!\w)""")
    private val rule=Regex("""^ {0,3}(?:(?:-[ \t]*){3,}|(?:\*[ \t]*){3,}|(?:_[ \t]*){3,})$""",RegexOption.MULTILINE)
    private val headers=Regex("""^#{1,6}\s+""",RegexOption.MULTILINE)
    private val lists=Regex("""^\s*[-+*]\s+""",RegexOption.MULTILINE)
    private val quotes=Regex("""^\s*>\s+""",RegexOption.MULTILINE)
    private val image=Regex("""!\[([^\]]*)\]\([^)]*\)""")
    private val link=Regex("""\[([^\]]*)\]\([^)]*\)""")
    private val fences=Regex("""`{3,4}[\S]*""")
    private val code=Regex("""`([^`]+?)`""")
    private val strike=Regex("""~~(?!\s)[^~]*?(?<!\s)~~""")
    private val emoji=Regex("""[\x{1F000}-\x{1FBFF}]|[\u2600-\u26FF]|[\u2700-\u27BF]|[\u2B00-\u2BFF]|[\uFE00-\uFE0F]|\u200D|\u20E3+""")

    fun prepare(text:String):String {
        var value=rule.replace(text,"")
        for(pattern in listOf(headers,lists,quotes))value=pattern.replace(value,"")
        value=image.replace(value){it.groupValues[1]}
        value=link.replace(value){it.groupValues[1]}
        for(pattern in listOf(stars,underscores,stars))value=pattern.replace(value){it.groupValues[2]}
        value=fences.replace(value,"")
        value=code.replace(value){it.groupValues[1]}
        value=strike.replace(value,"")
        return emoji.replace(value,"").trim()
    }
}
