package defpackage

import java.util.ArrayList
import java.util.Locale
import okhttp3.Request

/**
 * Original: src/sources/defpackage/x10.java.
 * Session language selection and exact outgoing request header precedence.
 */
class x10 {
    companion object {
        /** Returns the matching locale enum, or null for an unsupported language. */
        @JvmStatic
        fun a(tag: String?): y10? =
            y10.values().firstOrNull { it.a == tag }

        /**
         * Source d4b.i0 twice is substringBefore('-').substringBefore('_').
         * Locale.ROOT matches the original locale-insensitive normalization.
         */
        @JvmStatic
        fun b(tag: String?, languages: ArrayList<String>): y10 {
            a(tag)?.let { return it }
            for (locale in languages) {
                val normalized = locale.substringBefore('-')
                    .substringBefore('_')
                    .lowercase(Locale.ROOT)
                a(normalized)?.let { return it }
            }
            return y10.EN
        }

        /** Preserve source-header precedence when a request already has an origin. */
        @JvmStatic
        fun c(builder: Request.Builder, request: Request?) {
            builder.header("X-Pickle-Language", y10.c.a)
            if (request?.header("X-Pickle-Language-Source") != null) return
            builder.header(
                "X-Pickle-Language-Source",
                (if (y10.d == null) z10.DEVICE_LANGUAGE else z10.APP_SETTING).a,
            )
        }
    }
}
