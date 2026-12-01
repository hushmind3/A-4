package com.dominion.mobile.data.harness

import com.google.gson.JsonObject
import com.dominion.mobile.platform.network.PublicWebSearch

/** Branch2-inspired turn admission: the host supplies tools, never the model.
 * Pure turn policy separates model calls, read receipts and bounded repair. */
internal class MobileTurnBudget(
    private val clock:()->Long={System.nanoTime()/1_000_000},
    private val limitMs:Long=240_000L
){
    private val start=clock()
    var modelCalls=0
        private set
    var repairs=0
        private set
    fun remaining():Long=(limitMs-(clock()-start)).coerceAtLeast(0L)
    fun admitModel():Boolean{
        if(remaining()==0L||modelCalls>=MobileCore.MAX_MODEL_TURNS)return false
        modelCalls++
        return true
    }
    fun admitRepair():Boolean{
        if(remaining()==0L||repairs>=MobileCore.MAX_REPAIR_STEPS||modelCalls>=MobileCore.MAX_MODEL_TURNS)return false
        repairs++
        return true
    }
}

/** Only obvious, short user-authored search requests bypass model planning.
 * Ambiguous follow-ups and private queries remain in the regular tool loop. */
internal object MobileSearchIntent {
    fun initial(text:String):Pair<String,JsonObject>?{
        if(!MobileCore.explicitSearch(text)||text.length>180||text.contains('\n'))return null
        val query=text.trim()
            .replace(Regex("""(?:실시간\s*(?:웹\s*)?검색|(?:웹|인터넷)(?:에서)?\s*검색|검색)\s*(?:해\s*줘|해\s*주세요|하라|하세요|좀|해|해봐|하기)?[.!?]*\s*$"""),"")
            .trim().trimEnd('을','를').trim()
        if(query.length<2||query in setOf("실시간","최신","웹","인터넷","좀","그거","이거","그것","이것"))return null
        if(Regex("""(?i)\b(?:my|me|password|token)\b|내\s*(?:계정|주소|전화|정보|카드|주식계좌)|우리\s*(?:집|가족)|비밀번호|개인정보|시켜|결제|취소|보내|예약|구매""").containsMatchIn(query))return null
        val checked=runCatching{PublicWebSearch.query(query)}.getOrNull()?:return null
        val source=if(Regex("뉴스|기사|속보|시황|보도|news",RegexOption.IGNORE_CASE).containsMatchIn(checked))"news" else "web"
        return "public.search" to JsonObject().apply{addProperty("source",source);addProperty("query",checked)}
    }
}
