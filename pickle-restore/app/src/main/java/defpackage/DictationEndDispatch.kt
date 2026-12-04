package defpackage

/** Original p0b case 1 and b7a case 3. The caller launches in the original stream scope. */
internal class DictationEndDispatch(private val stream: a3b, private val end: w14) {
    fun dispatch() {
        if (!stream.k) stream.i?.invoke(end)
    }
}
