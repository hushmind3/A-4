package defpackage

import kotlin.math.pow
import kotlin.math.roundToInt

/**
 * Original: src/sources/defpackage/g5d.java (classes2.dex) and
 * apktool/smali_classes2/g5d.smali.
 *
 * R8 merged the app's portrait tint helpers into a class that also holds Okio
 * AsyncTimeout members (b/g), GHASH/GF multiplication (a/d/e/f/i/k/m/n) and a
 * test assertion (j). Those members are library code and are not restored here.
 *
 * App-owned members restored 1:1 from Java + Smali:
 *   a/b/c : ToneMix constants used by g5d.c
 *   c     : portrait tint for JAUM/CRITTER/SOLID via a56/q46 + c56 palette
 *   h     : linear-to-sRGB gamma transfer
 *   l     : CIELAB/OKLab tone mapping of a #RRGGBB color
 *
 * Library helpers from the original body are mapped to the official Kotlin
 * APIs with identical observable behavior:
 *   d4b.X(str, "#")        -> removePrefix("#")
 *   nie.c(16)              -> radix argument of Integer.parseInt
 *   h6f.a(d, 0.0, 1.0)     -> coerceIn(0.0, 1.0)
 *   h6f.c(v, 0, 255)       -> coerceIn(0, 255)
 *   ic7.h/ic7.i            -> roundToInt()
 *   x7b.e(a, b, t, c)      -> (a - b) * t + c
 *   Arrays.copyOf + format -> Kotlin String.format vararg
 */
object g5d {
    @JvmField val a: lp1 = lp1(0.418, 0.687)
    @JvmField val b: lp1 = lp1(0.551, 0.449)
    @JvmField val c: lp1 = lp1(0.0, 1.0)

    @JvmStatic
    fun c(kind: kp1, glyph: String, color: String, critter: String, solid: String): vb8? {
        when (kind) {
            kp1.JAUM -> {
                if (glyph.isEmpty()) return null
                val named = q46.fromId(color)
                val bodyKind = if (named != null) named.a() else a56.fromId(glyph)
                val rgb = bodyKind.b(c56.Basic)
                val hex = "%02X%02X%02X".format(
                    (rgb.a * 255.0f).roundToInt().coerceIn(0, 255),
                    (rgb.b * 255.0f).roundToInt().coerceIn(0, 255),
                    (rgb.c * 255.0f).roundToInt().coerceIn(0, 255),
                )
                val tone = when (bodyKind) {
                    a56.Giyeok, a56.Mieum, a56.Siot, a56.Jieut, a56.Tieut -> b
                    a56.Nieun, a56.Digeut, a56.Rieul, a56.Ieung,
                    a56.Chieut, a56.Kieuk, a56.Pieup, a56.Hieut -> a
                    a56.Bieup -> c
                }
                return vb8(hex, tone)
            }

            kp1.CRITTER -> return vb8(critter, a)
            kp1.SOLID -> return vb8(solid, a)
        }
    }

    /** Original g5d.h: clamp to [0,1], then linear -> sRGB transfer. */
    @JvmStatic
    fun h(d: Double): Double {
        val clamped = d.coerceIn(0.0, 1.0)
        return if (clamped <= 0.0031308) {
            clamped * 12.92
        } else {
            (clamped.pow(0.4166666666666667) * 1.055) - 0.055
        }
    }

    @JvmStatic
    fun l(str: String, lightness: Double, chromaScale: Double, toneScale: Double): String? {
        val hex = if (str.startsWith("#")) str.substring(1) else str
        if (hex.length != 6) return null
        for (ch in hex) {
            val lower = Character.toLowerCase(ch)
            if (!Character.isDigit(ch) && ('a' > lower || lower >= 'g')) return null
        }

        val rgb = DoubleArray(3)
        for (i in 0 until 3) {
            val pair = hex.substring(i * 2, i * 2 + 2)
            val channel = Integer.parseInt(pair, 16) / 255.0
            rgb[i] = if (channel <= 0.04045) {
                channel / 12.92
            } else {
                ((channel + 0.055) / 1.055).pow(2.4)
            }
        }

        val r = rgb[0]
        val g = rgb[1]
        val b = rgb[2]
        val cbrt1 = Math.cbrt((0.4122214708 * r) + (0.5363325363 * g) + (0.0514459929 * b))
        val cbrt2 = Math.cbrt((0.2119034982 * r) + (0.6806995451 * g) + (0.1073969566 * b))
        val cbrt3 = Math.cbrt((0.0883024619 * r) + (0.2817188376 * g) + (0.6299787005 * b))

        val okLightness = ((0.2104542553 * cbrt1) + (0.793617785 * cbrt2)) - (0.0040720468 * cbrt3)
        val okA = ((1.9779984951 * cbrt1) - (2.428592205 * cbrt2)) + (0.4505937099 * cbrt3)
        val okB = ((0.0259040371 * cbrt1) + (0.7827717662 * cbrt2)) - (0.808675766 * cbrt3)

        val mixedLightness = ((lightness - okLightness) * chromaScale) + okLightness
        val scaledA = okA * toneScale
        val scaledB = okB * toneScale

        val lms1 = ((0.3963377774 * scaledA) + mixedLightness) + (0.2158037573 * scaledB)
        val lms2 = (mixedLightness - (0.1055613458 * scaledA)) - (0.0638541728 * scaledB)
        val lms3 = (mixedLightness - (0.0894841775 * scaledA)) - (1.291485548 * scaledB)

        val cube1 = lms1 * lms1 * lms1
        val cube2 = lms2 * lms2 * lms2
        val cube3 = lms3 * lms3 * lms3

        val outR = ((4.0767416621 * cube1) - (3.3077115913 * cube2)) + (0.2309699292 * cube3)
        val outG = ((-1.2684380046 * cube1) + (2.6097574011 * cube2)) - (0.3413193965 * cube3)
        val outB = ((-0.0041960863 * cube1) - (0.7034186147 * cube2)) + (1.707614701 * cube3)

        return "%02X%02X%02X".format(
            (h(outR) * 255.0).roundToInt().coerceIn(0, 255),
            (h(outG) * 255.0).roundToInt().coerceIn(0, 255),
            (h(outB) * 255.0).roundToInt().coerceIn(0, 255),
        )
    }
}
