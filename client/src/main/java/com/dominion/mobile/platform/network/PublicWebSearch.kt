package com.dominion.mobile.platform.network

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeout
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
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
    private class SearchFailure(message:String,val retryable:Boolean):Exception(message)
    private val client=OkHttpClient.Builder().proxy(Proxy.NO_PROXY)
        .followRedirects(false).followSslRedirects(false)
        .connectTimeout(4,TimeUnit.SECONDS).readTimeout(6,TimeUnit.SECONDS)
        .callTimeout(9,TimeUnit.SECONDS).build()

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
        target.toString()
    }.getOrNull()

    fun extract(source:String,body:String):String{
        val document=if(source=="news")null else Jsoup.parse(body)
        if(document?.select("form[action*=anomaly.js], .anomaly-modal, #challenge-form")?.isNotEmpty()==true)
            throw SearchFailure("검색 제공자의 확인 절차로 이번 조회가 차단됐습니다.",false)
        val rows=when(source){
            "web"->Jsoup.parse(body,"https://html.duckduckgo.com/").select(".result:not(.result--ad)").mapNotNull{row->
                val anchor=row.selectFirst("a.result__a")?:return@mapNotNull null
                val link=publicLink(anchor.absUrl("href"))?:return@mapNotNull null
                val title=anchor.text().trim().take(200)
                if(title.isBlank())null else listOf(title,link,row.selectFirst(".result__snippet")?.text().orEmpty().take(300)).joinToString("\n")
            }
            "lite"->Jsoup.parse(body,"https://lite.duckduckgo.com/").select("a.result-link").mapNotNull{anchor->
                val link=publicLink(anchor.absUrl("href"))?:return@mapNotNull null
                val title=anchor.text().trim().take(200)
                val snippet=anchor.closest("tr")?.nextElementSibling()?.selectFirst(".result-snippet")?.text().orEmpty().take(300)
                if(title.isBlank())null else listOf(title,link,snippet).filter{it.isNotBlank()}.joinToString("\n")
            }
            "news"->Jsoup.parse(body,"",Parser.xmlParser()).select("item").mapNotNull{item->
                val link=publicLink(item.selectFirst("link")?.text().orEmpty())?:return@mapNotNull null
                val title=item.selectFirst("title")?.text().orEmpty().trim().take(200)
                if(title.isBlank())null else listOf(title,link,item.selectFirst("pubDate")?.text().orEmpty().take(100),
                    item.selectFirst("source")?.text().orEmpty().take(100)).joinToString("\n")
            }
            else->error("지원하지 않는 검색 유형")
        }.distinct().take(5)
        if(rows.isEmpty()){
            if(document?.select(".no-results, .no-results__message")?.isNotEmpty()==true)
                return "조회 시각: "+Instant.now()+"\n검색 제공자가 이 검색어에 대한 결과 없음으로 응답했습니다."
            throw SearchFailure("검색 결과를 해석하지 못했습니다. 차단 또는 제공자 응답 변경 가능성이 있습니다.",true)
        }
        val header="조회 시각: "+Instant.now()+"\n검색 결과 목록 (본문 미검증)\n"
        var result=header
        for(row in rows){if(result.length+row.length+2>3800)break;result+=row+"\n\n"}
        check(result.length>header.length)
        return result.trimEnd()
    }
    suspend fun execute(source:String,raw:String):String=withTimeout(20_000){
        require(source in setOf("web","news"))
        query(raw)
        val transports=if(source=="web")listOf("web","lite")else listOf("news")
        var failure:Exception?=null
        for(transport in transports){
            try{return@withTimeout extract(transport,fetch(transport,raw))}
            catch(cancelled:CancellationException){throw cancelled}
            catch(blocked:SearchFailure){if(!blocked.retryable)throw blocked;failure=blocked}
            catch(error:java.io.IOException){failure=error}
        }
        throw (failure?:IllegalStateException("이번 검색 결과를 확인하지 못했습니다."))
    }

    private suspend fun fetch(source:String,raw:String):String=suspendCancellableCoroutine{continuation->
        val request=Request.Builder().url(endpoint(source,raw))
            .header("User-Agent","DOMINION-Mobile/1.0")
            .header("Accept",if(source=="news")"application/rss+xml,application/xml" else "text/html").build()
        val call=client.newCall(request)
        continuation.invokeOnCancellation{call.cancel()}
        call.enqueue(object:okhttp3.Callback{
            override fun onFailure(call:okhttp3.Call,error:java.io.IOException){
                if(continuation.isActive)continuation.resumeWithException(error)
            }
            override fun onResponse(call:okhttp3.Call,response:okhttp3.Response){
                try{
                    val text=response.use{
                        if(!it.isSuccessful)throw SearchFailure("검색 서비스 응답 "+it.code,it.code in 500..599)
                        val body=requireNotNull(it.body)
                        val max=1024*1024
                        require(body.contentLength()<=max)
                        body.byteStream().use{input->
                            val output=java.io.ByteArrayOutputStream()
                            val buffer=ByteArray(8192)
                            while(true){val n=input.read(buffer);if(n<0)break;check(output.size()+n<=max);output.write(buffer,0,n)}
                            output.toString("UTF-8")
                        }
                    }
                    if(continuation.isActive)continuation.resume(text)
                }catch(error:Exception){if(continuation.isActive)continuation.resumeWithException(error)}
            }
        })
    }
}
