package com.dominion.mobile.data.remote

import java.util.UUID

/** Trusted replacement implementations must preserve the same account-scoped
 * persistent work IDs and idempotency namespace, or migrate them before activation.
 * The host never retries a side effect through a different provider. */
interface WorkSessionModule {
    suspend fun create(clientId: String, kind: String, title: String, request: String,
        metadata: Map<String, String> = emptyMap()): CloudWork
    suspend fun get(id: String): CloudWork
    suspend fun asset(workId: String, assetId: String): ByteArray
    suspend fun message(id: String, text: String, clientId: String): Boolean
    suspend fun cancel(id: String): Boolean
}

fun interface RealtimeRoomModule {
    suspend fun open(request: RealtimeCallRequest): RealtimeCallGrant
}

/** Assembly-time selection; a room grant is still compatible with the existing
 * LiveKit media client, not an arbitrary replacement of that media transport. */
class MobileExecutionModules(
    private val work: WorkSessionModule? = null,
    private val realtime: RealtimeRoomModule? = null
) {
    internal fun bindWork(cloud: CloudAccountRepository): WorkSessionModule {
        val provider = work ?: object : WorkSessionModule {
            override suspend fun create(clientId: String, kind: String, title: String, request: String,
                metadata: Map<String, String>) = cloud.createWork(clientId, kind, title, request, metadata)
            override suspend fun get(id: String) = cloud.work(id)
            override suspend fun asset(workId: String, assetId: String) = cloud.downloadWorkAsset(workId, assetId)
            override suspend fun message(id: String, text: String, clientId: String) = cloud.workMessage(id, text, clientId)
            override suspend fun cancel(id: String) = cloud.cancelWork(id)
        }
        return CheckedWorkSessions(provider, cloud::savedAccountId)
    }

    internal fun bindRealtime(cloud: CloudAccountRepository): RealtimeRoomModule {
        val provider = realtime ?: RealtimeRoomModule { request ->
            cloud.realtimeCall(request.roomId, request.sessionId, request.callId, request.video)
        }
        return CheckedRealtimeRooms(provider, cloud::savedAccountId)
    }
}

internal class CheckedWorkSessions(
    private val provider: WorkSessionModule,
    private val accountId: () -> String?
) : WorkSessionModule {
    private fun id(value: String) { require(UUID.fromString(value).toString() == value) }
    private suspend fun <T> scoped(action: suspend () -> T): T {
        val account = requireNotNull(accountId()) { "DOMINION Cloud login required" }
        return action().also { check(accountId() == account) { "Account changed during work request" } }
    }

    override suspend fun create(clientId: String, kind: String, title: String, request: String,
        metadata: Map<String, String>): CloudWork {
        id(clientId)
        require(kind in setOf("research", "browser", "phone", "admin", "document", "image"))
        val name = title.take(160).trim()
        val body = request.take(3500).trim()
        require(name.isNotBlank() && body.isNotBlank())
        return scoped { provider.create(clientId, kind, name, body, metadata.toMap()) }
            .checked().also { id(it.id); check(it.kind == kind && it.title == name) }
    }

    override suspend fun get(id: String): CloudWork {
        id(id)
        return scoped { provider.get(id) }.checked().also { check(it.id == id) }
    }

    override suspend fun asset(workId: String, assetId: String): ByteArray {
        id(workId); id(assetId)
        return scoped { provider.asset(workId, assetId) }.also { require(it.size in 1..8*1024*1024) }
    }

    override suspend fun message(id: String, text: String, clientId: String): Boolean {
        id(id); id(clientId)
        require(text.isNotBlank() && text.length <= 3000)
        return scoped { provider.message(id, text, clientId) }
    }

    override suspend fun cancel(id: String): Boolean {
        id(id)
        return scoped { provider.cancel(id) }
    }
}

internal class CheckedRealtimeRooms(
    private val provider: RealtimeRoomModule,
    private val accountId: () -> String?
) : RealtimeRoomModule {
    override suspend fun open(request: RealtimeCallRequest): RealtimeCallGrant {
        require(request.accountId.isNotBlank() && request.roomId.isNotBlank() &&
            request.sessionId.isNotBlank() && request.callId.isNotBlank())
        check(accountId() == request.accountId)
        val grant = provider.open(request).verified(request)
        check(accountId() == request.accountId)
        return grant
    }
}
