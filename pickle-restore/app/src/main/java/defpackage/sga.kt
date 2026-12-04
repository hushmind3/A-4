package defpackage

class sga : uga {
    companion object { @JvmField val a = sga() }
    override fun equals(other: Any?) = this === other || other is sga
    override fun hashCode() = 1204534626
    override fun toString() = "Suspended"
}
