package defpackage

// Original: src/sources/defpackage/y14.java.
class y14(@JvmField val b: f24, @JvmField val a: Int) : b75 {
    override fun invoke(): Any? {
        if (a == 0) {
            b.i?.invoke()
            return Unit
        }
        synchronized(b.l) {
            if (b.m != z14.a) {
                b.n = true
                val completion = b.o
                b.o = null
                completion?.complete(Unit)
            }
        }
        return Unit
    }
}
