package com.dominion.mobile.data.harness

import com.dominion.mobile.data.model.AutonomyLevel
import com.google.gson.JsonObject

/** Conditional approval at the trusted execution boundary, rather than an
 * always-approve flag supplied by a model. Pattern reviewed against MIT
 * openai/openai-agents-python v0.26.1 needs_approval / RunState. No SDK code
 * or provider-specific run state is embedded in the mobile data model. */
internal object MobilePermissionPolicy {
    private val routine=setOf("memory.save","schedule.create","document.create","task.delegate","browser.task",
        "email.draft","sms.draft","calendar.draft","maps.open","korea.open","apps.open","phone.dial","account.connect")
    fun automatic(level:AutonomyLevel,tool:String,taskGranted:Boolean=false):Boolean =
        tool in routine && (level!=AutonomyLevel.MINIMUM || taskGranted)

    fun title(tool:String):String=when(tool){
        "request.run"->"요청한 작업을 진행할까요?"
        "account.connect"->"서비스 계정 연결이 필요해요"
        "document.create"->"문서로 저장할까요?"
        "task.delegate"->"이 업무를 맡길까요?"
        "browser.task"->"이 웹 업무를 진행할까요?"
        "memory.save"->"이 내용을 기억할까요?"
        "schedule.create","calendar.draft"->"이 일정을 추가할까요?"
        "phone.inquire"->"전화 문의를 진행할까요?"
        "phone.dial"->"전화 화면을 열까요?"
        "email.draft"->"메일 작성 화면을 열까요?"
        "sms.draft"->"문자 작성 화면을 열까요?"
        "maps.open"->"지도로 안내할까요?"
        "apps.open","korea.open"->"이 서비스를 열까요?"
        else->"이 작업을 진행할까요?"
    }
    fun details(tool:String,args:JsonObject?):String {
        if(args==null)return "진행할 내용을 확인해 주세요."
        val labels=mapOf("request" to "요청","title" to "제목","text" to "내용","number" to "전화번호",
            "goal" to "문의 내용","address" to "받는 사람","subject" to "제목","body" to "내용",
            "at" to "일시","note" to "메모","query" to "찾을 내용","url" to "사이트","sites" to "추가 사이트",
            "package" to "앱","service" to "서비스")
        val content=args.entrySet().filter{it.value.isJsonPrimitive&&it.value.asJsonPrimitive.isString}
            .joinToString("\n\n"){(labels[it.key]?:"내용")+"\n"+it.value.asString}
        return content+if(tool=="phone.inquire")"\n\n연결된 전화 서비스의 통화 요금이 발생할 수 있어요."else ""
    }
}
