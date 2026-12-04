package defpackage

// Sources: src/sources/defpackage/x14.java, apktool/smali_classes2/x14.smali.
// Restores app-owned dispatch cases, including Smali-confirmed volume loop termination.
class x14(@JvmField val b: f24, @JvmField val a: Int) : (Any?) -> Any? {
    override fun invoke(arg: Any?): Any? {
        when (a) {
            0 -> {
                val chunk = arg as a24
                b.c.a(chunk.a, chunk.b, chunk.c)
            }
            1, 3 -> {
                val text = arg as String
                b.h?.invoke(text)
            }
            2 -> {
                val incoming = arg as Float
                val signal = b.d
                val now = System.nanoTime()
                val normalized = ((incoming + 2.0f) / 12.0f).coerceIn(0.0f, 1.0f)
                synchronized(signal.a) {
                    if (signal.g == 0L) signal.g = now
                    signal.e = kotlin.math.max(signal.e, normalized)
                    while (now - signal.g >= 50_000_000L) {
                        signal.g += 50_000_000L
                        signal.a(signal.e, now)
                        signal.e = normalized
                    }
                }
            }
            else -> {
                arg as String
                b.i?.invoke()
            }
        }
        return Unit
    }
}
