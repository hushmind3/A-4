package defpackage

// APK source: src/sources/defpackage/ufb.java
class ufb(@JvmField val a: Boolean) : yfb {
    override fun equals(other: Any?): Boolean =
        this === other || (other is ufb && a == other.a)

    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)

    override fun toString(): String = "Bool(value=$a)"
}
