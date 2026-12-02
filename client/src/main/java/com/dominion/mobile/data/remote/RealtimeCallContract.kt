package com.dominion.mobile.data.remote

data class RealtimeCallRequest(val accountId: String, val roomId: String, val sessionId: String,
    val callId: String, val video: Boolean)

data class RealtimeCallGrant(val accountId: String? = null, val roomId: String? = null,
    val sessionId: String? = null, val callId: String? = null, val agentIdentity: String? = null,
    val videoAllowed: Boolean = false, val media: CallTokenResponse? = null,
    val admission: RealtimeAdmissionGrant? = null) {
    fun verified(request: RealtimeCallRequest): RealtimeCallGrant {
        check(accountId == request.accountId && roomId == request.roomId &&
            sessionId == request.sessionId && callId == request.callId)
        require(agentIdentity?.let(::validMobileId) == true && (!request.video || videoAllowed))
        requireNotNull(media).requireUsable()
        requireNotNull(admission).verified()
        return this
    }
    companion object {
        fun matchesParticipants(agent: String, peers: List<String>, requirePresent: Boolean): Boolean =
            if (peers.isEmpty()) !requirePresent else peers.size == 1 && peers.single() == agent
    }
}

/** A media session is distinct from the persistent conversation session above.
 * This challenge is issued by our authenticated backend, never by model output. */
data class RealtimeAdmissionGrant(val sessionId: String, val channelEpoch: String,
    val nonce: String, val mobileIdentity: String) {
    fun verified(): RealtimeAdmissionGrant {
        require(listOf(sessionId, channelEpoch).all { it.matches(Regex("[a-f0-9-]{36}")) })
        require(nonce.matches(Regex("[A-Za-z0-9_-]{43}")))
        require(mobileIdentity.matches(Regex("mobile-[a-f0-9-]{18}")))
        return this
    }
}
