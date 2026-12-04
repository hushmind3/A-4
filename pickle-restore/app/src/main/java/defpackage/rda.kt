package defpackage

// Original rda.java: enum names, ordinals and optimized field aliases.
enum class rda {
    UPDATE_REQUIRED, ONBOARDING_REQUIRED;
    companion object {
        @JvmField val a = UPDATE_REQUIRED
        @JvmField val b = ONBOARDING_REQUIRED
        @JvmField val c = values()
    }
}
