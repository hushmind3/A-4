package defpackage

class iga : uga {
    companion object { @JvmField val a = iga() }
    override fun equals(other: Any?) = this === other || other is iga
    override fun hashCode() = -1234686048
    override fun toString() = "AwaitingAgent"
}
