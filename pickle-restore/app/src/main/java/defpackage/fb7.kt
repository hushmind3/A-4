package defpackage

import java.util.Locale
import kotlinx.coroutines.CompletableDeferred
import okhttp3.Request

/** Original fb7.java: resolved storefront state and one-shot registration readiness. */
object fb7 {
    @JvmField val a: Set<String> = linkedSetOf("us", "kr", "jp")
    @Volatile @JvmField var b: String? = null
    @Volatile @JvmField var c: String? = null
    @JvmField val d = CompletableDeferred<Unit>()

    @JvmStatic fun a(country: String?) {
        if (d.isCompleted) return
        b = country?.takeIf { it.isNotEmpty() }
        d.complete(Unit)
    }

    @JvmStatic fun b(country: String?): String? =
        when (country?.uppercase(Locale.ROOT)?.takeIf { it.isNotEmpty() }) {
            null -> null
            "JP", "JPN" -> "jp"
            "KR", "KOR" -> "kr"
            else -> "us"
        }

    @JvmStatic fun c(builder: Request.Builder) {
        b?.let { builder.header("X-Pickle-Storefront-Country", it) }
        c?.let { builder.header("X-Pickle-Device-Region", it) }
        builder.header("X-Pickle-Store-Country-Resolved", if (d.isCompleted) "true" else "false")
    }
}
