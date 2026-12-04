package defpackage

// App error-reporting method c from src/sources/defpackage/moe.java.
abstract class moe {
    companion object {
        @JvmStatic fun c(collector: dh1, operation: String?, failure: Exception?) {
            collector.i("chat_mirror_write_failure", linkedMapOf(
                "op" to xfb(operation!!),
                "code" to xfb(failure!!.toString().take(120)),
            ))
        }
    }
}
