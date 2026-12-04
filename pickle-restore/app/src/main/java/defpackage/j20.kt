package defpackage

// App-authored original src/sources/defpackage/j20.java.
class j20 : m20 {
    companion object { @JvmField val a = j20() }
    override fun equals(other: Any?): Boolean = this === other || other is j20
    override fun hashCode(): Int = 1326566855
    override fun toString(): String = "Failed"
}
