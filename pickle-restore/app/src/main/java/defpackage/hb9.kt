package defpackage

class hb9(@JvmField val a: qw2, @JvmField val b: ArrayList<*>) {
    companion object {
        @JvmField val c = Regex("\\p{M}+")
        @JvmField val d = ArrayList("ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ".map { it.code })
    }
    override fun equals(other: Any?) = this === other || (other is hb9 && a == other.a && b == other.b)
    override fun hashCode() = a.hashCode() * 31 + b.hashCode()
    override fun toString() = "RepeatFilter(query=$a, fields=$b)"
}
