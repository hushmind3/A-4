package defpackage

/** Original src/sources/defpackage/x21.java: haptic feedback kinds. */
enum class x21(@JvmField val a: String) {
    LightImpact("light_impact"),
    MediumImpact("medium_impact"),
    RigidImpact("rigid_impact"),
    Selection("selection"),
    SuccessNotification("success_notification"),
    ;

    companion object {
        @JvmField val b = iue(15)
    }
}
