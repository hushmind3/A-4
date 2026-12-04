package defpackage

import androidx.compose.runtime.internal.ComposableLambda as p03
import kotlin.Function1

/** Original src/sources/defpackage/tk6.java: lazy-layout item metadata. */
class tk6(
    @JvmField val a: Function1<Any?, Any?>,
    @JvmField val b: Function1<Any?, Any?>,
    @JvmField val c: p03,
) : nj6 {
    override fun getKey(): Function1<Any?, Any?> = a

    override fun getType(): Function1<Any?, Any?> = b
}
