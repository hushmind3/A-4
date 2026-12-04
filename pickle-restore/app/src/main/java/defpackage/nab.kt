package defpackage

import java.util.Collections

// Direct transcription of src/sources/defpackage/nab.java.
class nab(@JvmField val a: String?) : jcb {
    override fun a(): String = "acknowledge_handoff_result"
    override fun b(): Map<*, *> = Collections.singletonMap("name", u96(a!!))
    override fun equals(other: Any?): Boolean = this === other || other is nab && a!!.equals(other.a)
    override fun hashCode(): Int = a!!.hashCode()
    override fun toString(): String = "AcknowledgeHandoffResult(name=$a)"
}
