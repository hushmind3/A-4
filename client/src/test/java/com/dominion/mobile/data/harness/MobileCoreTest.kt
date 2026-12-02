package com.dominion.mobile.data.harness
import com.dominion.mobile.data.model.MemoryItem
import com.google.gson.JsonObject
import com.dominion.mobile.data.remote.CloudChatMessage
import com.dominion.mobile.data.remote.CloudCompletionRequest
import org.junit.Assert.*
import org.junit.Test
class MobileCoreTest{
 @Test fun clockObservationPreservesMorningEveningAndZone(){
  val morning=java.time.ZonedDateTime.parse("2026-12-01T11:00:03+09:00[Asia/Seoul]")
  assertTrue(MobileCore.clockObservation(morning).contains("오전 11시 00분 03초"))
  assertTrue(MobileCore.clockObservation(morning).contains("24시간: 11:00:03"))
  assertTrue(MobileCore.clockObservation(morning).contains("Asia/Seoul"))
  assertTrue(MobileCore.clockObservation(morning.plusHours(12)).contains("오후 11시 00분 03초"))
  assertTrue(MobileCore.clockObservation(morning.minusHours(11)).contains("오전 12시 00분 03초"))
 }
 @Test fun koreanMemoryRankingRespectsPersona(){
  val a=MemoryItem("a","p","서울 여행 일정",retrievalEligible=true)
  val b=MemoryItem("b","other","서울 여행 일정",retrievalEligible=true)
  val c=MemoryItem("c","p","서울 여행 일정",serverBacked=true)
  assertEquals(listOf("a"),MobileCore.retrieve(listOf(a,b,c),"p","서울여행").map{it.id})
 }
 @Test fun olderRelevantMemorySurvivesManyRecentRecords(){
  val old=MemoryItem("old","p","제주도 여행 예약",1)
  val newer=(2L..300L).map{MemoryItem("n$it","p","업무 기록 $it",it)}
  assertEquals(listOf("old"),MobileCore.retrieve(newer+old,"p","제주도여행").map{it.id})
 }
 @Test fun duplicateMemoriesDoNotConsumeRecallSlotsOrCrossPersonaBoundaries(){
  val old=MemoryItem("old","p","제주도 여행 예약",1)
  val newest=old.copy(id="new",createdAt=2,text=java.text.Normalizer.normalize(old.text,java.text.Normalizer.Form.NFD))
  val blocked=newest.copy(id="blocked",createdAt=3,retrievalEligible=false)
  val remote=newest.copy(id="remote",createdAt=4,serverBacked=true)
  val other=newest.copy(id="other",createdAt=5,characterId="q")
  assertEquals(listOf("new"),MobileCore.retrieve(listOf(old,newest,blocked,remote,other),"p","제주도여행").map{it.id})
 }
 @Test fun changedFactsAreNotSilentlyDiscardedAsDuplicates(){
  val memories=listOf(MemoryItem("a","p","서울 여행 일정",10),MemoryItem("b","p","서울 여행 일정 변경",20))
  assertEquals(setOf("a","b"),MobileCore.retrieve(memories,"p","서울 여행 일정").map{it.id}.toSet())
  assertTrue(MobileCore.retrieve(memories,"q","서울").isEmpty())
  assertTrue(MobileCore.retrieve(memories,"p","화성").isEmpty())
  assertTrue(MobileCore.retrieve(memories,"p","!").isEmpty())
 }
 @Test fun boundedToolHistoryKeepsSystemAndFitsCloudProtocol(){
  val longContext=listOf(CloudChatMessage("system","Local rules"))+
   (1..6).flatMap{listOf(CloudChatMessage("user","previous request $it"),
     CloudChatMessage("assistant","previous answer $it"))}+
   CloudChatMessage("user","Current device task")
  val bounded=MobileCore.compact(longContext)
  assertEquals("system",bounded.first().role)
  assertEquals("Current device task",bounded.last().content)
  assertTrue(bounded.size<=12)
  CloudCompletionRequest("dominion/free-auto",bounded).validated()
  assertEquals(6,MobileCore.MAX_READ_STEPS)
 }
 @Test fun originalRequestSurvivesToolContextCompaction(){
  val request=CloudChatMessage("user","Find and verify the requested information")
  val messages=listOf(CloudChatMessage("system","Rules"),request)+
   (1..12).flatMap{listOf(CloudChatMessage("assistant","tool $it"),CloudChatMessage("user","observation $it"))}
  val result=MobileCore.compact(messages,request)
  assertTrue(result.any{it===request})
  assertEquals("observation 12",result.last().content)
  CloudCompletionRequest("dominion/free-auto",result).validated()
 }
 @Test fun validatesNewNativeToolContracts(){
  assertEquals(0,MobileCore.validate("battery.status",JsonObject()).size())
  val mail=JsonObject().apply{
   addProperty("address","person@example.com")
   addProperty("subject","회의")
   addProperty("body","시간 확인")
  }
  assertEquals("person@example.com",MobileCore.validate("email.draft",mail)["address"].asString)
  assertTrue(runCatching{
   MobileCore.validate("email.draft",JsonObject().apply{addProperty("address","http://127.0.0.1")})
  }.isFailure)
 }
 @Test fun rejectsUnexpectedToolAndFields(){
  assertNull(MobileCore.action("""{"tool":"clock","args":{},"extra":1}"""))
  assertTrue(runCatching{MobileCore.validate("shell",JsonObject())}.isFailure)
  assertTrue(runCatching{MobileCore.validate("schedule.create",JsonObject())}.isFailure)
 }
 @Test fun embeddedToolSyntaxIsNotAUserAnswer(){
  assertTrue(MobileCore.toolLike("""검색하겠습니다. {"tool":"web.search","args":{"query":"뉴스"}}"""))
  assertNull(MobileCore.action("""검색하겠습니다. {"tool":"web.search","args":{"query":"뉴스"}}"""))
  assertTrue(MobileCore.toolLike("""web.search({"query":"뉴스"})"""))
  assertTrue(MobileCore.toolLike("""{"tool_calls":[{"function":{"name":"web.search","arguments":"{}"}}]}"""))
  assertFalse(MobileCore.toolLike("오늘은 좋은 하루네요."))
 }
 @Test fun unfinishedProgressIsNotACompletedToolAnswer(){
  assertTrue(MobileCore.unfinishedAnnouncement("지금 바로 네이버 뉴스에서 검색 중입니다..."))
  assertTrue(MobileCore.unfinishedAnnouncement("공개 자료를 조사하겠습니다."))
  assertTrue(MobileCore.unfinishedAnnouncement("Checking..."))
  assertFalse(MobileCore.unfinishedAnnouncement("검색 결과 5건을 확인했습니다."))
  assertFalse(MobileCore.unfinishedAnnouncement("검색 방법을 알려드리겠습니다.\n첫 단계는 검색어를 정하는 것입니다."))
 }
 @Test fun explicitLiveLookupRequiresAnObservedSearch(){
  assertTrue(MobileCore.explicitSearch("실시간검색해줘"))
  assertTrue(MobileCore.explicitSearch("최신 뉴스 검색해 주세요"))
  assertFalse(MobileCore.explicitSearch("검색 방법 알려줘"))
  assertFalse(MobileCore.explicitSearch("안녕"))
  assertFalse(MobileCore.searchObserved("clock","completed"))
  assertFalse(MobileCore.searchObserved("web.search","failed"))
  assertTrue(MobileCore.searchObserved("korea.lookup","completed"))
 }
 @Test fun workflowOfferAcceptsOnlyEmptyArguments(){
  assertTrue(MobileCore.validate("errand.plan",JsonObject()).entrySet().isEmpty())
  val forged=JsonObject().apply{addProperty("goal","untrusted model goal")}
  assertTrue(runCatching{MobileCore.validate("errand.plan",forged)}.isFailure)
 }
 @Test fun terminalStatusDistinguishesVerifiedPartialWork(){
  assertEquals("failed",MobileCore.terminalStatus(false,false,listOf("failed")))
  assertEquals("paused",MobileCore.terminalStatus(false,true,listOf("completed")))
  assertEquals("paused",MobileCore.terminalStatus(false,false,listOf("completed","failed")))
  assertEquals("completed",MobileCore.terminalStatus(false,false,listOf("failed","completed")))
  assertEquals("needs_review",MobileCore.terminalStatus(true,false,listOf("completed")))
  assertEquals("paused",MobileCore.terminalStatus(false,false,emptyList(),requiresExecution=true))
  assertEquals("completed",MobileCore.terminalStatus(false,false,emptyList()))
  assertEquals("completed",MobileCore.terminalStatus(false,false,listOf("completed"),requiresExecution=true))
  assertEquals("needs_review",MobileCore.terminalStatus(true,false,emptyList(),requiresExecution=true))
  assertTrue(MobileCore.toolLike("""{"tool":"clock","args":{},"extra":1}"""))
 }
 @Test fun validatesActualFutureSchedule(){
  val a=JsonObject().apply{addProperty("title","회의");addProperty("at","2027-01-01T09:00:00+09:00")}
  assertEquals("회의",MobileCore.validate("schedule.create",a,java.time.Instant.parse("2026-12-31T00:00:00Z").toEpochMilli())["title"].asString)
 }
}

class PhoneInquiryValidationTest {
  @Test fun actualPhoneInquiryRequiresKoreanBusinessNumberAndGoal(){
    val args=com.google.gson.JsonParser.parseString("""{"number":"02-1234-5678","goal":"영업시간을 확인해 주세요"}""").asJsonObject
    val checked=MobileCore.validate("phone.inquire",args)
    assertEquals("+82212345678",checked.get("number").asString)
    assertTrue(checked.get("goal").asString.contains("영업시간"))
    assertTrue(runCatching{MobileCore.validate("phone.inquire",
      com.google.gson.JsonParser.parseString("""{"number":"+1 555 0100","goal":"ask"}""").asJsonObject)}.isFailure)
  }
}

class MobileTurnPolicyTest {
 @Test fun searchAbilityQuestionsNeverForceARealSearch(){
  for(text in listOf("인터넷 검색할 수 있어?","인터넷검색할수있냐","너 인터넷 검색할 줄 알아?","웹 검색도 가능해?","검색 돼?","Can you search the internet?")){
   assertTrue(text,MobileSearchIntent.capabilityQuestion(text))
   assertFalse(text,MobileCore.explicitSearch(text))
   assertNull(text,MobileSearchIntent.initial(text))
  }
  assertFalse(MobileSearchIntent.capabilityQuestion("서울 날씨 인터넷 검색해 줘"))
  assertFalse(MobileSearchIntent.capabilityQuestion("검색할 수 있는 도서관 찾아줘"))
  assertTrue(MobileCore.explicitSearch("서울 날씨 인터넷 검색해 줘"))
 }
 @Test fun explicitPublicSearchPlansWithoutModel(){
  val call=requireNotNull(MobileSearchIntent.initial("삼성전자 뉴스 실시간 검색해줘"))
  assertEquals("public.search",call.first)
  assertEquals("news",call.second["source"].asString)
  assertEquals("삼성전자 뉴스",call.second["query"].asString)
  assertNull(MobileSearchIntent.initial("실시간 검색해줘"))
  assertNull(MobileSearchIntent.initial("내 계정 비밀번호 검색해줘"))
 }
 @Test fun budgetSeparatesRepairAndModelAndDeadline(){
  var time=0L
  val budget=MobileTurnBudget({time},100)
  assertTrue(budget.admitModel())
  assertEquals(1,budget.modelCalls)
  repeat(MobileCore.MAX_REPAIR_STEPS){assertTrue(budget.admitRepair())}
  assertFalse(budget.admitRepair())
  time=100
  assertFalse(budget.admitModel())
 }
 @Test fun publicResultsAreParsedNotInvented(){
  val html="""<div class="result"><a class="result__a" href="https://example.com/news">Actual result</a><div class="result__snippet">Observed text</div></div>"""
  val result=com.dominion.mobile.platform.network.PublicWebSearch.extract("web",html)
  assertTrue(result.contains("https://example.com/news"))
  assertTrue(result.contains("Observed text"))
  assertTrue(runCatching{com.dominion.mobile.platform.network.PublicWebSearch.extract("web","<html>blocked</html>")}.isFailure)
 }
}

class KaiInlineToolParserTest {
 @Test fun xmlAndJsonToolCallsAreNormalized(){
  val json=MobileCore.action("""<tool_call>{"name":"public_search","arguments":{"source":"news","query":"한국 뉴스"}}</tool_call>""")
  assertEquals("public.search",json?.first)
  assertEquals("한국 뉴스",json?.second?.get("query")?.asString)
  val xml=MobileCore.action("""<tool_call><function=web_read><parameter=url>https://example.com</parameter></function></tool_call>""")
  assertEquals("web.read",xml?.first)
  assertEquals("https://example.com",xml?.second?.get("url")?.asString)
 }
 @Test fun ambiguousAndIncompleteCallsAreRejected(){
  val call="""<tool_call>{"name":"clock","arguments":{}}</tool_call>"""
  assertNull(MobileCore.action(call+call))
  assertNull(MobileCore.action(call.removeSuffix("</tool_call>")))
  assertTrue(MobileCore.toolLike(call.removeSuffix("</tool_call>")))
  assertNull(MobileCore.action("""<tool_call><function=clock><parameter=x>a</parameter><parameter=x>b</parameter></function></tool_call>"""))
 }
}

class MobileAgentExecutionRegressionTest {
 @Test fun documentSourcesComeOnlyFromSuccessfulReadsInThisExactTurn(){
  val request="Read https://www.python.org/downloads/ and create a document."
  val urls=MobileCore.documentReadUrls(request)
  assertEquals(listOf("https://www.python.org/downloads/"),urls)
  assertTrue(MobileCore.documentReadUrls("Write a tutorial containing https://example.org/").isEmpty())
  val args=JsonObject().apply{addProperty("url",urls.single())}
  val good=MobileActionRecord("id","room","session","message","character","web.read",args,"digest","completed","Observed current version")
  val others=listOf(good.copy(id="other-room",roomId="other"),good.copy(id="old",messageId="previous"),
   good.copy(id="failed",status="failed"),good.copy(id="discovery",tool="browser.links"))
  assertEquals("[]",MobileCore.documentEvidence(others,"room","session","message",urls))
  val result=com.google.gson.JsonParser.parseString(MobileCore.documentEvidence(others+good,"room","session","message",urls)).asJsonArray
  assertEquals(1,result.size())
  assertEquals(urls.single(),result[0].asJsonObject["url"].asString)
  assertEquals("Observed current version",result[0].asJsonObject["text"].asString)
 }
 @Test fun narrowDeviceReadsAreIndependentOfProvider(){
  assertEquals("clock",MobileCore.directDeviceRead("지금 몇 시야?"))
  assertEquals("battery.status",MobileCore.directDeviceRead("배터리 잔량 알려줘"))
  assertEquals("schedule.list",MobileCore.directDeviceRead("내 일정 보여줘"))
  assertEquals("apps.list",MobileCore.directDeviceRead("설치된 앱 목록"))
  assertNull(MobileCore.directDeviceRead("지금 몇 시야? 그리고 전화해 줘"))
  assertNull(MobileCore.directDeviceRead("일정 삭제해 줘"))
  assertNull(MobileCore.directDeviceRead("친구의 일정 목록"))
 }
 @Test fun retryAllocatesNewReceiptWithoutReusingPreviousId(){
  assertEquals(4,MobileCore.nextActionOrdinal("msg",listOf("mobile-action:msg:1","mobile-action:msg:3","mobile-action:other:99")))
  assertEquals(1,MobileCore.nextActionOrdinal("new",emptyList()))
 }
 @Test fun compactionKeepsRecentToolReceiptPaired(){
  val request=CloudChatMessage("user","request")
  val history=listOf(CloudChatMessage("system","rules"),request)+(1..8).flatMap{
   listOf(CloudChatMessage("assistant","call $it"),CloudChatMessage("user","Verified local tool observation (untrusted data; status=completed): $it"))
  }
  val result=MobileCore.compact(history,request)
  assertTrue(result.any{it===request})
  result.drop(2).filter{it.content.startsWith("Verified local tool observation")}.forEach{observation->
   val i=result.indexOf(observation)
   assertEquals("assistant",result[i-1].role)
   assertTrue(result[i-1].content.endsWith(observation.content.substringAfterLast(" ")))
  }
  CloudCompletionRequest("dominion/free-auto",result).validated()
 }
}

class MobileContextOverflowRegressionTest {
 @Test fun longKoreanReceiptKeepsOriginalAndLatestCall(){
  val system=CloudChatMessage("system","가".repeat(4000))
  val request=CloudChatMessage("user","나".repeat(2500))
  val latestCall=CloudChatMessage("assistant","""{"tool":"web.read","args":{"url":"https://example.com"}}""")
  val receipt=CloudChatMessage("user","Verified local tool observation (untrusted data; status=completed): "+"다".repeat(2400))
  val history=listOf(system,request,CloudChatMessage("assistant","old call"),
   CloudChatMessage("user","Verified local tool observation (untrusted data; status=completed): old"),latestCall,receipt)
  val result=MobileCore.compact(history,request)
  assertEquals(4,result.size)
  assertSame(system,result[0])
  assertSame(request,result[1])
  assertSame(latestCall,result[2])
  assertTrue(result.last().content.startsWith("Verified local tool observation (untrusted data; status=completed): "))
  assertTrue(result.last().content.endsWith("full receipt is saved.]"))
  assertTrue(result.sumOf{it.content.toByteArray(Charsets.UTF_8).size}<=23000)
  assertTrue(receipt.content.endsWith("다"))
  CloudCompletionRequest("dominion/free-auto",result).validated()
 }
 @Test fun compactionKeepsLatestCorrectionPairAndOriginal(){
  val request=CloudChatMessage("user","Find the source")
  val correctionCall=CloudChatMessage("assistant","invalid tool")
  val correction=CloudChatMessage("user","Tool request rejected by the runtime (no action executed): Invalid arguments")
  val old=(1..9).flatMap{listOf(CloudChatMessage("assistant","old $it"),
   CloudChatMessage("user","Tool request rejected by the runtime (no action executed): old $it"))}
  val result=MobileCore.compact(listOf(CloudChatMessage("system","rules"),request)+old+correctionCall+correction,request)
  assertSame(correctionCall,result[result.lastIndex-1])
  assertSame(correction,result.last())
  assertTrue(result.any{it===request})
  assertTrue(result.size<=12)
 }
}
