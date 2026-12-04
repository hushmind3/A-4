package defpackage

import android.graphics.Matrix
import android.view.TextureView
import androidx.compose.animation.core.CubicBezierEasing
import androidx.media3.common.VideoSize

/** Original w5c.java: video transform; Compose screens a/b remain in the reference. */
abstract class w5c {
    companion object {
        @JvmField val a = CubicBezierEasing(0.0f, 0.0f, 0.58f, 1.0f)

        @JvmStatic fun c(texture: TextureView, video: VideoSize, crop: Boolean) {
            val width = texture.width.toFloat()
            val height = texture.height.toFloat()
            if (width <= 0.0f || height <= 0.0f || video.width <= 0 || video.height <= 0) return
            val videoRatio = (video.width * video.pixelWidthHeightRatio) / video.height
            val viewRatio = width / height
            val scaleX: Float
            val scaleY: Float
            if ((videoRatio > viewRatio) == crop) {
                scaleX = videoRatio / viewRatio
                scaleY = 1.0f
            } else {
                scaleX = 1.0f
                scaleY = viewRatio / videoRatio
            }
            val matrix = Matrix()
            matrix.setScale(scaleX, scaleY, width / 2.0f, height / 2.0f)
            texture.setTransform(matrix)
        }
    }
}
