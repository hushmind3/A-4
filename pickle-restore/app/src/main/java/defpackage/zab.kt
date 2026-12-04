package defpackage

import java.util.Collections

class zab(@JvmField val a: String?) : jcb {
    override fun a(): String = "delete_episode"

    override fun b(): Map<*, *> = Collections.singletonMap("path", u96(this.a!!))

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        return other is zab && this.a!!.equals(other.a)
    }

    override fun hashCode(): Int = this.a!!.hashCode()

    override fun toString(): String = "DeleteEpisode(path=${this.a})"
}
