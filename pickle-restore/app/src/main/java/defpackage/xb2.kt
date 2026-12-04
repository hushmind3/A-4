package defpackage

import java.util.Locale
import kotlin.Function1
private fun String.trimOriginal(): String =
    trim { it.isWhitespace() || Character.isSpaceChar(it) }

/**
 * Original: src/sources/defpackage/xb2.java (classes2.dex).
 *
 * R8 merged unrelated lambdas into `(Object, int)`. Restored app branches:
 * 14 (language override), 17 (profile update payload), 18 (character status).
 * The remaining branches belong to Compose/Coil/Firebase/LiveKit merges.
 */
class xb2(
    @JvmField val b: Any?,
    @JvmField val a: Int,
) : Function1<Any?, Any?> {

    override fun invoke(obj: Any?): Any? = when (a) {
        14 -> {
            (b as v8).d.f("language.override", obj as String?)
            Unit
        }
        16 -> {
            val tracker = b as fz5
            var running = 0
            for (element in tracker.h()) {
                if ((element as z5b).b == sh5.RUNNING) {
                    running += 1
                }
            }
            val active = tracker.g()
            (obj as t43).copy(
                I = running,
                J = active?.c ?: "",
                K = if (active == null) "" else if (active.h == null) "task" else "phone",
            )
        }
        17 -> {
            val fields = (b as tbb).a!!
            var values = obj as t43
            val displayName = (fields["display_name"] as v96?)?.e()
            if (displayName != null) {
                values = values.copy(d0 = displayName)
            }
            val handle = (fields["handle"] as v96?)?.e()
            if (handle != null) {
                values = values.copy(e0 = handle.trimOriginal().lowercase(Locale.ROOT))
            }
            val bio = (fields["bio"] as v96?)?.e()
            if (bio != null) {
                values = values.copy(g0 = bio.trimOriginal())
            }
            values
        }
        18 -> (obj as t43).copy(m = b as qp1)
        else -> throw IllegalStateException("xb2 case $a is not restored")
    }
}
