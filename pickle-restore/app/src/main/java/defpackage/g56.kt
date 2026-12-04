package defpackage

import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sqrt
import kotlin.math.tanh

/**
 * Original src/sources/defpackage/g56.java: Jaum avatar motion state.
 * The JADX body contained two copies of the same update loop; this is the
 * single loop reconstructed from g56.smali.
 */
class g56(
    @JvmField var a: d56,
    @JvmField var b: uy4,
    @JvmField val c: Long,
) {
    @JvmField var d: f56 = f56.a
    @JvmField var e: Boolean = true
    @JvmField val f: hw1 = hw1()
    @JvmField var g: Double? = null
    @JvmField var h: Float = 0.0f
    @JvmField var i: Float = 0.0f
    @JvmField var j: Float = 0.0f
    @JvmField var k: Float = 0.0f
    @JvmField var l: uy4 = uy4.c
    @JvmField var m: uy4 = uy4.c
    @JvmField var n: Float = 0.0f
    @JvmField var o: Float = 0.0f
    @JvmField var p: Float = 0.0f
    @JvmField var q: Float = 0.0f
    @JvmField var r: Double = Double.NEGATIVE_INFINITY
    @JvmField var s: uy4 = uy4.c
    @JvmField var t: uy4 = uy4.c
    @JvmField var u: uy4 = uy4.c
    @JvmField var v: Double = 0.0
    @JvmField var w: Double = 0.0
    @JvmField var x: List<Double> = emptyList()
    @JvmField var y: r46 = r46.q
    @JvmField var z: r46 = r46.q
    @JvmField var A: Double = Double.NEGATIVE_INFINITY
    @JvmField var B: r46 = r46.q
    @JvmField var C: r46 = r46.q
    @JvmField var D: Double = Double.NEGATIVE_INFINITY
    @JvmField var E: e66 = e66.None
    @JvmField var F: Float = 0.0f
    @JvmField var G: Float = 0.0f
    @JvmField var H: Float = 0.0f

    fun a(d: Double) {
        val previous = g
        if (previous == null) {
            g = d
            return
        }
        if (d <= previous) return
        var remaining = min(d - previous, 0.25).toFloat()
        while (true) {
            if (remaining <= 0.0f) {
                g = d
                return
            }
            val step = min(remaining, 0.004166667f)
            val params = a
            var force = 0.0f
            var target = 0.0f
            var push = uy4.c
            when (dState()) {
                f56.Pressed -> target = -params.a
                f56.Dragging -> {
                    val direction = t.b(s)
                    val length = sqrt(direction.b * direction.b + direction.a * direction.a)
                    val limit = params.h
                    push = if (length > 0.0f) {
                        uy4(direction.a / length * limit, direction.b / length * limit)
                            .d(tanh(length / limit))
                    } else {
                        uy4.c
                    }
                    force = push.a * 0.55f
                    target = push.b * 0.6f
                }
                else -> Unit
            }
            if (j > 0.0f) target += min(abs(k) * 0.035f, 0.1f)
            val frequency = params.b
            val angular = frequency * 6.2831855f
            var damping = params.c
            if (this.d == f56.Pressed) damping = max(damping, 0.8f)
            val negativeSquare = (-angular) * angular
            val velocity = i
            val position = h
            val nextVelocity = ((((position - target) * negativeSquare) -
                ((damping * 2.0f * angular) * velocity)) * step) + velocity
            i = nextVelocity
            val nextPosition = (nextVelocity * step) + position
            h = min(max(nextPosition, -0.4f), 0.45f)

            if (this.d == f56.Dragging) {
                val blend = 1.0f - exp((-step) / 0.03f)
                l = l.c(push.b(l).d(blend))
                m = uy4.c
            } else {
                val next = m.c(l.d(negativeSquare).b(m.d(params.i * 2.0f * angular)).d(step))
                m = next
                l = l.c(next.d(step))
            }

            val angularVelocity = o
            val angle = n
            val nextAngular = ((((angle - force) * (-227.39572f)) -
                ((params.i * 2.0f * 15.079646f) * angularVelocity)) * step) + angularVelocity
            o = nextAngular
            n = (nextAngular * step) + angle

            val bounce = j
            val nextBounceVelocity = k - (params.e * step)
            k = nextBounceVelocity
            val nextBounce = (nextBounceVelocity * step) + bounce
            j = nextBounce
            if (nextBounce <= 0.0f) {
                val impact = -nextBounceVelocity
                j = 0.0f
                i -= params.g * impact
                p = max(p, min(impact / max(params.d, 0.01f), 1.0f))
                val rebound = impact * params.f
                k = if (rebound < 0.3f) 0.0f else rebound
            }

            val blink = (43.9823f * step) + q
            q = if (blink > 6.2831855f) blink - 6.2831855f else blink
            p *= exp((-step) / max(params.k, 0.01f))

            val builder = f
            val transitions = builder.f as ArrayList<t36>
            val expressions = builder.e as ArrayList<s36>
            val weightStep = step / max((builder.b as u36).a, 0.01f)
            val current = builder.c as String?
            val base = builder.d as ArrayList<s36>
            for (item in base) {
                val goal = if (item.a == current) 1.0f else 0.0f
                item.b = min(max(goal - item.b, -weightStep), weightStep) + item.b
            }
            base.removeAll { it.b <= 0.0f && it.a != current }
            val expression = (builder.g as String?) ?: current
            for (item in expressions) {
                val goal = if (item.a == expression) 1.0f else 0.0f
                item.b = min(max(goal - item.b, -weightStep), weightStep) + item.b
            }
            expressions.removeAll { it.b <= 0.0f && it.a != expression }
            for (transition in transitions) {
                transition.h += step
                val weight = builder.b as u36
                if (transition.b) {
                    val curve = inverseSmooth(transition.h / max(weight.e, 0.01f))
                    transition.d = lerp(1.0f, transition.c, curve, transition.c)
                    if (builder.a) {
                        transition.f = 1.0f
                        transition.g = 0.0f
                    } else {
                        val frequency2 = 6.2831855f / max(weight.b, 0.01f)
                        val current2 = transition.f
                        val damping2 = weight.c * 2.0f * frequency2
                        val velocity2 = transition.g
                        val next2 = ((((current2 - 1.0f) * ((-frequency2) * frequency2)) -
                            (damping2 * velocity2)) * step) + velocity2
                        transition.g = next2
                        transition.f = (next2 * step) + current2
                    }
                } else {
                    val curve = inverseSmooth(transition.h / max(weight.f, 0.01f))
                    transition.d = (1.0f - curve) * transition.c
                    transition.f = if (builder.a) 1.0f
                    else lerp(weight.g, transition.e, curve, transition.e)
                }
            }
            transitions.removeAll { !it.b && it.h >= (builder.b as u36).f }

            val fade = 1.0f - exp((-step) / max(0.18f, 0.01f))
            val character = F
            val characterGoal = if (E == e66.Character) 1.0f else 0.0f
            F = lerp(characterGoal, character, fade, character)
            val user = G
            val userGoal = if (E == e66.User) 1.0f else 0.0f
            G = lerp(userGoal, user, fade, user)
            if (F > 0.001f) {
                H = (step / max(0.46f, 0.05f)) + H
                if (H >= 1.0f) H -= 1.0f
            } else {
                H = 0.0f
            }
            remaining -= step
        }
    }

    fun b(d: Double): r46 {
        val elapsed = d - D
        val progress = min(max((elapsed / max(0.22f, 0.01f)).toFloat(), 0.0f), 1.0f)
        val curve = min(max(smooth(progress), 0.0f), 1.0f)
        val from = B
        val to = C
        return r46(
            r46.b(curve, from.a, to.a),
            r46.b(curve, from.b, to.b),
            r46.b(curve, from.c, to.c),
            r46.b(curve, from.d, to.d),
            r46.b(curve, from.e, to.e),
            r46.b(curve, from.f, to.f),
            from.g.c(to.g.b(from.g).d(curve)),
            r46.b(curve, from.h, to.h),
            r46.b(curve, from.i, to.i),
            r46.b(curve, from.j, to.j),
            r46.b(curve, from.k, to.k),
            r46.b(curve, from.l, to.l),
            r46.b(curve, from.m, to.m),
            r46.b(curve, from.n, to.n),
            r46.b(curve, from.o, to.o),
            r46.b(curve, from.p, to.p),
        )
    }

    fun c(random: fy4): uy4 {
        if (random.a() < 0.35) return uy4.c
        val angle = (random.a() * 2.0 * Math.PI).toFloat()
        val amplitude = (((random.a() * 0.5) + 0.5) * 0.7).toFloat()
        return uy4(
            kotlin.math.cos(angle.toDouble()).toFloat() * amplitude,
            kotlin.math.sin(angle.toDouble()).toFloat() * amplitude * 0.55f,
        )
    }

    fun d(j: Long, j2: Long, f: Float, f2: Float): oz5 {
        val random = fy4()
        random.a = (c xor (j * -7046029254386353131L)) xor (-3335678366873096957L * j2)
        return oz5(
            ((random.a() * (f2 - f)) / 2.0) + ((j2 * (f + f2)) / 2.0),
            random,
        )
    }

    private fun dState(): f56 = d

    private fun smooth(value: Float): Float {
        val clamped = value.coerceIn(0.0f, 1.0f)
        return (3.0f - clamped * 2.0f) * clamped * clamped
    }

    private fun inverseSmooth(value: Float): Float {
        val target = value.coerceIn(0.0f, 1.0f)
        var low = 0.0f
        var high = 1.0f
        repeat(20) {
            val middle = (low + high) / 2.0f
            if ((1.74f * middle * middle) - (0.74f * middle * middle * middle) < target) {
                low = middle
            } else {
                high = middle
            }
        }
        return low
    }

    private fun lerp(a: Float, b: Float, t: Float, base: Float): Float = (a - b) * t + base
}
