package defpackage

/** Original adc.java / adc.smali: command-result origin enum. */
enum class adc(@JvmField val a: String) {
    User("user"),
    Agent("agent");

    companion object b {
        @JvmField val c = User
        @JvmField val d = values()
        @JvmField val e = entries
    }
}
