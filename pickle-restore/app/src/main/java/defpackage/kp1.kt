package defpackage

enum class kp1(@JvmField val a: String) {
    JAUM("jaum"), CRITTER("critter"), SOLID("solid");
    companion object {
        // Original gr2.x: exact wire-name match, otherwise CRITTER.
        @JvmStatic fun fromWire(value: String?): kp1 = entries.firstOrNull { it.a == value } ?: CRITTER
    }
}
