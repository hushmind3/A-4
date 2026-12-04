package defpackage

import java.util.HashMap

/**
 * Dictation streaming connection details granted by the server.
 */
public final class n24 {
    @JvmField
    public val a: String

    @JvmField
    public val b: HashMap<*, *>?

    @JvmField
    public val c: v96?

    public constructor(str: String, map: HashMap<*, *>?, v96Var: v96?) {
        this.a = str
        this.b = map
        this.c = v96Var
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is n24) {
            return false
        }
        return this.a == other.a &&
            this.b!!.equals(other.b) &&
            this.c == other.c
    }

    override fun hashCode(): Int {
        val base = (this.b!!.hashCode() + this.a.hashCode() * 31) * 31
        return base + (this.c?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "DictationStreamConnection(url=$a, headers=$b, firstMessage=$c)"
}
