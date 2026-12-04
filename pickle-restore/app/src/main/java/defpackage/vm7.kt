package defpackage

enum class vm7(@JvmField val a: String) {
    AppearOffset("appear_offset"),AppearScale("appear_scale"),AppearSlide("appear_slide"),Bounce("bounce"),Check("check"),
    Curve("curve"),Ellipsis("ellipsis"),Fidget("fidget"),HapticLoop("haptic_loop"),HapticSwell("haptic_swell"),
    HideOnScroll("hide_on_scroll"),Hover("hover"),Materialize("materialize"),Orbit("orbit"),Parallax("parallax"),
    Phase("phase"),Press("press"),Pulse("pulse"),Ripple("ripple"),SendRise("send_rise"),Shake("shake"),
    Shimmer("shimmer"),Spinner("spinner"),Stagger("stagger"),Tear("tear"),Typing("typing"),Waveform("waveform");
    companion object { @JvmField val c=LinkedHashMap(values().associateBy { it.a }) }
}
