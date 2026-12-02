package com.dominion.mobile.data.remote

data class ServiceConnectionMetadata(val service:String,val name:String,val configured:Boolean,
    val connected:Boolean,val account:String?=null,val scopes:List<String>?=null,val updated_at:Long?=null)
data class ServiceConnectionCatalog(val services:List<ServiceConnectionMetadata>)
data class ServiceAuthorizationRequest(val status:String,val service:String,val id:String?=null,
    val client_id:String?=null,val scopes:List<String>?=null,val force_consent:Boolean=false,val expires_at:Long?=null){
    fun checked():ServiceAuthorizationRequest=apply{
        require(service in GOOGLE_SERVICES&&status in setOf("pending","connected"))
        if(status=="pending"){
            require(java.util.UUID.fromString(requireNotNull(id)).toString()==id)
            require(client_id?.matches(Regex("[0-9]+-[A-Za-z0-9_-]+\\.apps\\.googleusercontent\\.com"))==true)
            require(scopes?.toSet()==setOf("openid","email",GOOGLE_SERVICES.getValue(service)))
            require(requireNotNull(expires_at)-System.currentTimeMillis() in 1000..300000)
        }
    }
    companion object{
        val GOOGLE_SERVICES=mapOf("gmail" to "https://www.googleapis.com/auth/gmail.readonly",
            "google_calendar" to "https://www.googleapis.com/auth/calendar.events.readonly",
            "google_drive" to "https://www.googleapis.com/auth/drive.metadata.readonly")
    }
}
data class ServiceAuthorizationStatus(val status:String,val service:String?=null)
internal data class ServiceAuthorizationCode(val code:String){override fun toString()="ServiceAuthorizationCode(redacted)"}
