package defpackage

import java.io.File

// Direct transcription of src/sources/defpackage/qe2.java.
class qe2(@JvmField val a: wz1?, @JvmField val b: File) {
    override fun equals(other: Any?): Boolean = this === other || other is qe2 && a!!.equals(other.a) && b == other.b
    override fun hashCode(): Int = b.hashCode() + a!!.hashCode() * 31
    override fun toString(): String = "ChatReadyFile(target=$a, file=$b)"
}
