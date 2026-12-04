package defpackage

import java.util.Collections
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import java.util.Arrays
import java.util.concurrent.atomic.AtomicBoolean

/** Original src/sources/defpackage/yq7.java: mutable preferences snapshot. */
class yq7(
    @JvmField val a: LinkedHashMap<Any?, Any?>,
    z: Boolean,
) {
    @JvmField
    val b: AtomicBoolean = AtomicBoolean(z)

    constructor(z: Boolean) : this(LinkedHashMap(), z)

    fun a(): Map<Any?, Any?> {
        val copy = LinkedHashMap<Any?, Any?>()
        for ((key, value) in a) {
            copy[key] = if (value is ByteArray) value.copyOf() else value
        }
        return Collections.unmodifiableMap(copy)
    }

    fun b() {
        if (b.get()) error("Do mutate preferences once returned to DataStore.")
    }

    fun c(key: wq8) {
        b()
        a.remove(key)
    }

    fun d(key: wq8, value: Any?) {
        e(key, value)
    }

    fun e(key: wq8, value: Any?) {
        b()
        if (value == null) {
            c(key)
        } else if (value is Set<*>) {
            a[key] = Collections.unmodifiableSet(LinkedHashSet(value))
        } else if (value is ByteArray) {
            a[key] = value.copyOf()
        } else {
            a[key] = value
        }
    }

    override fun equals(other: Any?): Boolean {
        if (other !is yq7) return false
        if (a === other.a) return true
        if (a.size != other.a.size) return false
        for ((key, value) in a) {
            val otherValue = other.a[key] ?: return false
            if (value is ByteArray) {
                if (otherValue !is ByteArray || !Arrays.equals(value, otherValue)) return false
            } else if (value != otherValue) {
                return false
            }
        }
        return true
    }

    override fun hashCode(): Int {
        var result = 0
        for (value in a.values) {
            result += if (value is ByteArray) Arrays.hashCode(value) else value.hashCode()
        }
        return result
    }

    override fun toString(): String = a.toString()
}
