package com.dominion.mobile.data.harness
import com.dominion.mobile.data.model.AutonomyLevel
import com.google.gson.JsonObject
import org.junit.Assert.*
import org.junit.Test
class MobilePermissionPolicyTest {
 @Test fun existingSettingsDefaultToMiddleAndUnknownSettingsStayConservative(){
  assertEquals(AutonomyLevel.MIDDLE,AutonomyLevel.from(null))
  assertEquals(AutonomyLevel.MINIMUM,AutonomyLevel.from("unrecognized"))
 }
 @Test fun routineWorkUsesSavedAutonomyButNeverAutoAuthorizesPaidOrUnknownTools(){
  for(level in AutonomyLevel.entries){
   assertEquals(level!=AutonomyLevel.MINIMUM,MobilePermissionPolicy.automatic(level,"document.create"))
   assertTrue(MobilePermissionPolicy.automatic(level,"document.create",true))
   for(tool in listOf("phone.inquire","payment.confirm","image.create","request.run","unknown"))
    assertFalse(MobilePermissionPolicy.automatic(level,tool,true))
  }
 }
 @Test fun reviewUsesKoreanLabelsAndExactRequestedContent(){
  val args=JsonObject().apply{addProperty("title","테스트 문서");addProperty("request","자료를 정리해 줘")}
  val detail=MobilePermissionPolicy.details("document.create",args)
  assertTrue(detail.contains("제목\n테스트 문서"));assertFalse(detail.contains("{\""))
  assertEquals("문서로 저장할까요?",MobilePermissionPolicy.title("document.create"))
  assertEquals("요청한 작업을 진행할까요?",MobilePermissionPolicy.title("request.run"))
 }
}
