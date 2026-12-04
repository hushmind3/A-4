package defpackage

/** Login-latch branch of original R8-merged hl6.java; unrelated SDK logger branches excluded. */
class hl6(@JvmField val a: t8) {
    @Volatile @JvmField var b: String? = null
    @JvmField var c: (() -> Unit)? = null

    init {
        val user = a.d("login.user_id")
        if (a.d("login.latch") == "1" && !user.isNullOrEmpty()) {
            b = user
        } else {
            a.f("login.latch", null)
            a.f("login.user_id", null)
        }
    }

    fun a(userId: String) {
        b = userId
        a.f("login.latch", "1")
        a.f("login.user_id", userId)
        c?.invoke()
    }

    fun clear() {
        b = null
        a.f("login.latch", null)
        a.f("login.user_id", null)
        c?.invoke()
    }
}
