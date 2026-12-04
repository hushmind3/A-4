package defpackage

import java.util.ArrayList
import java.util.LinkedHashMap

/**
 * CompiledAction — original src/sources/defpackage/mv2.java.
 * Cross-checked with apktool/smali_classes2/mv2.smali.
 * No synthetic defaults: the original has one eight-argument constructor.
 */
class mv2(
    @JvmField val a: String?,
    @JvmField val b: String?,
    @JvmField val c: LinkedHashMap<Any?, Any?>?,
    @JvmField val d: qw2?,
    @JvmField val e: String?,
    @JvmField val f: String?,
    @JvmField val g: ArrayList<Any?>?,
    @JvmField val h: ArrayList<Any?>?
) {
    fun a(key: String?): List<*>? {
        val value = c!![key]
        return if (value is hx2) value.a else emptyList<Any?>()
    }

    fun b(key: String?): qw2? {
        val value = c!![key] as hy2?
        return when (value) {
            is px2 -> value.a
            is ey2 -> value.a.a
            else -> null
        }
    }

    fun c(): Double? {
        val value = c!!["ms"]
        return if (value is xx2) value.a else null
    }

    fun d(key: String?): Map<*, *>? {
        val value = c!![key]
        return if (value is ay2) value.a else emptyMap<Any?, Any?>()
    }

    fun e(key: String?): String? {
        val value = c!![key]
        return if (value is fy2) value.a else null
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is mv2) return false
        return a!!.equals(other.a) &&
            b!!.equals(other.b) &&
            c!!.equals(other.c) &&
            d == other.d &&
            e == other.e &&
            f == other.f &&
            g!!.equals(other.g) &&
            h!!.equals(other.h)
    }

    override fun hashCode(): Int {
        var result = (a!!.hashCode() * 31 + b!!.hashCode()) * 31
        result = (result + c!!.hashCode()) * 31
        result = (result + (d?.hashCode() ?: 0)) * 31
        result = (result + (e?.hashCode() ?: 0)) * 31
        result = (result + (f?.hashCode() ?: 0)) * 31
        result = (result + g!!.hashCode()) * 31
        return result + h!!.hashCode()
    }

    override fun toString(): String =
        "CompiledAction(name=$a, capability=$b, params=$c, when=$d, busyLocal=$e, errorLocal=$f, onSuccess=$g, onFailure=$h)"
}
