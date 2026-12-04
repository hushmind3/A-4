package defpackage

class xbb(@JvmField val a: String) : jcb {
    override fun a(): String = "set_color_combo"
    override fun b(): Map<*, *> = mapOf("combo_id" to u96(a))
    override fun equals(other: Any?): Boolean = this === other || (other is xbb && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "SetColorCombo(comboId=$a)"
}
