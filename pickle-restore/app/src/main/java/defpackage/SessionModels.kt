package defpackage

// Direct source restoration from i27.java, hm8.java, im8.java, qp1.java, nha.java, mha.java.
data class i27(@JvmField val a: Double, @JvmField val b: Double) {
    override fun toString() = "LocationOverride(latitude=$a, longitude=$b)"
}
data class hm8(@JvmField val a: String, @JvmField val b: String, @JvmField val c: String) {
    override fun toString() = "OwnedProductPrice(productId=$a, displayPrice=$b, periodUnit=$c)"
}
data class im8(@JvmField val a: List<*>, @JvmField val b: List<*>) {
    override fun toString() = "ProductIds(subscriptions=$a, consumables=$b)"
}
data class qp1(
    @JvmField val a: String, @JvmField val b: Int, @JvmField val c: Int,
    @JvmField val d: Int, @JvmField val e: Double, @JvmField val f: Boolean,
    @JvmField val g: String, @JvmField val h: String, @JvmField val i: String,
    @JvmField val j: String
) {
    override fun hashCode(): Int {
        var result = a.hashCode()
        for (value in arrayOf<Any>(b,c,d,e,f,g,h,i,j)) result = 31 * result + value.hashCode()
        return result
    }
    override fun toString() = "CharacterStatus(colorComboId=$a, level=$b, xp=$c, xpNext=$d, satiety=$e, portraitRedrawDue=$f, bodyColor=$g, lineId=$h, bodyHex=$i, lineHex=$j)"
}
