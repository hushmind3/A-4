package defpackage

import java.util.UUID

/**
 * APK extracted source: src/sources/defpackage/pz9.java
 * ScreenStackEntry: original two constructors, copy-mask bits 8/16,
 * equality, hash code and string contract.
 */
class pz9(
    @JvmField val a: String,
    @JvmField val b: ry9?,
    @JvmField val c: String,
    @JvmField val d: Boolean,
    @JvmField val e: Boolean,
    @JvmField val f: Boolean
) {
    constructor(
        route: ry9?,
        owningTab: String,
        card: Boolean,
        originPush: Boolean,
        drawerRoot: Boolean,
        mask: Int
    ) : this(
        UUID.randomUUID().toString(),
        route,
        owningTab,
        card,
        if (mask and 8 != 0) false else originPush,
        if (mask and 16 != 0) false else drawerRoot
    )

    override fun equals(other: Any?): Boolean =
        this === other || (other is pz9 &&
            a == other.a && b == other.b && c == other.c &&
            d == other.d && e == other.e && f == other.f)

    override fun hashCode(): Int {
        var result = a.hashCode()
        result = result * 31 + b!!.hashCode()
        result = result * 31 + c.hashCode()
        result = result * 31 + java.lang.Boolean.hashCode(d)
        result = result * 31 + java.lang.Boolean.hashCode(e)
        return result * 31 + java.lang.Boolean.hashCode(f)
    }

    override fun toString(): String =
        "ScreenStackEntry(id=$a, route=$b, owningTab=$c, card=$d, originPush=$e, drawerRoot=$f)"
}
