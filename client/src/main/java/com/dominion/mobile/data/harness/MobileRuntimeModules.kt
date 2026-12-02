package com.dominion.mobile.data.harness

import com.dominion.mobile.data.model.MemoryItem
import com.dominion.mobile.data.remote.CloudChatMessage
import com.dominion.mobile.data.remote.CloudCompletion
import com.dominion.mobile.data.remote.CloudCompletionRequest
import com.dominion.mobile.data.remote.CloudAccountRepository
import com.google.gson.JsonObject

/** Trusted, locally assembled implementations. No model-controlled module loading. */
fun interface MemoryRanker {
    fun rank(candidates: List<MemoryItem>, query: String): List<String>
}

fun interface MobileInferenceModule {
    suspend fun complete(request: CloudCompletionRequest): CloudCompletion
}

interface MobileReadModule {
    suspend fun available(): Set<String>
    suspend fun read(tool: String, args: JsonObject): String
}

/** Public discovery and source reading share one adapter across text and voice.
 * No credentials/cookies, paid fallback or model-selected service endpoint. */
interface PublicWebModule {
    val version: String
    suspend fun search(source: String, query: String): String
    suspend fun page(url: String): String
}

internal object DefaultPublicWebModule : PublicWebModule {
    override val version = "public-web/2"
    override suspend fun search(source: String, query: String) =
        com.dominion.mobile.platform.network.PublicWebSearch.execute(source, query)
    override suspend fun page(url: String) = com.dominion.mobile.platform.network.WebPageReader.fetch(url)
}

class MobileRuntimeModules(
    private val memory: MemoryRanker = MemoryRanker { candidates, query ->
        MemoryRetrieval.retrieve(candidates, candidates.firstOrNull()?.characterId.orEmpty(), query).map { it.id }
    },
    private val inference: MobileInferenceModule? = null,
    private val reads: MobileReadModule? = null,
    private val publicWeb: PublicWebModule = DefaultPublicWebModule
) {
    internal suspend fun publicRead(tool: String, args: JsonObject): String {
        val checked = MobileCore.validate(tool, args)
        return when (tool) {
            "public.search" -> publicWeb.search(checked["source"].asString, checked["query"].asString)
            "web.read" -> publicWeb.page(checked["url"].asString)
            else -> error("Unsupported public read")
        }.also { require(it.isNotBlank() && it.length <= 8000) }
    }
    // The host owns visibility, the original records and result budget, not the ranker.
    fun recall(items: List<MemoryItem>, character: String, query: String): List<MemoryItem> {
        if (query.isBlank()) return emptyList()
        val eligible = items.filter { it.characterId == character && it.serverBacked != true && it.retrievalEligible != false }
        if (eligible.isEmpty()) return emptyList()
        val byId = eligible.associateBy { it.id }
        return memory.rank(eligible.toList(), query.take(300)).asSequence().distinct()
            .mapNotNull { byId[it] }.take(4).toList()
    }

    internal suspend fun complete(cloud: CloudAccountRepository, model: String,
        messages: List<CloudChatMessage>, maxTokens: Int = 512, nativeTools: List<String>? = null): CloudCompletion {
        val request = CloudCompletionRequest(model, messages, max_tokens = maxTokens, native_tools = nativeTools).validated()
        val answer = if (inference == null) cloud.completeForMobile(model, messages, maxTokens, nativeTools)
            else {
                val account = requireNotNull(cloud.savedAccountId())
                inference.complete(request).also { check(cloud.savedAccountId() == account) }
            }
        require(answer.model.matches(Regex("[A-Za-z0-9@._:/-]{1,160}")) &&
            (answer.model == model || model == "dominion/free-auto") && answer.content.isNotBlank() && answer.content.length <= 16000)
        return answer
    }

    private val allowedReads = setOf("web.search", "browser.read", "browser.links")

    internal suspend fun availableReads(cloud: CloudAccountRepository): Set<String> =
        (if (reads == null) cloud.directToolNames() else reads.available()).intersect(allowedReads)

    internal suspend fun read(cloud: CloudAccountRepository, tool: String, args: JsonObject): String {
        require(tool in allowedReads)
        if (reads == null) return cloud.directTool(tool, args)
        val account = requireNotNull(cloud.savedAccountId())
        return reads.read(tool, args.deepCopy()).also { check(cloud.savedAccountId() == account) }
    }
}
