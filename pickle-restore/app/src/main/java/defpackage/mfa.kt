package defpackage

// Exact singleton contract from src/sources/defpackage/mfa.java.
class mfa : gga {
    companion object { @JvmField val a = mfa() }
    override fun equals(other: Any?): Boolean = this === other || other is mfa
    override fun hashCode(): Int = 1031831019
    override fun toString(): String = "EnteredBackground"
}
