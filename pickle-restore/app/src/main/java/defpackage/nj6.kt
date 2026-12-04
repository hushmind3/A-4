package defpackage

import kotlin.Function1

/** Original src/sources/defpackage/nj6.java: lazy-layout item contract. */
interface nj6 {
    fun getKey(): Function1<Any?, Any?>

    fun getType(): Function1<Any?, Any?> = { _: Any? -> null }
}
