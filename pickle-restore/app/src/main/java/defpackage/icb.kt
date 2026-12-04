package defpackage

// Original icb.java: WelcomeChatNow is a stateless action.
class icb private constructor() : jcb {
    override fun a(): String="welcome_chat_now"
    override fun b(): Map<*, *> = emptyMap<String, Any?>()
    override fun equals(other: Any?)=this===other || other is icb
    override fun hashCode(): Int=1480691978
    override fun toString(): String="WelcomeChatNow"
    companion object { @JvmField val a=icb() }
}
