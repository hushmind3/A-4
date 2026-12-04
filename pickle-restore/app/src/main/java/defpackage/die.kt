package defpackage

/**
 * Original: src/sources/defpackage/die.java (classes.dex).
 *
 * die is a Compose/R8 merge. Only the app model parser `h(Map)` has an active
 * caller (k83); the Composable helpers a..g are UI/library code and are not
 * part of this restoration.
 */
abstract class die {
    companion object {
        @JvmStatic
        fun h(map: Map<*, *>): qp1? {
            val colorCombo = map["color_combo_id"] as v96?
            val colorComboId = colorCombo?.e() ?: return null
            val levelValue = map["level"] as v96?
            val level = levelValue?.c() ?: return null
            val xpValue = map["xp"] as v96?
            val xp = xpValue?.c() ?: return null
            val xpNextValue = map["xp_next"] as v96?
            val xpNext = xpNextValue?.c() ?: return null
            val satietyValue = map["satiety"] as v96?
            val satiety = satietyValue?.c() ?: return null

            val levelInt = Math.round(level).toInt()
            val xpInt = Math.round(xp).toInt()
            val xpNextInt = Math.round(xpNext).toInt()
            val satietyValueClamped = satiety.coerceIn(0.0, 1.0)

            val redraw = map["portrait_redraw_due"] as v96?
            val redrawDue = redraw?.f() ?: false
            val bodyColor = (map["body_color"] as v96?)?.e() ?: ""
            val lineId = (map["line_id"] as v96?)?.e() ?: ""
            val bodyHex = (map["body_hex"] as v96?)?.e() ?: ""
            val lineHex = (map["line_hex"] as v96?)?.e() ?: ""

            return qp1(
                colorComboId,
                levelInt,
                xpInt,
                xpNextInt,
                satietyValueClamped,
                redrawDue,
                bodyColor,
                lineId,
                bodyHex,
                lineHex,
            )
        }
    }
}
