package defpackage

/** Original c16.java: the app scroll axis, distinct from Compose's n78/Orientation. */
enum class c16 {
    Vertical, Horizontal;
    companion object {
        @JvmField val a = Vertical
        @JvmField val b = Horizontal
        @JvmField val c = values()
    }
}

/** Original d16.java: eight callbacks captured by the app scroll controller. */
class d16(
    @JvmField val a: b75?, @JvmField val b: b75?, @JvmField val c: b75?,
    @JvmField val d: b75?, @JvmField val e: q75?, @JvmField val f: b75?,
    @JvmField val g: b75?, @JvmField val h: b75?,
)

/** Original u0a.java: coordinates registered with an app scroll controller. */
class u0a(@JvmField val a: f16) {
    @JvmField var b: androidx.compose.ui.layout.LayoutCoordinates? = null
    init { a.c = this }
}

/** Original f16.java: scroll state and counted suspend callback.
 * Methods a/b (scroll snapshots and anchoring) remain in the reference source.
 */
class f16(@JvmField val a: c16?) {
    @JvmField var b: d16? = null
    @JvmField var c: u0a? = null
    @JvmField var d = 0
    @JvmField var e: v7? = null
    @JvmField val f = LinkedHashMap<Any?, Any?>()
    @JvmField var g: Function1<Any?, Any?>? = null
    @JvmField var h: Function1<Any?, Any?>? = null
    @JvmField var i = 0.0
    @JvmField var j: b75? = null
    @JvmField var k: f16? = null
    @JvmField var l = 1.0f
    @JvmField var m = 0
    @JvmField var n = 0
    @JvmField var o: aq5? = null
    @JvmField var p: wza? = null

    fun c(callbacks: d16?, position: Int, completion: lc3<*>?): Any? {
        val state = if (completion is e16 && (completion.c and Int.MIN_VALUE) != 0) {
            completion.apply { c -= Int.MIN_VALUE }
        } else e16(this, completion)
        try {
            when (state.c) {
                0 -> {
                    CoroutineResultAbi.throwOnFailure(state.a)
                    d++
                    val callback = callbacks!!.e
                    state.c = 1
                    if (callback!!.invoke(position, state) === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) {
                        return kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
                    }
                }
                1 -> CoroutineResultAbi.throwOnFailure(state.a)
                else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            d--
            return Unit
        } catch (failure: Throwable) {
            d--
            throw failure
        }
    }
}

/** Original e16.java: resumption fields for f16.c. */
class e16(@JvmField val b: f16, completion: lc3<*>?) : mc3(completion) {
    @JvmField var a: Any? = null
    @JvmField var c = 0
    override fun invokeSuspend(value: Any?): Any? {
        a = value
        c = c or Int.MIN_VALUE
        return b.c(null, 0, this)
    }
}
