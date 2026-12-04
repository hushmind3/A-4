package defpackage

class jga : uga {
    companion object { @JvmField val a = jga() }
    override fun equals(other: Any?) = this === other || other is jga
    override fun hashCode() = -738978069
    override fun toString() = "AwaitingRemovalReason"
}
