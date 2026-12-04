package defpackage

import kotlinx.coroutines.CoroutineStart

/** Original cf3.java launch-mode enum with real public CoroutineStart execution. */
@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
enum class cf3(val start: CoroutineStart) {
    DEFAULT(CoroutineStart.DEFAULT),
    LAZY(CoroutineStart.LAZY),
    ATOMIC(CoroutineStart.ATOMIC),
    UNDISPATCHED(CoroutineStart.UNDISPATCHED);

    companion object {
        @JvmField val a = DEFAULT
        @JvmField val b = LAZY
        @JvmField val c = ATOMIC
        @JvmField val d = UNDISPATCHED
        @JvmField val e = values()
    }
}
