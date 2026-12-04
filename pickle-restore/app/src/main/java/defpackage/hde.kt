package defpackage

/**
 * Original: src/sources/defpackage/hde.java, apktool/smali_classes2/hde.smali.
 *
 * R8 merged five unrelated static helpers into this class:
 *
 * - a(i80, Composer, int): app Compose UI (drag-to-dismiss preview surface).
 *   Omitted: the body is Compose-compiler output over ~25 internal Compose
 *   types (f95/gre/a23/t4b/cpe/j9b/iz5/i5e/...). It has no active call site,
 *   and mapping those types to public Compose APIs is not proven yet.
 * - b/c(Decoder/Encoder): kotlinx.serialization JsonElementSerializer internal
 *   guards (JsonDecoder/JsonEncoder check). Library code, no app call site.
 * - e(hub, Object) / f(Object): com.dokar.quickjs.converter builtinTypes.kt
 *   internals (typeOfInstance). `hub` is the library-internal TypeConverters;
 *   the app call sites in p7a/q7a pass QuickJs.typeConverters, which the
 *   installed QuickJS artifact exposes as internal. Not ported here; those
 *   call sites need the public QuickJS binding path.
 *
 * d(tm2) is app code: the server relationship label used by jva.j and
 * jva.P. The original switches on ordinal and falls into d21.g()
 * (NoWhenBranchMatchedException) for an unknown ordinal.
 */
abstract class hde {
    companion object {
        /** hde.d: server relation label for a social snapshot scope. */
        @JvmStatic
        fun d(type: tm2): String? =
            when (type.ordinal) {
                0 -> "friend"
                1 -> "incoming_request"
                2 -> "outgoing_request"
                3 -> "blocked"
                else -> throw NoWhenBranchMatchedException()
            }
    }
}
