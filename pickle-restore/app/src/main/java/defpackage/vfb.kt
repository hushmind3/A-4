package defpackage

// APK source: src/sources/defpackage/vfb.java
class vfb(@JvmField val a: Double) : yfb {
    override fun equals(other: Any?): Boolean =
        this === other || (other is vfb && java.lang.Double.compare(a, other.a) == 0)

    override fun hashCode(): Int = java.lang.Double.hashCode(a)

    override fun toString(): String = "Double(value=$a)"
}
