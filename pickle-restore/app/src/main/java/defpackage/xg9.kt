package defpackage

import android.content.Context
import io.livekit.android.room.Room
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex

/** Original xg9.java: app connection state and constructor.
 * Native connection actions a~k remain in the original reference; Room and
 * flow/mutex internals use the registered public SDK contracts.
 */
class xg9(@JvmField val a: Context?, @JvmField val b: ye3,
          @JvmField val c: wy0, @JvmField val d: irb) {
    @JvmField var e: mz? = null
    @JvmField var f = 0
    @JvmField var g: String? = ""
    @JvmField var h: String? = null
    @JvmField var i = false
    @JvmField var j: ng9? = null
    @JvmField var k: ah9? = null
    @JvmField var l: String? = null
    @JvmField val m = MutableSharedFlow<Any?>(1, 16, BufferOverflow.DROP_OLDEST).also { it.tryEmit(null) }
    @JvmField val n = m.asSharedFlow()
    @JvmField var o: Room? = null
    @JvmField val p = MutableStateFlow<Any?>(hg9.c)
    @JvmField val q = p.asStateFlow()
    @JvmField val r = MutableStateFlow<Any?>(false)
    @JvmField val s = MutableStateFlow<Any?>(null)
    @JvmField val t = s.asStateFlow()
    @JvmField val u = MutableStateFlow<Any?>(null)
    @JvmField val v = u.asStateFlow()
    @JvmField var w: dh1? = null
    @JvmField var x: q75? = null
    @JvmField var y = 0
    @JvmField val z = Mutex()
    @JvmField var A = hj7.a
    @JvmField var B: Boolean? = null
    @JvmField var C = false
    @JvmField var D: String? = "unknown"
    @JvmField var E: String? = "unknown"

    /** Original l: publish a changed state, then log the state/from pair. */
    fun l(state: hg9?) {
        val previous = p.value as hg9?
        if (previous == state) return
        p.value = state
        val logger = w
        if (logger != null) {
            logger.i("room_connection_state", mapOf(
                "state" to xfb(state!!.name.lowercase(java.util.Locale.ROOT)),
                "from" to xfb(previous!!.name.lowercase(java.util.Locale.ROOT))
            ))
        }
    }
}
