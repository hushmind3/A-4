package defpackage

import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrl

/** Original wk4.java / smali_classes2/wk4.smali. */
object wk4 {
    @JvmStatic fun a(value: v96?): HttpUrl? {
        val text = value?.e() ?: return null
        val url = try { text.toHttpUrl() } catch (_: IllegalArgumentException) { null }
        return if (url != null && url.scheme == "https" && url.host.isNotEmpty()) url else null
    }
    @JvmStatic fun b(bytes: ByteArray?): xk4? {
        if (bytes == null) return null
        val values = q96.c(bytes)?.d() ?: return null
        val environments = values["environments"]?.d() ?: return null
        val prod = environments["prod"]
        val prodUrl = a(prod?.h("api_base_url")) ?: return null
        val devUrl = a(environments["dev"]?.h("api_base_url")) ?: return null
        val alphaUrl = a(environments["alpha"]?.h("api_base_url"))
        val build = prod?.h("released_android_build")?.e()?.takeIf {
            it.isNotEmpty() && it.all { char -> Character.isDigit(char) }
        }
        return xk4(prodUrl, devUrl, alphaUrl, build, values["ttl_s"]?.c() ?: 300.0)
    }
}
