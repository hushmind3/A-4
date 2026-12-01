package com.dominion.mobile.data.harness

import com.dominion.mobile.data.model.*
import java.security.MessageDigest
import java.util.Locale

/** Select only user attachments in this conversation. Never silently resend unrelated files. */
internal object AttachmentTurnContext {
    data class Ref(val id:String,val name:String,val mime:String,val image:Boolean,val previous:Boolean)
    private val reference=Regex("""(?i)(?:아까|이전|위의?|첨부한|올린|그|해당)\s*(?:첨부\s*)?(?:파일|문서|코드|소스|함수|클래스|자료|이미지)|첨부\s*파일|\b(?:that|previous|attached|earlier)\s+(?:file|document|code|source|function|image)\b""")
    private fun refs(message:Message,previous:Boolean):List<Ref> {
        val ids=message.attachmentIds.orEmpty()
        return ids.distinct().map { id->
            val meta=message.attachments.orEmpty().firstOrNull{it.id==id}
            val card=message.card?.takeIf{ids.size==1}
            val name=meta?.name?:card?.title?.takeIf{it.isNotBlank()}?:"unnamed attachment"
            val mime=meta?.mimeType?:if(card?.subtitle=="텍스트 문서")"text/plain" else ""
            Ref(id,name,mime,mime.startsWith("image/")||(meta==null&&card?.kind==CardKind.IMAGE),previous)
        }
    }
    fun select(room:Conversation,owner:Message):List<Ref>{
        if(owner.conversationId!=room.id||owner.sender!=MessageSender.USER)return emptyList()
        val index=room.messages.indexOfFirst{it.id==owner.id}
        if(index<0)return emptyList()
        val current=refs(owner,false)
        if(current.isNotEmpty())return current.take(3)
        val previous=room.messages.take(index).asReversed().filter{
            it.conversationId==room.id&&it.sender==MessageSender.USER&&it.status==MessageStatus.SENT&&it.attachmentIds.orEmpty().isNotEmpty()
        }
        val query=owner.text.lowercase(Locale.ROOT)
        val named=previous.asSequence().flatMap{refs(it,true).asSequence()}.filter{
            it.name!="unnamed attachment"&&it.name.length>=3&&query.contains(it.name.lowercase(Locale.ROOT))
        }.distinctBy{it.name.lowercase(Locale.ROOT)}.take(3).toList()
        if(named.isNotEmpty())return named
        return if(reference.containsMatchIn(owner.text))previous.firstOrNull()?.let{refs(it,true).take(3)}.orEmpty() else emptyList()
    }

    /** UTF-8 limits are measured in bytes, not UTF-16 characters. */
    fun bounded(text:String,maxBytes:Int):String {
        var index=0;var used=0
        while(index<text.length){
            val cp=text.codePointAt(index)
            val size=when{cp<=0x7f->1;cp<=0x7ff->2;cp<=0xffff->3;else->4}
            if(used+size>maxBytes)break
            index+=java.lang.Character.charCount(cp);used+=size
        }
        return text.substring(0,index)
    }
    fun bytes(text:String)=text.toByteArray(Charsets.UTF_8).size
    fun digest(data:ByteArray)=MessageDigest.getInstance("SHA-256").digest(data).joinToString(""){"%02x".format(it.toInt() and 255)}
    fun header(ref:Ref,data:ByteArray):String =
        "["+(if(ref.previous)"REFERENCED FILE" else "ATTACHED FILE")+": "+
            ref.name.filterNot{it.isISOControl()}.take(160)+", "+data.size+" bytes, sha256="+digest(data)+"]"
    /** Prefer a window around named symbols in a bounded source scan. */
    fun excerpt(data:ByteArray,query:String,maxBytes:Int):String {
        require(data.isNotEmpty()&&maxBytes>=128)
        val scan=minOf(data.size,256*1024)
        val sample=data.copyOfRange(0,scan)
        require(sample.none{it==0.toByte()}){"Binary data is not text"}
        val text=sample.toString(Charsets.UTF_8)
        require(text.isNotBlank()){"Empty text document"}
        val lines=text.split('\n')
        val terms=Regex("""[A-Za-z_][A-Za-z_0-9]{2,}""").findAll(query).map{it.value}.distinct().take(16).toList()
        val patterns=terms.map{Regex("""\b"""+Regex.escape(it)+"""\b""")}
        val best=if(patterns.isEmpty())0 else lines.indices.maxByOrNull{i->patterns.count{it.containsMatchIn(lines[i])}}?:0
        val relevant=patterns.any{it.containsMatchIn(lines[best])}
        val start=if(relevant)(best-3).coerceAtLeast(0)else 0
        val window=bounded(lines.subList(start,lines.size).joinToString("\n"),(maxBytes-120).coerceAtLeast(0))
        return "Excerpt starting at line "+(start+1)+"; scanned "+scan+"/"+data.size+
            " bytes (not a whole-file guarantee):\n"+window
    }
}
