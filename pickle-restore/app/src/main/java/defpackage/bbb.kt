package defpackage

class bbb(
    @JvmField val a: String?,
    @JvmField val b: String?,
    @JvmField val c: String?
) : jcb {
    override fun a(): String = "edit_episode"

    override fun b(): Map<*, *> = linkedMapOf(
        "path" to u96(this.a!!),
        "title" to u96(this.b!!),
        "content" to u96(this.c!!)
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is bbb) return false
        return this.a!!.equals(other.a) &&
            this.b!!.equals(other.b) &&
            this.c!!.equals(other.c)
    }

    override fun hashCode(): Int =
        this.c!!.hashCode() + ((this.b!!.hashCode() + this.a!!.hashCode() * 31) * 31)

    override fun toString(): String =
        "EditEpisode(path=${this.a}, title=${this.b}, content=${this.c})"
}
