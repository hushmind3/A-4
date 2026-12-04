package defpackage

import java.util.Locale
import java.util.UUID
import okhttp3.Request

/** Original qq2.java: one launch ID and optional version/build headers. */
object qq2 {
    @Volatile @JvmField var a: String = ""
    @Volatile @JvmField var b: String = ""
    @JvmField val c: String = UUID.randomUUID().toString().lowercase(Locale.ROOT)

    @JvmStatic fun a(builder: Request.Builder) {
        if (a.isNotEmpty()) builder.header("X-Client-Version", a)
        if (b.isNotEmpty()) builder.header("X-Client-Build", b)
        builder.header("X-Client-Platform", "android")
        builder.header("X-Client-Launch-Id", c)
    }
}
