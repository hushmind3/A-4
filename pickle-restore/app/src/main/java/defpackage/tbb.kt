package defpackage

import java.util.LinkedHashMap

/**
 * Profile update action payload sent to the profile API.
 */
public final class tbb(
    @JvmField
    public val a: LinkedHashMap<*, *>?,
) : jcb {
    override fun a(): String = "profile_update"

    override fun b(): Map<*, *>? = this.a

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        return other is tbb && this.a!!.equals(other.a)
    }

    override fun hashCode(): Int = this.a!!.hashCode()

    override fun toString(): String = "ProfileUpdate(fields=$a)"
}
