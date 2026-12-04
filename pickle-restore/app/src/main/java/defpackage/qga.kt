package defpackage

class qga : uga {
    companion object { @JvmField val a = qga() }
    override fun equals(other: Any?) = this === other || other is qga
    override fun hashCode() = -960260108
    override fun toString() = "Standby"
}
