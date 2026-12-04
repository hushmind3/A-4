package defpackage

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Shader
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.SizeF
import android.view.View
import android.widget.RemoteViews
import com.pickle.client.R
import java.io.File
import org.json.JSONObject

/** App-owned q45 mode 9 size pair; other R8-merged SDK roles are not part of this class. */
class WidgetSizePair(@JvmField val b: SizeF, @JvmField val c: SizeF)

/** Widget snapshot branch of hw1, not the camera/animation branches of the merged class. */
class WidgetViewSnapshot(
    @JvmField val a: Boolean,
    @JvmField val b: String,
    @JvmField val c: String,
    @JvmField val d: String,
    @JvmField val e: Int?,
    @JvmField val f: Bitmap?,
    @JvmField val g: Bitmap?
)

/** Original x1d.d/e/k/m/o application-specific rendering and snapshot functions. */
object HomeScreenWidgetRender {
    private val call = r20("Call", "통화", "通話")
    private val chat = r20("Chat", "대화", "チャット")
    private val name = r20("Pickle", "피클", "ピクル")

    private fun d(color: Int, shift: Int): Int =
        (0.19999999f * ((-1 shr shift) and 255) + ((color shr shift) and 255) * 0.8f)
            .toInt().coerceIn(0, 255)

    @JvmStatic fun e(context: Context): WidgetViewSnapshot {
        val directory = File(context.filesDir, "home-screen-widget")
        val file = File(directory, "snapshot.json")
        val snapshot = if (file.isFile) runCatching {
            val json = JSONObject(file.readText(Charsets.UTF_8))
            jl5(json.optString("name"), json.optString("bodyKind"),
                json.optString("bodyHex"), json.optString("portraitFile"))
        }.getOrNull() else null

        val source = snapshot?.d?.takeIf { it.isNotEmpty() }?.let { File(directory, it) }
            ?.takeIf { it.isFile }?.let { BitmapFactory.decodeFile(it.path) }
        val critter = snapshot?.b == "critter"
        val languages = ArrayList(context.resources.configuration.locales.toLanguageTags()
            .split(',').filter { it.isNotEmpty() })
        val language = x10.b(null, languages)
        val label = snapshot?.a?.takeIf { it.isNotEmpty() } ?: name.b(language)!!
        val color = snapshot?.c?.takeIf { it.length == 6 }?.toLongOrNull(16)
            ?.let { (it or 4278190080L).toInt() }
        val portrait = if (source != null && !critter) {
            if (source.width == 447 && source.height == 447) source
            else Bitmap.createBitmap(447, 447, Bitmap.Config.ARGB_8888).also { target ->
                Canvas(target).drawBitmap(source, (447 - source.width) / 2f,
                    (447 - source.height) / 2f, null)
            }
        } else null
        val circle = if (source != null && critter) {
            val size = minOf(source.width, source.height)
            Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888).also { target ->
                val shader = BitmapShader(source, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
                shader.setLocalMatrix(Matrix().apply {
                    setTranslate(-(source.width - size) / 2f, -(source.height - size) / 2f)
                })
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { this.shader = shader }
                Canvas(target).drawCircle(size / 2f, size / 2f, size / 2f, paint)
            }
        } else null
        return WidgetViewSnapshot(snapshot?.b == "solid", label, chat.b(language)!!,
            call.b(language)!!, color, portrait, circle)
    }

    private fun k(context: Context, uri: Uri, code: Int): PendingIntent {
        val intent = Intent(Intent.ACTION_VIEW, uri).setPackage(context.packageName)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        return PendingIntent.getActivity(context, code, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
    }

    @JvmStatic fun m(context: Context, kind: il5, state: WidgetViewSnapshot,
                     options: Bundle): RemoteViews {
        val size = kind.d ?: return o(context, kind, state, kind.b, kind.c)
        if (Build.VERSION.SDK_INT >= 31) {
            return RemoteViews(linkedMapOf(
                size.b to o(context, kind, state, kind.b, kind.c),
                size.c to o(context, kind, state, R.layout.home_screen_widget_2x1_compact,
                    R.layout.home_screen_widget_2x1_compact_solid)
            ))
        }
        return if (options.getInt("appWidgetMinWidth").toFloat() < size.b.width ||
            options.getInt("appWidgetMaxHeight").toFloat() < size.b.height) {
            o(context, kind, state, R.layout.home_screen_widget_2x1_compact,
                R.layout.home_screen_widget_2x1_compact_solid)
        } else o(context, kind, state, kind.b, kind.c)
    }

    private fun o(context: Context, kind: il5, state: WidgetViewSnapshot,
                  normal: Int, solid: Int): RemoteViews {
        val views = RemoteViews(context.packageName, if (state.a) solid else normal)
        if (state.a) {
            val color = state.e
            val backdrop = if (color == null) -1 else Color.rgb(d(color, 16), d(color, 8), d(color, 0))
            views.setInt(R.id.home_screen_widget_backdrop, "setColorFilter", backdrop)
            views.setImageViewResource(R.id.home_screen_widget_circle,
                if (color != null) R.drawable.home_screen_widget_circle else R.drawable.home_screen_widget_circle_neutral)
            views.setInt(R.id.home_screen_widget_circle, "setColorFilter", color ?: 0)
        } else {
            views.setViewVisibility(R.id.home_screen_widget_portrait, if (state.f != null) View.VISIBLE else View.GONE)
            views.setViewVisibility(R.id.home_screen_widget_circle, if (state.f == null) View.VISIBLE else View.GONE)
            state.f?.let { views.setImageViewBitmap(R.id.home_screen_widget_portrait, it) }
            if (state.g != null) views.setImageViewBitmap(R.id.home_screen_widget_circle, state.g)
            else views.setImageViewResource(R.id.home_screen_widget_circle, R.drawable.home_screen_widget_circle_neutral)
            if (kind == il5.CELLS_2X2) {
                val dimen = if (state.f != null) R.dimen.home_screen_widget_portrait_name_top
                    else R.dimen.home_screen_widget_circle_name_top
                views.setViewPadding(R.id.home_screen_widget_name, 0, context.resources.getDimensionPixelSize(dimen), 0, 0)
            }
        }
        views.setTextViewText(R.id.home_screen_widget_name, state.b)
        views.setContentDescription(R.id.home_screen_widget_chat, state.c)
        views.setContentDescription(R.id.home_screen_widget_call, state.d)
        views.setOnClickPendingIntent(R.id.home_screen_widget_root, k(context, f20.b.a, 1))
        views.setOnClickPendingIntent(R.id.home_screen_widget_chat, k(context, f20.b.a, 1))
        views.setOnClickPendingIntent(R.id.home_screen_widget_call, k(context, f20.c.a, 2))
        return views
    }
}
