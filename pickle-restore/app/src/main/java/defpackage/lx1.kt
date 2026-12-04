package defpackage

import android.graphics.Bitmap
import android.graphics.BlurMaskFilter
import android.graphics.Paint
import android.net.Uri
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.ui.unit.IntSize
import androidx.compose.runtime.internal.composableLambdaInstance
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.indirect.IndirectPointerInputChange
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsPropertyReceiver
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntOffset
import java.util.ArrayList
import java.util.Collections
import kotlin.Function1
import kotlin.math.roundToInt
import kotlinx.serialization.json.JsonPrimitive

/**
 * Original src/sources/defpackage/lx1.java; cases 0..29.
 *
 * Library mappings applied here:
 * - h6f.a(f, min, max) -> Double.coerceIn (kotlin.ranges)
 * - b28 -> androidx.compose.ui.geometry.Offset (packedValue)
 * - iw5 -> androidx.compose.ui.unit.IntOffset
 * - ic7.h(double) -> kotlin.math.roundToInt
 * - jz3 -> androidx.compose.ui.unit.Density
 * - i94 -> androidx.compose.ui.graphics.drawscope.DrawScope
 * - i94.D0(...) -> DrawScope.drawRoundRect(color, topLeft, size, cornerRadius)
 * - gt2.b / gt2.e -> Color.Black / Color.White
 * - gt2.c(alpha, color) -> Color.copy(alpha = alpha)
 * - gt2.d(color) -> Color.alpha
 * - xqe.d(value) -> Color(value: Long)
 * - xqe.l(color) -> Color.toArgb()
 * - rba.c/f/g + tba -> Compose semantics contentDescription/role/selected
 * - p03(block, tracked, key) -> composableLambdaInstance(key, tracked, block)
 * - ht5 -> androidx.compose.ui.input.indirect.IndirectPointerInputChange
 * - ep8 -> androidx.compose.ui.input.pointer.PointerInputChange
 * - df9 (ReusableGraphicsLayerScope) -> androidx.compose.ui.graphics.GraphicsLayerScope (alpha)
 * - tm4.b/tm4.c -> androidx.compose.animation.fadeIn/fadeOut
 * - ah6 (LayoutNodeDrawScope) -> androidx.compose.ui.graphics.drawscope.ContentDrawScope
 * - xh1/t10/zj -> DrawScope.size/density/drawContext.canvas/nativeCanvas + Canvas(android.graphics.Canvas)
 */
class lx1(@JvmField val a: Int, @JvmField val b: Any?, @JvmField val c: Any?) :
    Function1<Any?, Any?> {
    override fun invoke(obj: Any?): Any? {
        val unit = Unit
        return when (a) {
            0 -> {
                val manager = b as dy5
                val source = c as df2
                manager.h0.invoke(obj as String, source.a)
                unit
            }
            1 -> {
                val controller = b as o23
                val action = c as b75
                (obj as GraphicsLayerScope).alpha =
                    if (controller.g) 1.0f else 1.0f - (action.invoke() as Number).toFloat()
                unit
            }
            2 -> {
                val store = b as v14
                val coordinate = c as lq7
                val painter = obj as DrawScope
                val state: u14 = synchronized(store.a) {
                    var value = store.j
                    if (value == null || store.i != store.h) {
                        value = u14(ArrayList(store.b), store.c, store.d)
                        store.j = value
                        store.i = store.h
                    }
                    value!!
                }
                val stamp = coordinate.longValue
                val start = state.c
                val level = state.b
                val position = if (start <= 0) level.toDouble()
                else ((stamp - start) / 1.0E9 / 0.05).coerceIn(0.0, 1.0) + level
                val density = painter.density
                val f = (3.0 * density).toFloat()
                val f2 = (6.0 * density).toFloat()
                val f3 = (density * 12.0).toFloat()
                rdc.a
                val base = Color.White
                val shade = rdc.b(
                    Color(4290295992L).value.toLong(),
                    base.copy(alpha = 0.48f).value.toLong())
                val dark = rdc.b(
                    Color(4292467161L).value.toLong(),
                    base.copy(alpha = 0.35f).value.toLong())
                var floor = kotlin.math.floor(position).toInt()
                val min = floor - (painter.size.width / f2).toInt() - 2
                val count = state.b - state.a!!.size
                while (floor >= min) {
                    val half = f / 2.0f
                    val x = painter.size.width + half -
                        ((position - floor) * f2).toFloat()
                    if (x < -f / 2.0f) return unit
                    val inside = floor >= 0 && floor < state.b
                    val height = if (!inside || floor < count) f else
                        (f3 - f) * (state.a!![floor - count] as Number).toFloat() + f
                    val color = if (inside) shade else dark
                    painter.drawRoundRect(
                        Color(color.toULong()),
                        Offset(x - half, (painter.size.height - height) / 2.0f),
                        Size(f, height),
                        CornerRadius(half, half))
                    floor--
                }
                unit
            }
            3 -> {
                (b as ll2).a[c as ml2] = obj as androidx.compose.ui.layout.LayoutCoordinates
                unit
            }
            4 -> {
                val renderer = b as zl3
                val surface = c as c62
                obj as androidx.compose.runtime.DisposableEffectScope
                renderer.b = surface
                ep(6, surface, renderer)
            }
            5 -> {
                val room = b as String
                val revision = c as i72
                (obj as brb).a("rooms", room,
                    "UPDATE rooms SET read_acked_seq = max(read_acked_seq, ?) WHERE room_id = ? AND log_epoch IS ?",
                    revision.a, room, revision.b)
            }
            6 -> {
                val id = b as z79
                val seq = c as z79
                val row = obj as th3
                if (row.a.p0()) {
                    id.a = row.f("id")
                    seq.a = row.d("seq")
                }
                unit
            }
            7 -> {
                val first = b as jn7
                val second = c as jn7
                val scope = obj as AnimatedContentTransitionScope<*>
                with(scope) {
                    (fadeIn(kme.l(first)) togetherWith fadeOut(kme.l(second))).using(
                        SizeTransform(clip = false) { _, _ ->
                            // Original zn role 9 returns the same generic animation spec.
                            @Suppress("UNCHECKED_CAST")
                            (kme.l(first) as FiniteAnimationSpec<IntSize>)
                        })
                }
            }
            8 -> {
                val state = b as bb2
                val next = (c as nd2).a((obj as Number).toInt())
                (state.a as lr7).value = if (next != null) next.a!!.b else 0
                unit
            }
            9 -> {
                val center = b as eb2
                val canvas = c as Density
                obj as Density
                IntOffset(
                    (((center.a - center.c / 2.0) * canvas.density).roundToInt().toLong() shl 32)
                        or (((center.b - center.d / 2.0) * canvas.density).roundToInt().toLong() and 4294967295L))
            }
            10 -> {
                qce.f(b as ye3, null, null, b11(c as sr3, (obj as Number).toInt(), null, 6), 3)
                unit
            }
            11 -> {
                (b as pz5).a.value = (c as List<*>)[(obj as Number).toInt()] as String
                unit
            }
            12 -> (b as Map<*, *>)[(c as List<*>)[(obj as Number).toInt()]] as Bitmap?
            13 -> {
                val opacity = (b as b75).invoke() as Number
                val masks = c as List<job>
                val layer = obj as ContentDrawScope
                val alpha = opacity.toFloat()
                if (alpha > 0.0f && masks.isNotEmpty()) {
                    val width = kotlin.math.ceil(layer.size.width.toDouble()).toInt()
                    val height = kotlin.math.ceil(layer.size.height.toDouble()).toInt()
                    val context = layer.drawContext
                    if (width > 0 && height > 0) {
                        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
                        val original = context.canvas
                        context.canvas = Canvas(android.graphics.Canvas(bitmap))
                        try {
                            layer.drawContent()
                            context.canvas = original
                            for (effect in masks) {
                                val base = zb5.a(effect.a, Color.Black.value.toLong())
                                val tint = Color(base.toULong()).alpha * alpha
                                if (tint > 0.0f) {
                                    val radius = (layer.density * effect.b * alpha).toFloat()
                                    val blur = if (radius > 0.5f) (radius - 0.5f) / 0.57735f else 0.0f
                                    val brush = Paint(1)
                                    if (blur > 0.0f) brush.maskFilter = BlurMaskFilter(blur, BlurMaskFilter.Blur.NORMAL)
                                    val offset = IntArray(2)
                                    val mask = bitmap.extractAlpha(brush, offset)
                                    val stroke = Paint(1)
                                    stroke.color = Color(base.toULong()).copy(alpha = tint).toArgb()
                                    val surface = context.canvas.nativeCanvas
                                    surface.save()
                                    surface.translate(
                                        (effect.c * alpha * layer.density).toFloat(),
                                        (effect.d * alpha * layer.density).toFloat())
                                    surface.drawBitmap(mask, offset[0].toFloat(), offset[1].toFloat(), stroke)
                                    surface.restore()
                                    mask.recycle()
                                }
                            }
                            bitmap.recycle()
                        } catch (error: Throwable) {
                            context.canvas = original
                            throw error
                        }
                    }
                }
                layer.drawContent()
                unit
            }
            14 -> {
                val controller = b as hz5
                val params = c as xi2
                controller.a.h(params.c, JsonPrimitive(obj as Boolean), null)
                unit
            }
            15 -> {
                val focus = b as oc0
                val scope = c as ye3
                val value = (obj as Offset).packedValue
                if (focus.g() == bw1.b && !((focus.h as lr7).value as Boolean)) {
                    qce.f(scope, null, null, er(focus, value, null, 3), 3)
                }
                unit
            }
            16 -> {
                val listener = b as dy5
                val event = c as qe2
                listener.z.invoke(obj as zq1, event.a!!.b)
                unit
            }
            17 -> {
                val state = b as v7
                val next = (c as nd2).a((obj as Number).toInt())
                (state.c as lr7).value = next?.a
                unit
            }
            18 -> {
                val owner = b as dy5
                val picker = c as cz1
                val path = (obj as Uri).toString()
                owner.h0.invoke(path, picker.a)
                unit
            }
            19 -> {
                val name = b as String
                val value = c as Boolean?
                val destination = obj as SemanticsPropertyReceiver
                destination.contentDescription = name
                destination.role = Role.Button
                if (value != null) destination.selected = value
                unit
            }
            20 -> {
                val observer = c as u79
                val changed = observer.a || (obj as la5).C(b as IndirectPointerInputChange)
                observer.a = changed
                !changed
            }
            21 -> {
                val observer = c as u79
                val changed = observer.a || (obj as la5).Y(b as PointerInputChange)
                observer.a = changed
                !changed
            }
            22 -> {
                val data = b as List<*>
                val downstream = c as wg
                val scope = obj as uk6
                scope.a.c(data.size,
                    tk6(uq0(3, vg(9, 0.toByte()), data), za2(data, 1),
                        composableLambdaInstance(2039820996, true, ps2(data, downstream))))
                unit
            }
            23 -> {
                val model = b as x23
                val callback = c as Function1<Any?, Any?>?
                obj as androidx.compose.runtime.DisposableEffectScope
                model.a = callback
                // Original fc case 14 clears this callback when disposed.
                object : androidx.compose.runtime.DisposableEffectResult {
                    override fun dispose() { model.a = null }
                }
            }
            24 -> {
                val controller = b as c53
                val navigator = c as wz9
                val call = obj as String
                ry9.a
                val params = Collections.singletonMap("call_id", JsonPrimitive(call))
                val account = controller.a.l0.j.getValue() as sv2
                val action = ex9.b("phoneCallTranscript", params, account)
                if (action != null) wz9.K(navigator, action, null, null, 14)
                unit
            }
            25 -> {
                qce.f(b as ye3, null, null, e63(c as l24, obj as f34, null, 0), 3)
                unit
            }
            26 -> {
                val callback = b as f24
                val controller = c as c53
                callback.c(obj as Boolean)
                controller.t.j?.complete(false)
                unit
            }
            27 -> {
                c73.u(b as c53, obj as zq1, c as String)
                unit
            }
            28 -> {
                qce.f(b as ye3, null, null, e63(c as tz9, obj as String, null, 5), 3)
                unit
            }
            else -> {
                qce.f((b as c53).a.c, null, null, c83(c as b75, null, 0), 3)
                unit
            }
        }
    }
}
