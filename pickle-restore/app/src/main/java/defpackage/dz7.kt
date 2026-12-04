package defpackage

import java.util.LinkedHashMap
import java.util.LinkedHashSet

// Direct transcription of src/sources/defpackage/dz7.java, including both constructors.
class dz7(
    @JvmField val a: Set<*>?,
    @JvmField val b: Set<*>,
    @JvmField val c: Set<*>?,
    @JvmField val d: Set<*>?,
    @JvmField val e: Boolean,
    @JvmField val f: Boolean,
    @JvmField val g: Map<*, *>?,
    @JvmField val h: Set<*>,
    @JvmField val i: Boolean,
) {
    constructor(
        set: Set<*>?, linkedHashSet: LinkedHashSet<*>?,
        linkedHashMap: LinkedHashMap<*, *>?, linkedHashSet2: LinkedHashSet<*>?,
        z: Boolean, mask: Int,
    ) : this(
        set, if (mask and 2 != 0) emptySet<Any?>() else linkedHashSet!!,
        emptySet<Any?>(), emptySet<Any?>(), false, false, linkedHashMap,
        if (mask and 128 != 0) emptySet<Any?>() else linkedHashSet2!!,
        if (mask and 256 != 0) false else z,
    )

    companion object {
        @JvmStatic
        fun a(value: dz7, repeats: LinkedHashSet<*>?, data: LinkedHashSet<*>?, mask: Int): dz7 {
            val c = if (mask and 4 != 0) value.c else repeats
            val d = if (mask and 8 != 0) value.d else data
            val e = if (mask and 16 != 0) value.e else true
            val f = if (mask and 32 != 0) value.f else true
            val i = if (mask and 256 != 0) value.i else false
            val a = value.a!!
            val b = value.b
            val checkedC = c!!
            val checkedD = d!!
            val h = value.h
            return dz7(a, b, checkedC, checkedD, e, f, value.g, h, i)
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is dz7) return false
        return a == other.a && b == other.b && c == other.c && d == other.d &&
            e == other.e && f == other.f && g == other.g && h == other.h && i == other.i
    }

    override fun hashCode(): Int {
        var result = (d!!.hashCode() + (c!!.hashCode() + (b.hashCode() + a!!.hashCode() * 31) * 31) * 31) * 31
        result = (java.lang.Boolean.hashCode(e) + result) * 31
        result = (java.lang.Boolean.hashCode(f) + result) * 31
        return java.lang.Boolean.hashCode(i) + (h.hashCode() + (result + (g?.hashCode() ?: 0)) * 31) * 31
    }

    override fun toString(): String =
        "Scope(overlayNames=$a, navDestinations=$b, repeatNames=$c, dataItems=$d, " +
            "inDataRepeat=$e, underDataGate=$f, localTypes=$g, anchors=$h, mountedRootAllowed=$i)"
}
