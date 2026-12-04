package defpackage

import java.text.Normalizer
import java.util.Locale

/**
 * Original: src/sources/defpackage/ys6.java (377 lines),
 * apktool/smali_classes2/ys6.smali.
 *
 * The original is an R8-merged class. It contains two unrelated groups:
 *
 * 1. Library implementations (not app code, not restored here):
 *    Media3 MediaCodecAdapter.Factory (`i`/`c`), Coil Fetcher.Factory (`q`),
 *    Firebase SuccessContinuation/OnFailureListener (`then`/`onFailure`),
 *    `d`/`f`/`e`/`k`/`l`/`r` library lambdas, and the library statics `b`/`c`.
 *    Their concrete official classes live in the installed dependencies; this
 *    file must not re-implement them.
 *
 * 2. App-owned helpers used by active app sources (restored below):
 *    a(String), h(), o(String), p(qd2), s(v96), plus the `(int)` constructor and
 *    `a` field that jva.a0 = ys6(9) needs.
 *
 * Not restored (no active caller and/or body missing):
 *    b(...) Coil ImageRequest options (only qd1),
 *    j(fsa) contact suggestion (needs fsa/ksa/lsa; only p39/sy),
 *    t(int, byte[], int, int) (JADX body missing, 249 units; only s0e),
 *    m/n(gua, q75, sy, mc3) (JADX body missing, 347/577 units; only ava),
 *    and the no-arg / library dispatch constructors.
 */
open class ys6(
    @JvmField val a: Int,
) {
    fun m(gua: gua, callback: q75, context: sy, continuation: mc3): Any? =
        ys6_support.m(this, gua, callback, context, continuation)

    fun n(gua: gua, callback: q75, context: sy, continuation: mc3): Any? =
        ys6_support.n(this, gua, callback, context, continuation)

    companion object {
        /** Original `a`: ig0.i("social.contact_suggestions_dismissed.", str). */
        @JvmStatic
        fun a(str: String): String = "social.contact_suggestions_dismissed.$str"

        /**
         * Original `h`, corrected from JADX against smali ys6.smali:433-645:
         * a 2-letter region survives only when both chars are letters.
         */
        @JvmStatic
        fun h(): String {
            val region = (fb7.c ?: "").uppercase(Locale.ROOT)
            if (region.length == 2 && allLetters(region)) return region
            val country = Locale.getDefault().country.uppercase(Locale.ROOT)
            if (country.length == 2 && allLetters(country)) return country
            return "US"
        }

        /** Original `o`: NFKC search-name normalization (smali ys6.smali:875-1138). */
        @JvmStatic
        fun o(str: String): String {
            val normalized = Normalizer.normalize(str, Normalizer.Form.NFKC)
            val builder = StringBuilder(normalized.length)
            var index = 0
            while (index < normalized.length) {
                val codePoint = normalized.codePointAt(index)
                index += Character.charCount(codePoint)
                // 16 = Character.FORMAT, 20 = literal in the original bytecode.
                if (Character.getType(codePoint) != 16) {
                    if (Character.getType(codePoint) == 20 ||
                        jva.j0.contains(codePoint) ||
                        codePoint == 0x30fc // 12540, fullwidth tilde
                    ) {
                        builder.append('-')
                    } else if ((9 <= codePoint && codePoint < 14) ||
                        codePoint == 0x85 || // 133, next line
                        Character.isSpaceChar(codePoint)
                    ) {
                        builder.append(' ')
                    } else {
                        builder.appendCodePoint(codePoint)
                    }
                }
            }
            return builder.toString().trim(' ')
        }

        /** Original `p`: social contact payload (smali ys6.smali:1138-1330). */
        @JvmStatic
        fun p(profile: qd2): Map<String, v96> = mapOf(
            "user_id" to u96(profile.a),
            "display_name" to u96(
                MirrorSenderLabel.display(profile.b, profile.c, w16.Z.a())!!
            ),
            "handle" to u96(profile.b),
            "avatar_path" to u96(profile.d),
            "character_avatar_path" to u96(profile.e),
            "character_name" to u96(profile.f),
        )

        /** Original `s`: unread item ids in a thread payload (smali ys6.smali:1330-1568). */
        @JvmStatic
        fun s(value: v96): HashSet<String> {
            val result = HashSet<String>()
            val sections = value.h("sections")?.b() ?: emptyList()
            for (section in sections) {
                val items = section.h("items")?.b() ?: emptyList()
                for (item in items) {
                    val unread = item.h("unread")
                    if (unread?.f() == true) {
                        val id = item.h("id")?.e()
                        if (id != null) result.add(id)
                    }
                }
            }
            return result
        }

        private fun allLetters(value: String): Boolean {
            for (ch in value) {
                if (!Character.isLetter(ch)) return false
            }
            return true
        }
    }
}
