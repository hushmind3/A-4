package defpackage

class oga : uga {
    companion object { @JvmField val a = oga() }
    override fun equals(other: Any?) = this === other || other is oga
    override fun hashCode() = -906020883
    override fun toString() = "Idle"
}
