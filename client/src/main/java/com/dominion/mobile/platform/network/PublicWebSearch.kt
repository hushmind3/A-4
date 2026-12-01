package com.dominion.mobile.platform.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import org.jsoup.Jsoup
import org.jsoup.parser.Parser
import java.net.Proxy
import java.time.Instant
import java.util.concurrent.TimeUnit

/** Public, read-only discovery. No API credentials or paid fallback.
 * Search results are not proof of the full article contents. Never bypass
 * rate limits or challenges. Only explicit public queries are transmitted. */
internal object PublicWebSearch {
    private val client=OkHttpClient.Builder().proxy(Proxy.NO_PROXY)
        .followRedirects(false).followSslRedirects(false)
        .connectTimeout(5,TimeUnit.SECONDS).readTimeout(8,TimeUnit.SECONDS)
        .callTimeout(12,TimeUnit.SECONDS).build()

    fun query(raw:String):String=raw.trim().also{
        require(it.length in 2..160 && it.none(Char::isISOControl))
        require(!it.contains("://") && !it.contains('@') &&
            !Regex("[0-9][0-9 .-]{5,}[0-9]").containsMatchIn(it) &&
            !Regex("(?i)password|api[_ -]?key|bearer |secret|비밀번호|주민등록번호|인증번호|계좌번호").containsMatchIn(it)){
            "공개 검색어만 사용할 수 있습니다."
        }
    }
    fun endpoint(source:String,raw:String):String{
        val q=query(raw)
        val url=when(source){
            "web"->"https://html.duckduckgo.com/html/".toHttpUrl()
                .newBuilder().addQueryParameter("q",q).addQueryParameter("kl","kr-kr")
            "lite"->"https://lite.duckduckgo.com/lite/".toHttpUrl()
                .newBuilder().addQueryParameter("q",q).addQueryParameter("kl","kr-kr")
            "news"->"https://news.google.com/rss/search".toHttpUrl()
                .newBuilder().addQueryParameter("q",q).addQueryParameter("hl","ko")
                .addQueryParameter("gl","KR").addQueryParameter("ceid","KR:ko")
            else->error("지원하지 않는 검색 유형")
        }
        return url.build().toString()
    }
    private fun publicLink(raw:String):String?=runCatching{
        val u=raw.toHttpUrl()
        val target=if(u.host=="duckduckgo.com"||u.host=="html.duckduckgo.com")
            u.queryParameter("uddg")?.toHttpUrl()?:u else u
        require(target.isHttps&&target.username.isEmpty()&&target.password.isEmpty()&&target.port==443)
        WebPageReader.accept(target.toString())
        target.toString().take(700)
    }.getOrNull()

    fun extract(source:String,body:String):String{
        val rows=when(source){
            "web"->Jsoup.parse(body,"https://html.duckduckgo.com/").select(".result").mapNotNull{row->
                val anchor=row.selectFirst("a.result__a")?:return@mapNotNull null
                val link=publicLink(anchor.absUrl("href"))?:return@mapNotNull null
                val title=anchor.text().trim().take(200)
                if(title.isBlank())null else listOf(title,link,row.selectFirst(".result__snippet")?.text().orEmpty().take(300)).joinToString("\n")
            }
            "lite"->Jsoup.parse(body,"https://lite.duckduckgo.com/").select("a.result-link").mapNotNull{anchor->
                val link=publicLink(anchor.absUrl("href"))?:return@mapNotNull null
                val title=anchor.text().trim().take(200)
                if(title.isBlank())null else listOf(title,link).joinToString("\n")
            }
            "news"->Jsoup.parse(body,"",Parser.xmlParser()).select("item").mapNotNull{item->
                val link=publicLink(item.selectFirst("link")?.text().orEmpty())?:return@mapNotNull null
                val title=item.selectFirst("title")?.text().orEmpty().trim().take(200)
                if(title.isBlank())null else listOf(title,link,item.selectFirst("pubDate")?.text().orEmpty().take(100),
                    item.selectFirst("source")?.text().orEmpty().take(100)).joinToString("\n")
            }
            else->error("지원하지 않는 검색 유형")
        }.distinct().take(5)
        check(rows.isNotEmpty()){ "검색 결과를 가져오지 못했습니다. 차단 또는 제공자 응답 변경 가능성이 있습니다." }
        val header="조회 시각: "+Instant.now()+"\n검색 결과 목록 (본문 미검증)\n"
        var result=header
        for(row in rows){if(result.length+row.length+2>3800)break;result+=row+"\n\n"}
        check(result.length>header.length)
        return result.trimEnd()
    }
    suspend fun execute(source:String,raw:String):String=withContext(Dispatchers.IO){
        val transport=if(source=="web")"lite" else source
        val request=Request.Builder().url(endpoint(transport,raw))
            .header("User-Agent","DOMINION-Mobile/1.0").header("Accept",if(source=="news")"application/rss+xml,application/xml" else "text/html").build()
        client.newCall(request).execute().use{response->
            check(response.isSuccessful){"검색 서비스 응답 "+response.code}
            val body=requireNotNull(response.body)
            val max=1024*1024
            require(body.contentLength()<=max)
            val text=body.byteStream().use{input->
                val output=java.io.ByteArrayOutputStream()
                val buffer=ByteArray(8192)
                while(true){val n=input.read(buffer);if(n<0)break;check(output.size()+n<=max);output.write(buffer,0,n)}
                output.toString("UTF-8")
            }
            extract(transport,text)
        }
    }
}
