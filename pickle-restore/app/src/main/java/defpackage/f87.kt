package defpackage

import android.os.Handler

/** Original f87.java: app authentication labels and shared handler field. */
object f87 {
    @Volatile @JvmField var a: Handler? = null
    @JvmField val b = r20("Confirm it's you", "본인 확인", "本人確認")
    @JvmField val c = r20("Unlock", "잠금 해제", "ロック解除")
    @JvmField val d = r20("Unlock your vault", "결제 수단 잠금 해제", "お支払い方法のロックを解除")
}
