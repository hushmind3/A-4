package defpackage

interface jcb {
    fun a(): String
    fun b(): Map<*, *>?
    fun c(): dbb = when (this) {
        is fcb, is bcb, is ecb, is acb, is hcb, is dcb, is gcb, is ccb -> dbb.a
        is bbb, is zab -> dbb.b
        is tbb, is obb, is qbb, is rbb, is pbb, is sbb, is mbb, is nbb,
        is vbb, is gbb, is ebb, is fbb, is lbb, is mab, is lab -> dbb.c
        else -> dbb.d
    }
}
