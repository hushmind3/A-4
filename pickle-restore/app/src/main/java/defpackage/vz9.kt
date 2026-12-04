package defpackage

import java.util.ArrayList

/**
 * APK source: src/sources/defpackage/vz9.java
 * Screen State: 12 original fields and 12-bit source copy mask.
 * No new default property values; required input collections stay required.
 */
class vz9(
    @JvmField val a: List<*>,
    @JvmField val b: String?,
    @JvmField val c: String?,
    @JvmField val d: Boolean,
    @JvmField val e: Double,
    @JvmField val f: Double,
    @JvmField val g: Boolean?,
    @JvmField val h: Boolean,
    @JvmField val i: Map<*, *>,
    @JvmField val j: Map<*, *>,
    @JvmField val k: Boolean,
    @JvmField val l: Map<*, *>
) {
    companion object {
        /** Original static vz9.a(...) default-copy masks 1 through 2048. */
        @JvmStatic
        fun a(
            old: vz9,
            entries: ArrayList<*>?,
            selectedTabId: String?,
            lastVisibleTabId: String?,
            drawerOpen: Boolean,
            windowWidthDp: Double,
            windowHeightDp: Double,
            sidebarCollapsedChoice: Boolean?,
            sidebarSettling: Boolean,
            cardDetents: Map<*, *>?,
            tabReselectCounts: Map<*, *>?,
            friendRequestsChecked: Boolean,
            itemFocusRequests: Map<*, *>?,
            mask: Int
        ): vz9 {
            val chosenEntries = if (mask and 1 != 0) old.a else entries!!
            val chosenSelectedTabId = if (mask and 2 != 0) old.b else selectedTabId
            val chosenLastTabId = if (mask and 4 != 0) old.c else lastVisibleTabId
            val chosenDrawerOpen = if (mask and 8 != 0) old.d else drawerOpen
            val chosenWidth = if (mask and 16 != 0) old.e else windowWidthDp
            val chosenHeight = if (mask and 32 != 0) old.f else windowHeightDp
            val chosenCollapsed = if (mask and 64 != 0) old.g else sidebarCollapsedChoice
            val chosenSettling = if (mask and 128 != 0) old.h else sidebarSettling
            val chosenDetents = if (mask and 256 != 0) old.i else cardDetents!!
            val chosenReselect = if (mask and 512 != 0) old.j else tabReselectCounts!!
            val chosenChecked = if (mask and 1024 != 0) old.k else friendRequestsChecked
            val chosenFocus = if (mask and 2048 != 0) old.l else itemFocusRequests!!
            // Java original str3.getClass() throws NullPointerException here.
            val nonNullSelectedTabId = chosenSelectedTabId!!
            return vz9(
                chosenEntries, nonNullSelectedTabId, chosenLastTabId,
                chosenDrawerOpen, chosenWidth, chosenHeight, chosenCollapsed,
                chosenSettling, chosenDetents, chosenReselect, chosenChecked,
                chosenFocus
            )
        }
    }

    override fun equals(other: Any?): Boolean =
        this === other || (other is vz9 &&
            a == other.a && b!!.equals(other.b) && c!!.equals(other.c) &&
            d == other.d &&
            java.lang.Double.compare(e, other.e) == 0 &&
            java.lang.Double.compare(f, other.f) == 0 &&
            g == other.g && h == other.h && i == other.i &&
            j == other.j && k == other.k && l == other.l)

    override fun hashCode(): Int {
        var result = a.hashCode()
        result = result * 31 + b!!.hashCode()
        result = result * 31 + c!!.hashCode()
        result = result * 31 + java.lang.Boolean.hashCode(d)
        result = result * 31 + java.lang.Double.hashCode(e)
        result = result * 31 + java.lang.Double.hashCode(f)
        result = result * 31 + (g?.hashCode() ?: 0)
        result = result * 31 + java.lang.Boolean.hashCode(h)
        result = result * 31 + i.hashCode()
        result = result * 31 + j.hashCode()
        result = result * 31 + java.lang.Boolean.hashCode(k)
        return result * 31 + l.hashCode()
    }

    override fun toString(): String =
        "State(entries=$a, selectedTabId=$b, lastVisibleTabId=$c, drawerOpen=$d, windowWidthDp=$e, windowHeightDp=$f, sidebarCollapsedChoice=$g, sidebarSettling=$h, cardDetents=$i, tabReselectCounts=$j, friendRequestsChecked=$k, itemFocusRequests=$l)"
}
