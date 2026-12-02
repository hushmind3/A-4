package com.dominion.mobile.platform.audio
import org.junit.Assert.*
import org.junit.Test
class VoiceTextTest {
 @Test fun koreanEmphasisIsNotSpokenAsAsterisks(){
  assertEquals("서울은 맑아요.",VoiceText.prepare("**서울**은 맑아요."))
  assertEquals("클로드를 알고 있어요.",VoiceText.prepare("**클로드**를 알고 있어요."))
  assertEquals("네, 할 수 있어요.",VoiceText.prepare("**네, 할 수 있어요.**"))
 }
 @Test fun formattedAnswersKeepMeaningWithoutReadingMarkupLinksOrEmoji(){
  assertEquals("안내\n공식 문서를 확인했어요.",VoiceText.prepare("# 안내\n- [공식 문서](https://example.com/)를 **확인**했어요. 😊"))
  assertEquals("새 가격",VoiceText.prepare("~~옛 가격~~ 새 가격"))
  assertEquals("코드",VoiceText.prepare("`코드`"))
 }
 @Test fun arithmeticAndIntraWordUnderscoresArePreserved(){
  assertEquals("5 * 3 = 15",VoiceText.prepare("5 * 3 = 15"))
  assertEquals("snake_case dunder",VoiceText.prepare("snake_case __dunder__"))
  assertEquals("prefix__dunder__suffix",VoiceText.prepare("prefix__dunder__suffix"))
  assertEquals("제목",VoiceText.prepare("* * *\n제목\n---"))
 }
}
