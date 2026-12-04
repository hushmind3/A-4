package defpackage

enum class r7 {
    SIGN_OUT, ACCOUNT_DELETED, SESSION_EXPIRED, DEV_RESET;
    fun a(): Boolean = this === ACCOUNT_DELETED || this === DEV_RESET
    companion object {
        @JvmField val a = SIGN_OUT
        @JvmField val b = ACCOUNT_DELETED
        @JvmField val c = SESSION_EXPIRED
        @JvmField val d = DEV_RESET
        @JvmField val e = values()
    }
}
