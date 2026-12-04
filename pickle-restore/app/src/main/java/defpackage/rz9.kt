package defpackage

import java.util.ArrayList
import java.util.LinkedHashMap

/**
 * APK extracted source: src/sources/defpackage/rz9.java (ScreenStackLayout).
 * The original returns selected tab entries followed by each group's base
 * and then its pushed entries, in insertion order.
 */
class rz9(
    @JvmField val a: LinkedHashMap<String, List<pz9?>>?,
    @JvmField val b: ArrayList<qz9>?
) {
    fun a(tab: String): ArrayList<pz9?> {
        val selected = a!![tab] ?: emptyList()
        val groupEntries = ArrayList<pz9?>()
        for (group in b!!) {
            groupEntries.add(group.a)
            groupEntries.addAll(group.b!!)
        }
        return ArrayList<pz9?>(selected.size + groupEntries.size).apply {
            addAll(selected)
            addAll(groupEntries)
        }
    }

    override fun equals(other: Any?): Boolean =
        this === other || (other is rz9 &&
            a!!.equals(other.a) && b!!.equals(other.b))

    override fun hashCode(): Int = a!!.hashCode() * 31 + b!!.hashCode()

    override fun toString(): String = "ScreenStackLayout(tabRuns=$a, groups=$b)"
}
