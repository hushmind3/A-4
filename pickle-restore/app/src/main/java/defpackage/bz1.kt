package defpackage

/** Original bz1.java role enum, including wire values and declaration order. */
enum class bz1(@JvmField val a: String) {
    USER("user"),
    ASSISTANT("assistant"),
    CALL("call"),
    AGENT_REQUEST("agent_request"),
    SUBAGENT("subagent"),
    SYSTEM("system");

    /** Original static hn4 X is Kotlin EnumEntries; no SDK replacement clone. */
    companion object { @JvmField val X = bz1.entries }
}
