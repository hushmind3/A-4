package defpackage

/** Original: src/sources/defpackage/oab.java (classes2.dex). */
class oab(
    @JvmField val a: String,
    @JvmField val b: String,
    @JvmField val c: v96,
) : jcb {

    override fun a(): String = "apply_control"

    override fun b(): Map<*, *> = linkedMapOf(
        "path" to u96(a),
        "item_id" to u96(b),
        "new_value" to c,
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is oab) return false
        return a == other.a && b == other.b && c == other.c
    }

    override fun hashCode(): Int {
        val first = a.hashCode() * 31
        return c.hashCode() + (first * 31 + b.hashCode())
    }

    override fun toString(): String =
        "ApplyControl(path=$a, itemId=$b, newValue=$c)"
}
