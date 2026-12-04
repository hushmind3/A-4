package defpackage

/**
 * Original: src/sources/defpackage/np1.java (classes2.dex), plus mp1.java.
 *
 * mp1 has no active consumer other than np1 and c53, so its original small
 * model is declared here instead of creating another top-level file.
 */
data class mp1(
    @JvmField val a: String,
    @JvmField val b: String,
    @JvmField val c: String,
    @JvmField val d: String,
    @JvmField val e: String,
) {
    override fun toString(): String =
        "Body(kind=$a, jaumGlyph=$b, jaumMaterial=$c, jaumColor=$d, solidColor=$e)"
}

class np1(
    @JvmField val a: jz,
) {
    companion object {
        @JvmField
        val b: List<String> = listOf(
            "character.name",
            "character.avatar_key",
            "character.bubble_tint",
            "character.body_tint_dark",
            "character.body_kind",
            "character.jaum_glyph",
            "character.jaum_material",
            "character.jaum_color",
            "character.solid_color",
        )
    }

    fun a(str: String): mp1? {
        val o10Var = a.a
        val kind = o10Var.d.d.d("character.body_kind.$str") ?: return null
        val glyph = o10Var.d.d.d("character.jaum_glyph.$str") ?: ""
        val material = o10Var.d.d.d("character.jaum_material.$str") ?: ""
        val color = o10Var.d.d.d("character.jaum_color.$str") ?: ""
        val solid = o10Var.d.d.d("character.solid_color.$str") ?: ""
        return mp1(kind, glyph, material, color, solid)
    }
}
