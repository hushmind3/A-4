package defpackage

/**
 * Original: src/sources/defpackage/jc5.java (1,343 lines) and
 * apktool/smali/jc5.smali.
 *
 * jc5 is an R8-merged shell whose cases belong to unrelated library classes
 * (AndroidX ContentInfo, AppCompat, Coil, Compose, LiveKit, protobuf, Tink,
 * ZXing, Places, Google Play services). Only case 8 is app-owned: it is the
 * key-value/persistence facade over o10.d.d (v8 -> t8) that jva, uy, ii9, bz
 * and vu8 use for the social/request cache.
 *
 * Restored surface (active app call sites):
 *  - a: synthetic case tag (8 for the store personality)
 *  - b: owner object (an o10 when a == 8)
 *  - L(key, value): writes a preference, or removes it when value is null
 *
 * Omitted members with reasons (see report):
 *  - statics c/d/e/f and t(): Google Play services ServiceConnection cache,
 *    no active app caller.
 *  - K/O/p/q/r/s/Q and the ByteArrayOutputStream/protobuf personalities:
 *    library internals used by oj3/rj3 and the Tink/ZXing/Coil callers.
 *  - A/B/D/E/F/G/H/I/J/R and a/c/d/e/g/i/j/m/n/o/u/v/w/x/y/z: library
 *    personalities (Places, Coil, ZXing, ContentInfo, AppCompat menu,
 *    LiveKit CameraCapturer, protobuf).
 *  - f(Call, Response)/h(Call, IOException): app-owned OkHttp callback for
 *    yk4's endpoint resolver, but yk4/r87/k4b/wk4 are not restored and no
 *    active caller exists yet.
 */
open class jc5(
    @JvmField var b: Any?,
    @JvmField val a: Int,
) : okhttp3.Callback {
    /** Original jc5.L(String, String): t8.f(key, value); null removes the key. */
    fun L(str: String, str2: String?) {
        (b as o10).d.d.f(str, str2)
    }
    /** Original jc5.f / h, app OkHttp callback role 25. */
    override fun onResponse(call: okhttp3.Call, response: okhttp3.Response) {
        val resolver = b as yk4
        try {
            response.use {
                if (it.code == 200) {
                    val bytes = it.body!!.bytes()
                    if (wk4.b(bytes) != null) {
                        val fetchedAt = (resolver.d() as Number).toLong()
                        resolver.a.b.f("endpoint_resolver.payload", String(bytes, Charsets.UTF_8))
                        resolver.a.b.f("endpoint_resolver.fetched_at", fetchedAt.toString())
                    }
                }
            }
        } finally {
            resolver.c.set(false)
        }
    }

    override fun onFailure(call: okhttp3.Call, error: java.io.IOException) {
        (b as yk4).c.set(false)
    }
}
