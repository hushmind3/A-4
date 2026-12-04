package defpackage

import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min

// Original: src/sources/defpackage/x46.java (avatar motion frame runnable)
class x46(@JvmField val b: g56, @JvmField val c: Long, @JvmField val a: Int) : Runnable {
    override fun run() {
        val motion = b
        val now = c / 1.0e9
        motion.a(now)
        if (a == 0) {
            motion.d = f56.Idle
            return
        }
        when (motion.d) {
            f56.Idle -> return
            f56.Dragging -> {
                motion.o += motion.u.a * 0.9f
                motion.i += hypot(motion.l.a, motion.l.b) * 3.0f
                motion.p = 1.0f
                motion.z = r46.r
                motion.A = now + 0.9
            }
            f56.Pressed -> {
                motion.k = max(motion.k,
                    (min((now - motion.w) / 0.3, 1.0).toFloat() * 0.35f + 0.65f) * motion.a.d)
                motion.p = 1.0f
                if (now - motion.w <= 0.35) {
                    val recent = motion.x.filter { now - it <= 2.4 } + now
                    motion.x = recent
                    if (recent.size >= 4) {
                        motion.x = emptyList()
                        motion.r = now
                        motion.i -= 0.6f
                        motion.z = r46.s
                        motion.A = now + 2.6
                    } else if (motion.z != r46.s || now >= motion.A) {
                        motion.z = r46.r
                        motion.A = now + 1.1
                    }
                }
            }
        }
        motion.d = f56.Idle
    }
}
