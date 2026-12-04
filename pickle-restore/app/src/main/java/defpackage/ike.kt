package defpackage

import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * Original src/sources/defpackage/ike.java, active uniform builder i().
 *
 * The original JADX body duplicated the whole tail and inverted the ltb null
 * checks (`!= null || (x = (xy4) ltb.a) == null`). The Smali method is the
 * source of truth here: missing ltb entries fall back to the zero vector, and
 * the two prop slots use indexes 0 and 1.
 */
object ike {
    @JvmStatic
    fun i(appearance: v36, pose: j56, size: uy4, framing: t46, f: Float): d66 {
        val glyph = appearance.a
        val material = appearance.b
        val shape = glyph.a()
        val surface = appearance.d
        val side = max(min(size.a, size.b), 1.0f)
        val activity = pose.l ?: r36()
        val frame = framing.a(shape, side, activity)
        val scale = frame.first
        val center = frame.second
        val bounds = shape.b
        val centerX = (bounds.a + bounds.c) / 2.0f
        val centerY = bounds.b
        val cells = p46.e.value
        val asset = p36.f.value
        val cell = cells.a(glyph, material)
        val encoding = cells.b.getValue(material)
        val eyeColor = gamma(cell.e)
        val materialColor = gamma(glyph.b(material))
        val expression = pose.k
        val offset = expression.g
        val offsetX = offset.a * 0.035f
        val offsetY = offset.b * 0.026f
        val motion = activity.a
        val transform = lieTransform(motion)
        val light = activity.d
        val slots = arrayOfNulls<ltb>(2)
        var outlineCount = 0.0f
        for ((index, raw) in activity.c.take(2).withIndex()) {
            val prop = raw as n56
            val definition = asset.b[prop.a] ?: continue
            val propScale = definition.d / max(prop.d, 1.0E-4f)
            val cosine = cos(prop.c.toDouble()).toFloat() * propScale
            val sine = sin(prop.c.toDouble()).toFloat() * propScale
            val anchor = definition.g
            val position = prop.b
            val a0 = xy4(
                cosine,
                sine,
                anchor.a - (sine * position.b + cosine * position.a),
                prop.e,
            )
            val a1 = xy4(
                sine,
                -cosine,
                anchor.b - (sine * position.a - cosine * position.b),
                1.0f / propScale,
            )
            val base = definition.c
            slots[index] = ltb(a0, a1, xy4(base.a, base.b, outlineCount, definition.e.size.toFloat()))
            outlineCount += definition.e.size
        }
        val cellRect = cell.a
        val cellBox = xy4(cellRect.a, cellRect.d, cellRect.c - cellRect.a, cellRect.d - cellRect.b)
        val recolor = if (appearance.c != null && appearance.c!!.a() != glyph) {
            cell.f[appearance.c]
        } else {
            null
        }
        val tone = xy4(
            encoding.a,
            encoding.b,
            recolor?.a ?: 1.0f,
            recolor?.b ?: 1.0f,
        )
        val recolorColor = if (recolor != null) {
            xy4(recolor.c.a, recolor.c.b, recolor.c.c, encoding.c)
        } else {
            xy4(0.0f, 0.0f, 0.0f, encoding.c)
        }
        val nativeColor = xy4(materialColor.a, materialColor.b, materialColor.c, 0.0f)
        val transformA = xy4(pose.a.a, pose.a.b, pose.b.a, pose.b.b)
        val transformB = xy4(centerX, centerY, pose.c, pose.f)
        val transformC = xy4(pose.d.a, pose.d.b, pose.e.a, pose.e.b)
        val frameB = xy4(
            pose.g,
            pose.h,
            if (framing.d) side / 2.0f else 0.0f,
            framing.c,
        )
        val eyeLeft = xy4(cell.c.a.a, cell.c.a.b, cell.c.b.a / 2.0f, cell.c.b.b / 2.0f)
        val eyeRight = xy4(cell.d.a.a, cell.d.a.b, cell.d.b.a / 2.0f, cell.d.b.b / 2.0f)
        val eyeMisc = xy4(cell.c.c, cell.d.c, cells.a, expression.f)
        val eyeExtra = cell.c.d
        val eyeExtra2 = cell.d.d
        val propOffset = xy4(offsetX, offsetY, 0.0f, 0.0f)
        val expr0 = xy4(expression.a, expression.b, expression.c, 0.0f)
        val expr1 = xy4(expression.h, expression.i, expression.j, 0.0f)
        val expr2 = xy4(expression.k, expression.l, expression.m, expression.n)
        val expr3 = xy4(expression.o, expression.p, pose.i, pose.j)
        val halo = cell.g?.let {
            xy4(it.a.a, it.a.d, it.a.c - it.a.a, it.a.d - it.a.b)
        } ?: xy4.e
        val distort = xy4(transform.a.a, transform.a.b, transform.b.a, transform.b.b)
        val deform0 = xy4(motion.d.a, motion.d.b, expression.e, expression.d)
        val deform1 = xy4(motion.e.a, motion.e.b, 0.0f, 0.0f)
        val light0 = light?.let { xy4(it.a.a, it.a.b, it.a.c, it.b) } ?: xy4.e
        val light1 = light?.let { xy4(it.c.a, it.c.b, it.c.c, it.d) } ?: xy4.e
        val slot0 = slots[0]
        val slot1 = slots[1]
        val prop0A = slot0?.a as? xy4 ?: xy4.e
        val prop0B = slot0?.b as? xy4 ?: xy4.e
        val prop0C = slot0?.c as? xy4 ?: xy4.e
        val prop1A = slot1?.a as? xy4 ?: xy4.e
        val prop1B = slot1?.b as? xy4 ?: xy4.e
        val prop1C = slot1?.c as? xy4 ?: xy4.e

        return d66(
            xy4(size.a, size.b, scale, f),
            xy4(center.a, center.b, shape.a.size.toFloat(), material.ordinal.toFloat()),
            xy4(materialColor.a, materialColor.b, materialColor.c, 1.0f),
            shape.b(),
            xy4(1.0f, surface.a, 0.0f, surface.b),
            xy4(surface.c, surface.d, surface.e, surface.f),
            xy4(surface.g, 0.07f, framing.f.a, framing.f.b),
            surface.h,
            surface.i,
            surface.j,
            xy4(eyeColor.a, eyeColor.b, eyeColor.c, 0.0f),
            cellBox,
            tone,
            recolorColor,
            nativeColor,
            transformA,
            transformB,
            transformC,
            frameB,
            eyeLeft,
            eyeRight,
            eyeMisc,
            eyeExtra,
            eyeExtra2,
            propOffset,
            expr0,
            expr1,
            expr2,
            expr3,
            xy4(centerX, centerY, expression.g.a, expression.g.b),
            halo,
            distort,
            deform0,
            deform1,
            light0,
            light1,
            prop0A,
            prop0B,
            prop0C,
            prop1A,
            prop1B,
            prop1C,
        )
    }

    @JvmStatic
    fun d(color: wy4): wy4 = wy4(e(color.a), e(color.b), e(color.c))

    @JvmStatic
    fun e(f: Float): Float =
        if (f <= 0.04045f) f / 12.92f else ((f + 0.055f) / 1.055f).pow(2.4f)

    private fun gamma(color: wy4): wy4 = d(color)

    private fun lieTransform(motion: e56): vy4 {
        val cosine = cos(motion.a.toDouble()).toFloat()
        val sine = sin(motion.a.toDouble()).toFloat()
        val x = exp(motion.b.a.toDouble()).toFloat()
        val y = exp(motion.b.b.toDouble()).toFloat()
        val shear = motion.c * y
        return vy4(
            uy4(-sine * 0.0f + cosine * x, 0.0f * cosine + x * sine),
            uy4(-sine * y + cosine * shear, cosine * y + sine * shear),
        )
    }
}
