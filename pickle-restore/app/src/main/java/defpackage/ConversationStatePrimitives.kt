package defpackage

/** Original q32.java: buffers for partial streaming text and space normalization. */
class q32 {
    @JvmField val a = StringBuilder()
    @JvmField val b = StringBuilder()
    @JvmField val c = StringBuilder()

    companion object {
        @JvmStatic fun a(target: StringBuilder, text: String) {
            for (character in text) {
                if (character != ' ' || target.isEmpty() || target.last() != ' ') {
                    target.append(character)
                }
            }
        }
    }
}

/** Original ez1.java: segmented streaming state. */
data class ez1(@JvmField val a: Int, @JvmField val b: String) {
    override fun toString() = "Streaming(seg=$a, text=$b)"
}

/** Original u5b.java: subagent card content. */
data class u5b(@JvmField val a: String, @JvmField val b: String) {
    override fun toString() = "SubagentCardContent(path=$a, title=$b)"
}

/** Original aq1, bq1, cq1, dq1, eq1: progress activity states. */
interface eq1

data class aq1(@JvmField val a: String) : eq1 {
    override fun toString() = "Retrying(label=$a)"
}

data class cq1(@JvmField val a: String) : eq1 {
    override fun toString() = "Tool(label=$a)"
}

class bq1 : eq1 {
    companion object { @JvmField val a = bq1() }
    override fun equals(other: Any?) = this === other || other is bq1
    override fun hashCode() = 189947259
    override fun toString() = "Thinking"
}

class dq1 : eq1 {
    companion object { @JvmField val a = dq1() }
    override fun equals(other: Any?) = this === other || other is dq1
    override fun hashCode() = -524680190
    override fun toString() = "Typing"
}
