package defpackage

/**
 * Original src/sources/defpackage/jm2.java: an explicit room target.
 * Data-class equals/hashCode and the original "Room(roomId=...)" toString.
 */
data class jm2(
    @JvmField val a: String,
) : km2 {
    override fun toString(): String = "Room(roomId=$a)"
}
