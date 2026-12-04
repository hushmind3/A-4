package defpackage

// Direct transcription of both identical callback branches in src/sources/defpackage/di5.java.
class di5(@JvmField val b: ci5, @JvmField val a: Int) : Function1<Any?, Any?> {
    override fun invoke(value: Any?): Any? {
        val text = value as String
        b.b(text)
        return Unit
    }
}
