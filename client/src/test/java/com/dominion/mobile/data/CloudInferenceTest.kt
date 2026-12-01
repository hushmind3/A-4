package com.dominion.mobile.data
import com.dominion.mobile.data.remote.*
import org.junit.Assert.*
import org.junit.Test
import okhttp3.ResponseBody.Companion.toResponseBody
class CloudInferenceTest {
 @Test fun aiServiceFailuresDoNotTellSignedInUsersToReconnectGoogle(){
  fun message(code:Int)=inferenceFailureMessage(retrofit2.HttpException(retrofit2.Response.error<Any>(code,"{}".toResponseBody())))
  assertTrue(message(401).contains("로그인"))
  assertTrue(message(429).contains("한도"))
  for(code in listOf(502,503,504)){
   assertTrue(message(code).contains("AI 응답 서비스"))
   assertFalse(message(code).contains("Google"))
   assertFalse(message(code).contains("로그인"))
  }
  assertTrue(inferenceFailureMessage(java.io.IOException()).contains("네트워크"))
 }
 @Test fun responseMustBeRealAndMatchRequestedModel(){
  val answer=CloudCompletionResponse("id","@cf/model",listOf(CloudCompletionChoice(CloudChatMessage("assistant","ok"))))
  assertEquals("ok",answer.verified("@cf/model").content)
  assertEquals("@cf/model",answer.verified("dominion/free-auto").model)
  assertTrue(runCatching{answer.verified("other")}.isFailure)
  assertTrue(runCatching{answer.copy(choices=emptyList()).verified("@cf/model")}.isFailure)
 }
}
