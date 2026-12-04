package defpackage

import kotlin.Function1
/**
 * Original: src/sources/defpackage/bi2.java (classes2.dex).
 *
 * R8 merged unrelated lambdas into `(int)`. Restored app branches:
 * 16 (boolean presence no-op), 17/18 (call settling flag),
 * 21/22 (clear profile avatar / clear call-exit flag), 26 (array renderer).
 * Case 15 copies fy5 and stays out until fy5 is restored.
 */
class bi2(
    @JvmField val a: Int,
) : Function1<Any?, Any?> {

    override fun invoke(obj: Any?): Any? = when (a) {
        16 -> {
            (obj as Boolean).javaClass
            Unit
        }
        17 -> (obj as t43).copy(k0 = true)
        18 -> (obj as t43).copy(k0 = false)
        21 -> (obj as t43).copy(f0 = "")
        22 -> {
            val old = obj as t43
            old.copy(k = old.k?.copy(s = false))
        }
        26 -> if (obj is Array<*>) {
            (obj).joinToString(prefix = "[", postfix = "]", transform = bi2(26) as (Any?) -> CharSequence)
        } else {
            obj.toString()
        }
        else -> throw IllegalStateException("bi2 case $a is not restored")
    }
}
