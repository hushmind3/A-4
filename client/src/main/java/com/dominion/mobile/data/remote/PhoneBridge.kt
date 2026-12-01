package com.dominion.mobile.data.remote

import android.content.Context
import com.dominion.mobile.data.local.EncryptedRecordStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrl

data class PhoneBridgeConfig(val origin:String,val token:String){
    fun checked():PhoneBridgeConfig{
        val url=origin.trim().toHttpUrl()
        require(url.isHttps&&url.username.isEmpty()&&url.password.isEmpty()&&
            url.encodedPath=="/"&&url.query==null&&url.fragment==null)
        require(token.length in 40..256&&token.none{it.isISOControl()||it.isWhitespace()})
        return copy(origin=url.toString().removeSuffix("/"))
    }
    override fun toString()="PhoneBridgeConfig(origin=$origin,token=[redacted])"
}
data class PhoneBridgeCall(val id:String,val number:String,val goal:String,val approved:Boolean=true)
data class PhoneBridgeHealth(val status:String="",val approved_numbers:Int=0) {
    fun checked():PhoneBridgeHealth {
        require(status=="ok"&&approved_numbers>=0)
        return this
    }
}
internal data class PhoneBridgeState(val config:PhoneBridgeConfig,val pending:PhoneBridgeCall?=null,
    val providerId:String?=null,val dispatchStarted:Boolean?=null)
data class PhoneBridgeUtterance(val seq:Int=0,val speaker:String="",val text:String="",val created:Long=0)
data class PhoneBridgeReceipt(val id:String,val status:String,val answered:Int=0,val consent:Int=0,
    val summary:String?=null,val evidence:String?=null,val reason:String?=null,
    val utterances:List<PhoneBridgeUtterance>?=null){
    val terminal get()=status in setOf("reported","ended","failed","cancelled","unknown","expired")
}
internal class PhoneBridge(private val context:Context,account:String,
    private val modules:PhoneTransportModules=PhoneTransportModules(),
    private val accountValid:()->Boolean={true}){
    private val accountKey=com.dominion.mobile.data.VisualGesture.digest(account.toByteArray(Charsets.UTF_8)).take(24)
    private val store=EncryptedRecordStore(context,"dominion_phone_bridge_"+accountKey,PhoneBridgeState::class.java)
    companion object{private val journalLock=Any()}
    private fun journal(id:String):EncryptedRecordStore<PhoneBridgeState>{
        require(java.util.UUID.fromString(id).toString()==id)
        return EncryptedRecordStore(context,"dominion_phone_call_"+accountKey+"_"+id,PhoneBridgeState::class.java)
    }
    fun load()=synchronized(journalLock){store.load()}
    fun saveConfig(config:PhoneBridgeConfig)=synchronized(journalLock){
        require(store.load()?.pending==null){"기존 전화 업무를 먼저 확인하세요"}
        store.save(PhoneBridgeState(config.checked()))
    }
    fun reserve(call:PhoneBridgeCall,config:PhoneBridgeConfig?=null):PhoneBridgeConfig=synchronized(journalLock){
        val saved=store.load()
        require(saved?.pending==null){"기존 전화 업무를 먼저 확인하세요"}
        val cfg=(config?:requireNotNull(saved?.config){"전화 대행 서버를 먼저 설정하세요"}).checked()
        require(journal(call.id).load()==null){"동일 전화 업무 재발신 금지"}
        check(accountValid())
        PhoneTransportContract.checkCall(call)
        val entry=PhoneBridgeState(cfg,call,modules.selected(),false)
        journal(call.id).save(entry)
        store.save(entry)
        cfg
    }
    fun reserved(id:String):PhoneBridgeState?=synchronized(journalLock){
        journal(id).load()?.also{check(it.pending?.id==id)}
    }
    fun clearPending(id:String)=synchronized(journalLock){
        val current=requireNotNull(store.load())
        check(current.pending?.id==id)
        store.save(current.copy(pending=null))
    }

    // Old manual-dialog records had only the account pending row. They can be
    // reconciled via the original HTTP provider but must never be re-started.
    private fun recorded(call:PhoneBridgeCall):PhoneBridgeState =
        (journal(call.id).load() ?: store.load()?.takeIf{it.pending==call})
            ?.also{check(it.pending==call)} ?: error("전화 업무 예약 기록 없음")

    suspend fun health(config:PhoneBridgeConfig):PhoneBridgeHealth {
        check(accountValid())
        return modules.resolve(modules.selected()).health(config.checked()).checked()
            .also{check(accountValid())}
    }

    suspend fun instruction(config:PhoneBridgeConfig,call:PhoneBridgeCall,text:String):Boolean {
        PhoneTransportContract.checkCall(call)
        val clean=text.trim()
        require(clean.length in 1..500&&clean.none{it=='\u0000'})
        check(accountValid())
        val entry=synchronized(journalLock){recorded(call)}
        check(entry.config==config.checked())
        return modules.resolve(entry.providerId).instruction(entry.config,call,clean)
            .also{check(accountValid())}
    }

    suspend fun request(config:PhoneBridgeConfig,call:PhoneBridgeCall,method:String):PhoneBridgeReceipt? {
        PhoneTransportContract.checkCall(call)
        require(method in setOf("start","status","cancel"))
        check(accountValid())
        val entry=withContext(Dispatchers.IO){synchronized(journalLock){
            val saved=recorded(call)
            check(saved.config==config.checked())
            if(method=="start"){
                check(saved.dispatchStarted==false){"동일 전화 업무 재발신 금지"}
                check(store.load()?.pending==call)
                // Persist before invoking any provider. Ambiguous outcomes are
                // reconciled with status, not another POST or another provider.
                journal(call.id).save(saved.copy(dispatchStarted=true))
            }
            saved
        }}
        check(accountValid())
        val result=modules.resolve(entry.providerId).request(entry.config,call,method)
        check(accountValid())
        return PhoneTransportContract.checkReceipt(call,method,result)
    }
}
