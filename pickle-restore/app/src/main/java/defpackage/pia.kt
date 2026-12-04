package defpackage

import java.util.Collections
import java.util.LinkedHashSet

/**
 * Original src/sources/defpackage/pia.java, app-facing part only.
 *
 * The R8 class merged one Compose composable-lambda constant and Kotlin
 * coroutine/stdlib helpers into the same holder. The members restored here are
 * the set helpers and the continuation interception bridge that the app calls.
 *
 * Omitted library-owned members:
 * - field `a`: Compose runtime lambda built from the merged classes p03/vg;
 *   no active app reference.
 * - `a(hia)`: kotlinx.collections.immutable persistent-set build helper.
 * - `b`: kotlin.coroutines.intrinsics.createCoroutineUnintercepted wrapper
 *   (y16/z16 are Kotlin coroutine library classes).
 * - `i`: kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
 *   wrapper (a26/b26 are Kotlin coroutine library classes).
 */
object pia {
    /** pia.c: unwrap a dispatched mc3 continuation to its intercepted form. */
    @JvmStatic
    fun <T> c(continuation: lc3<T>): lc3<T> {
        val dispatched = continuation as? mc3
        val intercepted = dispatched?.intercepted()
        @Suppress("UNCHECKED_CAST")
        return (intercepted as lc3<T>?) ?: continuation
    }

    /** pia.d: remove the first occurrence of obj, keeping the remaining order. */
    @JvmStatic
    fun <T> d(set: Set<T>, obj: T): LinkedHashSet<T> {
        val result = LinkedHashSet<T>(set.size)
        var removed = false
        for (element in set) {
            var keep = true
            if (!removed && element == obj) {
                removed = true
                keep = false
            }
            if (keep) {
                result.add(element)
            }
        }
        return result
    }

    /** pia.e: set minus an iterable, preserving the original branch order. */
    @JvmStatic
    fun <T> e(set: Set<T>, iterable: Iterable<*>): Set<T> {
        val collection: Collection<*> =
            if (iterable is Collection<*>) iterable else iterable.toList()
        if (collection.isEmpty()) {
            return set.toSet()
        }
        if (collection !is Set<*>) {
            val result = LinkedHashSet<T>(set)
            @Suppress("UNCHECKED_CAST")
            result.removeAll(collection as Collection<T>)
            return result
        }
        val result = LinkedHashSet<T>()
        for (element in set) {
            if (!collection.contains(element)) {
                result.add(element)
            }
        }
        return result
    }

    /** pia.f: set union an iterable. */
    @JvmStatic
    fun <T> f(set: Set<T>, iterable: Iterable<T>): LinkedHashSet<T> {
        val size = if (iterable is Collection<*>) {
            set.size + iterable.size
        } else {
            set.size * 2
        }
        val result = LinkedHashSet<T>(size)
        result.addAll(set)
        for (element in iterable) {
            result.add(element)
        }
        return result
    }

    /** pia.g: set plus one element. */
    @JvmStatic
    fun <T> g(set: Set<T>, obj: T): LinkedHashSet<T> {
        val result = LinkedHashSet<T>(set.size + 1)
        result.addAll(set)
        result.add(obj)
        return result
    }

    /** pia.h: single-element set. */
    @JvmStatic
    fun <T> h(obj: T): Set<T> = Collections.singleton(obj)
}
