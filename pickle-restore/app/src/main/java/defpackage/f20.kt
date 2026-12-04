package defpackage

import android.net.Uri

// Original f20.java and f20.smali, including enum order and URI literals.
enum class f20(@JvmField val a: Uri) {
    CHAT(Uri.parse("pickle://chat")),
    CALL(Uri.parse("pickle://call"));

    companion object {
        @JvmField val b: f20 = CHAT
        @JvmField val c: f20 = CALL
        @JvmField val d: Array<f20> = arrayOf(CHAT, CALL)
    }
}
