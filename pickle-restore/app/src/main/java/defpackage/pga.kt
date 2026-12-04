package defpackage

class pga : uga {
    companion object { @JvmField val a = pga() }
    override fun equals(other: Any?) = this === other || other is pga
    override fun hashCode() = -1306122164
    override fun toString() = "Requesting"
}
