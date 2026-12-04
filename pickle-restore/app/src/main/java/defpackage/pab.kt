package defpackage

import java.util.Collections

// Direct transcription of src/sources/defpackage/pab.java.
class pab(@JvmField val a: String?) : jcb {
    override fun a(): String = "bgm_command"
    override fun b(): Map<*, *> = Collections.singletonMap("command", u96(a!!))
    override fun equals(other: Any?): Boolean = this === other || other is pab && a!!.equals(other.a)
    override fun hashCode(): Int = a!!.hashCode()
    override fun toString(): String = "BgmCommand(command=$a)"
}
