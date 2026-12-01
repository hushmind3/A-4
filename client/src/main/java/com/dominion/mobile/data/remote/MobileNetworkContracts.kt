package com.dominion.mobile.data.remote


data class DataResponse<T>(val data: T? = null)

data class OwnerProfile(val id: String?, val name: String?, val avatar: String?)
data class OwnerProfileUpdate(val name: String, val avatar: String)
data class AuthResponse(val token: String = "", val account: AccountDto? = null)
data class SignInRequest(val provider_token: String = "", val invite_code: String? = null)
data class PhoneStartRequest(val phone: String = "", val region: String = "KR")
data class PhoneVerifyRequest(val phone: String = "", val code: String = "")
data class CallTokenResponse(
    val room: String = "",
    val token: String = "",
    val url: String = "",
    val expires_at: Long = 0
) {
    fun requireUsable(now: Long = System.currentTimeMillis()): CallTokenResponse {
        val endpoint = java.net.URI(url)
        require(endpoint.scheme == "wss" && !endpoint.host.isNullOrBlank() && endpoint.userInfo == null) {
            "Voice endpoint requires secure WebSocket (wss)"
        }
        require(room.isNotBlank() && token.isNotBlank() && expires_at > now) { "Invalid or expired call session" }
        return this
    }
}
data class NotificationDto(
    val id: String = "",
    val type: String = "",
    val title: String = "",
    val body: String = "",
    val created_at: Long = 0,
    val read: Boolean = false
)
