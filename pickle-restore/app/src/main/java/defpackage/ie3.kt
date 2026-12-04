package defpackage

/** Original ie3(u18,11) and j(): app observer disposal, no SDK dispatcher roles. */
class ie3(@JvmField val b: u18?, @JvmField val a: Int) {
    fun j() {
        val observer = b!!
        observer.c.cancel(null)
        observer.d?.cancel(null)
        observer.b!!.invoke(observer)
    }
}
