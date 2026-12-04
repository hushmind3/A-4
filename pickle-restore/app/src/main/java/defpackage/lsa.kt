package defpackage

// Original lsa.java/Smali enum names, order and R8 field names.
enum class lsa {
    MOBILE, HOME, WORK, MAIN, FAX, PAGER, OTHER;

    companion object {
        @JvmField val a = MOBILE
        @JvmField val b = HOME
        @JvmField val c = WORK
        @JvmField val d = MAIN
        @JvmField val e = FAX
        @JvmField val f = PAGER
        @JvmField val g = OTHER
    }
}
