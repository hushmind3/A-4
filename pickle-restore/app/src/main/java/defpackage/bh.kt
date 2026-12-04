package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

@Serializable(with = ch::class)
data class bh(
    @JvmField val a: String,
    @JvmField val b: String?,
    @JvmField val c: List<fh>?,
    @JvmField val d: String?,
    @JvmField val e: String?,
    @JvmField val f: String?,
    @JvmField val g: String?,
    @JvmField val h: String?,
    @JvmField val i: String?,
    @JvmField val j: List<String>?,
    @JvmField val k: String?,
    @JvmField val l: String?,
    @JvmField val m: List<String?>?,
    @JvmField val n: Int?,
    @JvmField val o: Boolean?,
    @JvmField val p: Boolean?,
    @JvmField val q: String?,
    @JvmField val r: List<z83>?,
    @JvmField val s: String?,
    @JvmField val t: JsonObject
) {
    override fun toString() = "AgentRequestContent(kind=$a, question=$b, options=$c, site=$d, service=$e, source=$f, label=$g, iconAsset=$h, authKind=$i, attachments=$j, screenshot=$k, iconImage=$l, images=$m, recommended=$n, multiple=$o, password=$p, username=$q, sources=$r, labelKo=$s, extra=$t)"
    companion object {
        @JvmStatic fun a(v:bh, name:String):String {
            val lang=y10.c
            fun tr(en:String,ko:String,ja:String)=r20(en,ko,ja).b(lang)!!
            return when(v.a) {
                "connections" -> tr("Connections","연결된 앱 및 서비스","連携アプリ・サービス")
                "browser" -> tr("$name's Browser","${name}의 브라우저","${name}のブラウザ")
                "login" -> (v.e ?: v.d ?: "").let { tr("Sign in to $it","$it 로그인","${it}にログイン") }
                "card","payment_card" -> tr("Card","카드","カード")
                "otp" -> (v.e ?: "").let { tr("$it verification code","$it 인증 코드","${it}の認証コード") }
                "connection" -> (if(lang==y10.KO)v.s else null) ?: v.g ?: v.f ?: ""
                "suggestions" -> tr("Suggestions","제안","おすすめ")
                else -> v.b ?: ""
            }
        }
    }
}
