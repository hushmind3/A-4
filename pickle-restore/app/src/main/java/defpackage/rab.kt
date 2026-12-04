package defpackage

import java.util.Collections

// Direct transcription of src/sources/defpackage/rab.java.
class rab(@JvmField val a: String?) : jcb {
    override fun a(): String = "cancel_handoff"
    override fun b(): Map<*, *> = Collections.singletonMap("name", u96(a!!))
    override fun equals(other: Any?): Boolean = this === other || other is rab && a!!.equals(other.a)
    override fun hashCode(): Int = a!!.hashCode()
    override fun toString(): String = "CancelHandoff(name=$a)"
}
