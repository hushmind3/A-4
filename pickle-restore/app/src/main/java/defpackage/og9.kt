package defpackage

// Original og9.java: sealed handshake Admitted result.
class og9(@JvmField val a: ng9): qg9 {
    override fun equals(other: Any?)=this===other || (other is og9 && a==other.a)
    override fun hashCode(): Int=a.hashCode()
    override fun toString()="Admitted(admission=$a)"
}
