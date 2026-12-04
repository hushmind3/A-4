package defpackage

data class jl5(@JvmField val a: String, @JvmField val b: String, @JvmField val c: String, @JvmField val d: String) {
    companion object { @JvmStatic fun a(v: jl5, portraitFile: String) = jl5(v.a, v.b, v.c, portraitFile) }
    override fun toString() = "HomeScreenWidgetSnapshot(name=$a, bodyKind=$b, bodyHex=$c, portraitFile=$d)"
}
