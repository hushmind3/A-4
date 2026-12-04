package defpackage

import okhttp3.HttpUrl

/** Original xk4.java: endpoint resolver value and value semantics. */
class xk4(@JvmField val a: HttpUrl, @JvmField val b: HttpUrl,
    @JvmField val c: HttpUrl?, @JvmField val d: String?, @JvmField val e: Double) {
    override fun equals(other: Any?): Boolean = this === other || (other is xk4 &&
        a == other.a && b == other.b && c == other.c && d == other.d && e.compareTo(other.e) == 0)
    override fun hashCode(): Int = ((((a.hashCode() * 31 + b.hashCode()) * 31 +
        (c?.hashCode() ?: 0)) * 31 + (d?.hashCode() ?: 0)) * 31 + e.hashCode())
    override fun toString() = "Endpoints(prodApiBaseUrl=$a, devApiBaseUrl=$b, alphaApiBaseUrl=$c, prodReleasedAndroidBuild=$d, ttlSec=$e)"
}
