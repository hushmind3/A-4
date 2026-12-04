package defpackage

import android.hardware.camera2.CaptureResult
import android.util.Log
import android.view.TextureView
import androidx.camera.camera2.pipe.Result3A
import androidx.camera.core.CameraControl
import androidx.camera.core.Logger
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.ui.draw.CacheDrawScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.semantics.SemanticsPropertyReceiver
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.stateDescription
import androidx.media3.exoplayer.ExoPlayer
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.ExperimentalCoroutinesApi

/**
 * Original src/sources/defpackage/pp.java.
 *
 * R8 merged seven unrelated lambdas into this dispatcher. The library parts are
 * expressed with the installed official APIs instead of the obfuscated copies:
 *
 * - case 0 (np): Modifier.drawWithCache onDraw block. bn = ImageBitmap,
 *   cu0 = ColorFilter, ah6 = ContentDrawScope, i94.t0 = DrawScope.drawImage,
 *   (zl3)F = translate(center)/scale/translate(center) on Canvas.
 * - case 1 (wv1): Modifier.drawWithCache onBuildDrawCache block.
 *   f51 = CacheDrawScope, ik9/y09 = RoundedCornerShape/CornerSize,
 *   jk9.a = RoundedCornerShape(50), o1 case 28 = drawOutline(outline, color).
 * - case 2 (q92): app-only SQLite mirror update.
 * - case 3 (mc1): CameraX FocusMeteringControl completion callback.
 *   yy2 = CompletableDeferred<Unit>, qu3 = Deferred<Result3A>,
 *   fe9 = androidx.camera.camera2.pipe.Result3A, wm = FrameMetadata,
 *   sme = androidx.camera.core.Logger, ig0.v = OperationCanceledException.
 * - case 4 (mk7): Material3 SheetState construction (vka = SheetValue).
 * - case 5 (dza): semantics {} block (rba/pba/tba = semantics extensions).
 * - case 6 (w5c): app TextureView video output.
 *   o6c/l6c/w5c are app classes and remain unresolved until they are restored.
 *   sq4 (ExoPlayerImpl) is the official ExoPlayer API here; o6c.a must hold
 *   ExoPlayer when o6c is restored.
 */
class pp : Function1<Any?, Any?> {
    @JvmField val a: Int
    @JvmField val b: Any?
    @JvmField val c: Boolean
    @JvmField val d: Any?
    @JvmField val e: Any?

    constructor(action: b75, flag: Boolean, controller: ImageBitmap, view: ColorFilter) {
        a = 0
        b = action
        c = flag
        d = controller
        e = view
    }
    constructor(first: Any?, second: Any?, third: Any?, flag: Boolean, kind: Int) {
        a = kind
        b = first
        d = second
        e = third
        c = flag
    }
    constructor(first: Any?, second: Any?, flag: Boolean, third: Any?, kind: Int) {
        a = kind
        b = first
        d = second
        c = flag
        e = third
    }
    constructor(flag: Boolean, first: Any?, second: Any?, third: Any?, kind: Int) {
        a = kind
        c = flag
        b = first
        d = second
        e = third
    }

    @Suppress("UNCHECKED_CAST")
    @OptIn(ExperimentalMaterial3Api::class, ExperimentalCoroutinesApi::class)
    override fun invoke(obj: Any?): Any? {
        val unit = Unit
        val flag = c
        val fourth = e
        val third = d
        val second = b
        return when (a) {
            0 -> {
                // np case 0: Modifier.drawWithCache block drawing an ImageBitmap.
                val image = third as ImageBitmap
                val colorFilter = fourth as ColorFilter
                val scope = obj as ContentDrawScope
                scope.drawContent()
                val action = second as b75
                if (action() as Boolean) {
                    if (flag) {
                        // (zl3.F)(-1.0f, 1.0f, size) mirrors horizontally around the center.
                        val size = scope.drawContext.size
                        val savedSize = size
                        val canvas = scope.drawContext.canvas
                        canvas.save()
                        try {
                            canvas.translate(size.width / 2.0f, size.height / 2.0f)
                            canvas.scale(-1.0f, 1.0f)
                            canvas.translate(-size.width / 2.0f, -size.height / 2.0f)
                            scope.drawImage(image, colorFilter = colorFilter)
                        } finally {
                            canvas.restore()
                            scope.drawContext.size = savedSize
                        }
                    } else {
                        scope.drawImage(image, colorFilter = colorFilter)
                    }
                }
                unit
            }
            1 -> {
                // wv1 case 1: Modifier.drawWithCache block returning a DrawResult.
                val callback = fourth as b75
                val scope = obj as CacheDrawScope
                var first = scope.density * ((second as b75).invoke() as Number).toFloat()
                var secondValue = scope.density * ((third as b75).invoke() as Number).toFloat()
                val thirdValue = scope.density * 20.0f
                val left = if (flag) first else thirdValue
                if (flag) first = thirdValue
                val right = if (!flag) secondValue else thirdValue
                if (!flag) secondValue = thirdValue
                val defaultShape = RoundedCornerShape(50) // jk9.a, unused in the original
                val outline = RoundedCornerShape(
                    topStart = CornerSize(left),
                    topEnd = CornerSize(first),
                    bottomEnd = CornerSize(right),
                    bottomStart = CornerSize(secondValue),
                ).createOutline(scope.size, scope.layoutDirection, scope)
                scope.onDrawWithContent {
                    drawOutline(outline, callback.invoke() as Color)
                    drawContent()
                }
            }
            2 -> {
                val host = second as q92
                val room = third as String
                val episode = fourth as om2
                val database = obj as brb
                q92.n(database, room)
                database.a("messages", room,
                    "DELETE FROM messages WHERE room_id = ? AND NOT (origin = 'send' AND seq IS NULL)", room)
                database.a("reactions", room, "DELETE FROM reactions WHERE room_id = ?", room)
                database.a("card_states", room, "DELETE FROM card_states WHERE room_id = ?", room)
                if (flag) database.a("messages", room,
                    "UPDATE messages SET send_after_seq = 0 WHERE room_id = ? AND seq IS NULL", room)
                val value = if (flag) 1L else 0L
                database.a("rooms", room,
                    "UPDATE rooms SET log_epoch = NULL, projection_version = NULL, cursor_seq = 0,\n    backfill_seq = NULL, backfill_done = 0,\n    read_seq = CASE WHEN ? THEN 0 ELSE read_seq END,\n    read_acked_seq = CASE WHEN ? THEN 0 ELSE read_acked_seq END,\n    hidden_seq = CASE WHEN ? THEN 0 ELSE hidden_seq END\nWHERE room_id = ?",
                    value, value, value, room)
                host.G(database, room, episode)
                database.a("rooms", room,
                    "UPDATE rooms SET hidden_seq = cursor_seq WHERE room_id = ? AND hidden_seq > cursor_seq", room)
            }
            3 -> {
                // mc1 case 3: FocusMeteringControl completion callback.
                val resultDeferred = second as CompletableDeferred<Unit>
                val deferred = third as Deferred<Result3A>
                val failure = obj as Throwable?
                if (failure != null) {
                    if (Logger.isWarnEnabled("CXCP"))
                        Log.w("CXCP", "propagateToFocusMeteringResultDeferred: completed exceptionally!", failure)
                    resultDeferred.completeExceptionally(failure)
                } else {
                    val response = deferred.getCompleted()
                    if (Logger.isDebugEnabled("CXCP"))
                        Log.d("CXCP", "propagateToFocusMeteringResultDeferred: result3A = " + response)
                    if (response.status.value == 4) {
                        resultDeferred.completeExceptionally(
                            CameraControl.OperationCanceledException("Camera is not active."))
                    } else if (response.status.value == 2) {
                        resultDeferred.complete(unit)
                    } else {
                        // The original also read the captured FocusMeteringControl's
                        // available AF modes here, but the contains() result was discarded
                        // and that field is private in the installed CameraX API.
                        val metadata = response.frameMetadata
                        if (metadata != null) CaptureResult.CONTROL_AF_STATE.javaClass
                        resultDeferred.complete(unit)
                    }
                }
                unit
            }
            4 -> SheetState(
                skipPartiallyExpanded = flag,
                positionalThreshold = second as () -> Float,
                velocityThreshold = third as () -> Float,
                initialValue = obj as SheetValue,
                confirmValueChange = fourth as (SheetValue) -> Boolean,
            )
            5 -> {
                // dza case 5: semantics {} block.
                val key = second as String?
                val str = third as String?
                val enabled = fourth as Boolean?
                val receiver = obj as SemanticsPropertyReceiver
                if (flag) receiver.isTraversalGroup = true
                if (key != null) receiver.contentDescription = key
                if (str != null) receiver.stateDescription = str
                if (enabled != null) receiver.selected = enabled
                unit
            }
            else -> {
                // w5c case 6: app TextureView video output.
                val controller = second as o6c
                val player = third as ExoPlayer
                val view = fourth as androidx.media3.common.VideoSize
                val texture = obj as TextureView
                if (controller.a !== player) {
                    player.setVideoTextureView(texture)
                    controller.a = player
                }
                w5c.c(texture, view, flag)
                unit
            }
        }
    }
}
