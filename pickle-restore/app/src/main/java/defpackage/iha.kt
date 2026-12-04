package defpackage

// Exact singleton contract from src/sources/defpackage/iha.java.
class iha : kha {
    companion object { @JvmField val a = iha() }
    override fun equals(other: Any?): Boolean = this === other || other is iha
    override fun hashCode(): Int = 900773673
    override fun toString(): String = "OnboardingRequired"
}
