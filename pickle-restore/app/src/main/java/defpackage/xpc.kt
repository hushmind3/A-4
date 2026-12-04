package defpackage

import android.os.Bundle

/**
 * Call UI labels and saved-state helpers used by the Telecom call flow.
 */
public abstract class xpc {
    public companion object {
        @JvmField
        public val a: r20 = r20("Calling…", "연결 중…", "呼び出し中…")

        @JvmField
        public val b: r20 = r20("Couldn't connect the call", "통화를 연결할 수 없어요", "通話を接続できませんでした")

        @JvmField
        public val c: r20 = r20("End call", "통화 종료", "通話を終了")

        @JvmField
        public val d: r20 = r20("In call", "통화 중", "通話中")

        @JvmField
        public val e: r20 = r20("Muted", "음소거됨", "ミュート中")

        @JvmStatic
        public fun c(str: String?, bundle: Bundle?): Bundle? {
            val saved = bundle!!.getBundle(str)
            if (saved != null) {
                return saved
            }
            throw IllegalArgumentException(
                "No valid saved state was found for the key '$str'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly.",
            )
            return null
        }
    }
}
