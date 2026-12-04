package defpackage

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.ln
import kotlin.math.sin

/**
 * Original src/sources/defpackage/hw1.java, active builder part.
 *
 * Restored: fields, no-arg constructor, b() and d(). The large c() pose
 * composition and the unused a()/e()/context constructor remain in the
 * original Java for the next pass.
 */
class hw1 {
    @JvmField var a: Boolean = false
    @JvmField var b: Any? = null
    @JvmField var c: Any? = null
    @JvmField var d: Any? = null
    @JvmField var e: Any? = null
    @JvmField var f: Any? = null
    @JvmField var g: Any? = null

    constructor() {
        b = u36()
        d = ArrayList<Any?>()
        e = ArrayList<Any?>()
        f = ArrayList<Any?>()
    }

    /** Original hw1.b: sum of active weights clamped to one. */
    fun b(): Float {
        if (a) return 0.0f
        var total = 0.0f
        for (entry in d as ArrayList<*>) {
            total += smooth((entry as s36).b)
        }
        return minOf(total, 1.0f)
    }

    /** Original hw1.d: resolve the activity key and maintain crossfade state. */
    fun d(str: String?, z: Boolean) {
        val weights = e as ArrayList<Any?>
        val base = d as ArrayList<Any?>
        val transitions = f as ArrayList<Any?>
        val asset = p36.f.value
        val definition = if (str != null) asset.c[str] else null
        val id = definition?.a
        c = id
        if (definition != null) {
            val transition = definition.c
            if (!definition.d || transition != null) g = transition
        } else {
            g = null
        }
        if (id != null && base.none { (it as s36).a == id }) {
            base.add(s36(id, 0.0f))
        }
        val expression = (g as String?) ?: (c as String?)
        if (expression != null && asset.d[expression] != null &&
            weights.none { (it as s36).a == expression }
        ) {
            weights.add(s36(expression, 0.0f))
        }
        for (entry in transitions) {
            val transition = entry as t36
            val active = transition.a == (g as String?)
            if (transition.b != active) {
                transition.b = !transition.b
                transition.c = transition.d
                transition.e = transition.f
                transition.g = 0.0f
                transition.h = 0.0f
            }
        }
        val current = g as String?
        if (current != null && transitions.none { (it as t36).a == current }) {
            val blend = (b as u36).d
            transitions.add(t36(current, 0.0f, 0.0f, blend, blend, 192))
            while (transitions.size > 2) transitions.removeAt(0)
        }
        if (z) return
        val target = c as String?
        base.clear()
        if (target != null) base.add(s36(target, 1.0f))
        val targetExpression = (g as String?) ?: target
        val selected = ArrayList<Any?>()
        for (entry in weights) {
            if ((entry as s36).a == targetExpression) selected.add(entry)
        }
        val promoted = ArrayList<Any?>()
        for (entry in selected) promoted.add(s36((entry as s36).a, 1.0f))
        weights.clear()
        weights.addAll(promoted)
        val activeTransitions = ArrayList<Any?>()
        for (entry in transitions) {
            if ((entry as t36).b) activeTransitions.add(entry)
        }
        val promotedTransitions = ArrayList<Any?>()
        for (entry in activeTransitions) {
            promotedTransitions.add(t36((entry as t36).a, 1.0f, 1.0f, 1.0f, 1.0f, 64))
        }
        transitions.clear()
        transitions.addAll(promotedTransitions)
    }

    /** Original hw1.c: compose the weighted activity/expression pose. */
    fun c(d: Double, appearance: v36, pose: j56): r36 {
        val asset = p36.f.value
        val base = d as ArrayList<s36>
        val expressions = e as ArrayList<s36>
        val transitions = f as ArrayList<t36>
        if (base.isEmpty() && transitions.isEmpty() && expressions.isEmpty()) return r36()

        val baseWeights = base.map { smooth(it.b) }.toMutableList()
        var total = baseWeights.sum()
        if (total > 1.0f) {
            for (index in baseWeights.indices) baseWeights[index] = baseWeights[index] / total
        }
        val tint = HashMap<String, wy4>()
        var sumA = 0.0f
        var sumB = uy4.c
        var sumC = 0.0f
        var sumD = uy4.c
        var sumE = uy4.c
        var sumF = uy4.c
        var sumG = 0.0f
        var sumH = 0.0f
        var sumI = 0.0f
        var sumJ = 0.0f

        for ((index, item) in base.withIndex()) {
            val weight = baseWeights[index]
            if (weight <= 0.0f) continue
            val definition = asset.c[item.a] ?: continue
            val motion = definition.b
            val expression = definition.c
            if (expression != null) {
                val array = motion.f
                val color = if (array.isEmpty()) wy4.d else {
                    val selected = motion.B(d, asset.a)
                    val start = selected.a * 3
                    val next = selected.b * 3
                    val t = selected.c
                    wy4(
                        array[start] + (array[next] - array[start]) * t,
                        array[start + 1] + (array[next + 1] - array[start + 1]) * t,
                        array[start + 2] + (array[next + 2] - array[start + 2]) * t,
                    )
                }
                tint[expression] = color.a(weight)
            }
            val sample = if (a) e56() else {
                val selected = motion.B(d, asset.a)
                val start = selected.a
                val next = selected.b
                val t = selected.c
                val params = motion.d
                val dominant = if (params[start * 5 + 2] >= params[next * 5 + 2]) start else next
                val rotation = JaumMotionFrames.F(motion, start, next, t, 0)
                val logScale = uy4(
                    ln(JaumMotionFrames.F(motion, start, next, t, 1).toDouble()).toFloat(),
                    ln(JaumMotionFrames.F(motion, start, next, t, 2).toDouble()).toFloat(),
                )
                val shear = JaumMotionFrames.F(motion, start, next, t, 3)
                val offset = uy4(
                    JaumMotionFrames.F(motion, start, next, t, 4),
                    JaumMotionFrames.F(motion, start, next, t, 5),
                )
                val taper = uy4(
                    JaumMotionFrames.F(motion, start, next, t, 6),
                    JaumMotionFrames.F(motion, start, next, t, 7),
                )
                val gaze = uy4(
                    JaumMotionFrames.G(motion, start, next, t, 0),
                    JaumMotionFrames.G(motion, start, next, t, 1),
                )
                val lid = JaumMotionFrames.G(motion, start, next, t, 2)
                val dominantIndex = dominant * 5
                val lift = params[dominantIndex + 3]
                val arc = params[dominantIndex + 4]
                val lightArray = motion.e
                val light = if (lightArray.isEmpty()) 0.0f
                else (lightArray[next] - lightArray[start]) * t + lightArray[start]
                e56(rotation, logScale, shear, offset, taper, gaze, lid, lift, arc, light)
            }
            sumA += sample.a * weight
            sumB = sumB.c(sample.b.d(weight))
            sumC += sample.c * weight
            sumD = sumD.c(sample.d.d(weight))
            sumE = sumE.c(sample.e.d(weight))
            sumF = sumF.c(sample.f.d(weight))
            sumG += sample.g * weight
            sumJ += sample.j * weight
            sumH += sample.h * sample.g * weight
            sumI += sample.i * sample.g * weight
        }
        val aggregate = e56(
            sumA, sumB, sumC, sumD, sumE, sumF, sumG,
            if (sumG > 1.0E-4f) sumH / sumG else 0.0f,
            if (sumG > 1.0E-4f) sumI / sumG else 0.0f,
            sumJ,
        )

        val expressionWeights = expressions.map { smooth(it.b) }.toMutableList()
        var expressionTotal = expressionWeights.sum()
        if (expressionTotal > 1.0f) {
            for (index in expressionWeights.indices) {
                expressionWeights[index] = expressionWeights[index] / expressionTotal
            }
        }
        var log = 0.0f
        var offset = sumD
        for ((index, item) in expressions.withIndex()) {
            val weight = expressionWeights[index]
            val byMaterial = asset.d[item.a] ?: continue
            val byGlyph = byMaterial[appearance.b] ?: continue
            val color = byGlyph[appearance.a] ?: continue
            log += ln(color.a.toDouble()).toFloat() * weight
            offset = uy4(offset.a + color.b * weight, offset.b + color.c * weight)
        }

        val transformed = y36(appearance.a.a(), aggregate, pose)
        val column0 = transformed.e.a
        val column1 = transformed.e.b
        val shapeG = transformed.g
        val shapeC = transformed.c
        val shapeB = transformed.b
        val props = ArrayList<n56>()
        var light: m56? = null
        val lightScale = aggregate.j

        for (transition in transitions) {
            val prop = asset.b[transition.a] ?: continue
            val byMaterial = prop.i[appearance.b] ?: continue
            val xy = byMaterial[appearance.a] ?: continue
            val scale = xy.d
            var position = uy4(xy.a, xy.b)
            val rotation: Float
            if (prop.f) {
                rotation = xy.c
            } else {
                val local = transformed.a(position).b(shapeB).a(shapeC)
                val f21 = shapeG.a
                val f22 = local.b
                val f23 = f21 * f22
                val f24 = shapeC.a
                val f25 = f23 / f24
                val f26 = shapeG.b
                val f27 = (f22 * f26) / f24
                val f28 = local.a
                val f29 = shapeC.b
                val f30 = (f21 * f28) / f29
                val f31 = (f28 * f26) / f29
                val joint = transformed.a.b
                val f32 = joint.a
                val f33 = transformed.a.c * f32
                val f34 = joint.b
                val f35 = column0.a + f25
                val f36 = column0.b + f27
                val f37 = column1.a + f30
                val f38 = column1.b + f31
                val angle = atan2(
                    (f32 * f36 - (f37 * f34 + f35 * f33)).toDouble(),
                    (f35 * f32 + f38 * f34 + f36 * f33).toDouble(),
                ).toFloat()
                val color = tint[transition.a] ?: wy4.d
                val local2 = transformed.a(position).b(shapeB).a(shapeC)
                val anchor = shapeB.c(transformed.f)
                val local3 = transformed.a(position).b(shapeB)
                position = uy4(
                    anchor.a + column1.a * local3.b + column0.a * local3.a,
                    anchor.b + column1.b * local3.b + column0.b * local3.a,
                ).c(shapeG.d(local2.a * local2.b))
                val cosine = cos(angle.toDouble()).toFloat()
                val sine = sin(angle.toDouble()).toFloat()
                position = uy4(
                    position.a + (cosine * color.b - sine * color.c),
                    position.b + (cosine * color.c + sine * color.b),
                )
                rotation = angle + color.a + xy.c
            }
            props.add(n56(transition.a, position, rotation, scale * transition.f, transition.d))
            val source = prop.h
            if (light == null && source != null && lightScale > 0.0f && transition.d > 0.0f) {
                val local = source.a.b(prop.g)
                val factor = scale / prop.d
                val lightOffset = uy4(local.a * factor, local.b * (-1.0f) * factor)
                val cosine = cos(rotation.toDouble()).toFloat()
                val sine = sin(rotation.toDouble()).toFloat()
                val oriented = uy4(
                    position.a + (cosine * lightOffset.a - sine * lightOffset.b),
                    position.b + (cosine * lightOffset.b + sine * lightOffset.a),
                )
                light = m56(
                    wy4(oriented.a, oriented.b, source.b),
                    source.c,
                    source.d.a(lightScale).a(transition.d),
                    source.e,
                )
            }
        }
        return r36(aggregate, b(), props, light, exp(log.toDouble()).toFloat(), offset)
    }

    private fun smooth(value: Float): Float {
        val clamped = value.coerceIn(0.0f, 1.0f)
        return (3.0f - clamped * 2.0f) * clamped * clamped
    }
}
