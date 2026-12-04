package defpackage

// Exact singleton contract from src/sources/defpackage/pfa.java.
class pfa : gga {
    companion object { @JvmField val a = pfa() }
    override fun equals(other: Any?): Boolean = this === other || other is pfa
    override fun hashCode(): Int = 637302944
    override fun toString(): String = "HelloObserved"
}
