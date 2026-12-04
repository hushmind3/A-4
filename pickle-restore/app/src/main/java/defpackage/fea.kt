package defpackage

/** Original PermissionSnapshotEntry contract (fea.java / fea.smali). */
class fea(@JvmField val a: String?, @JvmField val b: String?, @JvmField val c: String?) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is fea) return false
        return a!!.equals(other.a) && b!!.equals(other.b) && c!!.equals(other.c)
    }

    override fun hashCode(): Int =
        c!!.hashCode() + (b!!.hashCode() + a!!.hashCode() * 31) * 31

    override fun toString(): String =
        "PermissionSnapshotEntry(source=$a, state=$b, reportedAt=$c)"
}
