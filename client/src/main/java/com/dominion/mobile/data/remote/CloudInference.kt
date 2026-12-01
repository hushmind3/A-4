package com.dominion.mobile.data.remote

internal fun inferenceFailureMessage(error:Throwable):String = when(error){
    is retrofit2.HttpException -> when(error.code()){
        401,403 -> "로그인 상태를 확인하지 못했습니다. 계정에서 다시 로그인해 주세요."
        429 -> "서비스 이용 한도에 도달했습니다. 잠시 후 다시 시도해 주세요."
        502,503,504 -> "AI 응답 서비스에 연결하지 못했습니다. 잠시 후 다시 시도해 주세요."
        else -> "요청을 처리하지 못했습니다. 다시 시도해 주세요."
    }
    is java.io.IOException -> "네트워크 연결을 확인한 뒤 다시 시도해 주세요."
    else -> "요청을 처리하지 못했습니다. 다시 시도해 주세요."
}

data class CloudChatMessage(val role:String,val content:String)
data class CloudCompletionRequest(val model:String,val messages:List<CloudChatMessage>,
    val max_tokens:Int=512,val stream:Boolean=false,val native_tools:List<String>?=null) {
    fun validated():CloudCompletionRequest {
        require(model.matches(Regex("[A-Za-z0-9@._:/-]{1,160}")) && max_tokens in 1..1024 && !stream)
        require(messages.size in 1..12 && messages.last().role=="user" &&
            messages.withIndex().all{(i,m)->(m.role in setOf("user","assistant") || i==0 && m.role=="system") &&
                m.content.isNotBlank() && m.content.length<=16000} &&
            messages.sumOf{it.content.toByteArray(Charsets.UTF_8).size}<=24000)
        require(native_tools==null || (native_tools.size<=32 && native_tools.distinct().size==native_tools.size && native_tools.all{it.matches(Regex("[a-z][a-z0-9.]{0,63}"))}))
        return this
    }
}
data class CloudCompletionChoice(val message:CloudChatMessage?=null)
data class CloudCompletionResponse(val id:String?=null,val model:String?=null,val choices:List<CloudCompletionChoice>?=null) {
    fun verified(requested:String):CloudCompletion {
        val answer=requireNotNull(choices?.singleOrNull()?.message)
        require(!id.isNullOrBlank() && answer.role=="assistant" && answer.content.isNotBlank() && answer.content.length<=16000)
        val actual=requireNotNull(model)
        require(actual.matches(Regex("[A-Za-z0-9@._:/-]{1,160}")) &&
            (actual==requested || requested=="dominion/free-auto"))
        return CloudCompletion(actual,answer.content)
    }
}
data class CloudCompletion(val model:String,val content:String)
object CloudModelProtocol {
    fun append(history:List<CloudChatMessage>,text:String,role:String="user"):List<CloudChatMessage> {
        require(role in setOf("user","assistant") && text.isNotBlank())
        val result=(history+CloudChatMessage(role,text.take(16000))).takeLast(12).toMutableList()
        while(result.size>1 && result.sumOf{it.content.toByteArray(Charsets.UTF_8).size}>24000)result.removeAt(0)
        while(result.size>1 && result.first().role!="user")result.removeAt(0)
        return result
    }
}
