package defpackage

// Original: src/sources/defpackage/tn5.java.
class tn5 : un5 {
    companion object { @JvmField val a = tn5() }

    override fun equals(other: Any?): Boolean = this === other || other is tn5

    override fun hashCode(): Int = 149240362

    override fun toString(): String = "SignedIn"
}
