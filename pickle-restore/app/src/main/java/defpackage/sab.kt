package defpackage

import java.util.Collections

/**
 * Kotlin restoration of the app's character_say action payload.
 * Source and branch18 snapshot SHA: c94f804782bedccd93e70f5a87b23f3d1b4d2885.
 */
class sab(@JvmField val a: String?) : jcb {
    override fun a(): String = "character_say"

    override fun b(): Map<String, u96> = Collections.singletonMap("text", u96(a!!))

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        return other is sab && a!!.equals(other.a)
    }

    override fun hashCode(): Int = a!!.hashCode()

    override fun toString(): String = "CharacterSay(text=$a)"
}
