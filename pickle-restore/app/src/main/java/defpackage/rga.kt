package defpackage

class rga : uga {
    companion object { @JvmField val a = rga() }
    override fun equals(other: Any?) = this === other || other is rga
    override fun hashCode() = 1251590959
    override fun toString() = "Superseded"
}
