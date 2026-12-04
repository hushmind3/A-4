package defpackage

/**
 * Exact application-used vx1.java case 17 / vx1.smali :pswitch_b branch.
 * Sanitize prose while retaining bracketed Markdown link destinations verbatim,
 * including escaped and nested parentheses. Uses the already restored wle.c branch.
 */
object ChatLinkMarkupSanitizer {
    @JvmStatic fun sanitize(input: String): String {
        if (!input.contains("](")) return VoiceMarkupSanitizer.strip(input)
        val result = StringBuilder()
        val prose = StringBuilder()
        var index = 0
        while (index < input.length) {
            val current = input[index]
            if (current == '\\' && index + 1 < input.length) {
                prose.append(current).append(input[index + 1])
                index += 2
                continue
            }
            if (current == ']' && index + 1 < input.length && input[index + 1] == '(') {
                var cursor = index + 2
                var depth = 1
                var closing: Int? = null
                while (cursor < input.length) {
                    when (input[cursor]) {
                        '\\' -> if (cursor + 1 < input.length) {
                            cursor += 2
                            continue
                        }
                        '(' -> depth += 1
                        ')' -> {
                            depth -= 1
                            if (depth == 0) {
                                closing = cursor
                                break
                            }
                        }
                    }
                    cursor += 1
                }
                if (closing != null) {
                    prose.append(']')
                    result.append(VoiceMarkupSanitizer.strip(prose.toString()))
                    prose.setLength(0)
                    // Smali appends from the '(' up to and including matching ')'.
                    result.append(input, index + 1, closing + 1)
                    index = closing + 1
                    continue
                }
            }
            prose.append(current)
            index += 1
        }
        result.append(VoiceMarkupSanitizer.strip(prose.toString()))
        return result.toString()
    }
}
