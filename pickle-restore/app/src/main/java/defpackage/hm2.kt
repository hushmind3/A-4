package defpackage

/**
 * Original src/sources/defpackage/hm2.java: the singleton CharacterRoom
 * target. Kotlin data-object ABI: identity equals, the original constant
 * hashCode and the original display name (the class was renamed by R8).
 */
class hm2 private constructor() : km2 {
    override fun equals(other: Any?): Boolean = this === other || other is hm2

    override fun hashCode(): Int = 1174036240

    override fun toString(): String = "CharacterRoom"

    companion object {
        @JvmField
        val a: hm2 = hm2()
    }
}
