package defpackage

// APK source: src/sources/defpackage/xfb.java
class xfb(@JvmField val a: String) : yfb {
    override fun equals(other: Any?): Boolean =
        this === other || (other is xfb && a == other.a)

    override fun hashCode(): Int = a.hashCode()

    override fun toString(): String = "Text(value=$a)"
}
