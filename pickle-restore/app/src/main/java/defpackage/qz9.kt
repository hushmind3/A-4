package defpackage

/** APK extracted source: src/sources/defpackage/qz9.java (ScreenStackGroup). */
class qz9(
    @JvmField val a: pz9?,
    @JvmField val b: List<pz9?>?
) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is qz9 &&
            a!!.equals(other.a) && b!!.equals(other.b))

    override fun hashCode(): Int = a!!.hashCode() * 31 + b!!.hashCode()

    override fun toString(): String = "ScreenStackGroup(base=$a, pushed=$b)"
}
