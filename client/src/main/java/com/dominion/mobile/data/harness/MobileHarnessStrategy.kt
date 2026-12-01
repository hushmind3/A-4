package com.dominion.mobile.data.harness

import com.dominion.mobile.data.remote.CloudChatMessage
import com.dominion.mobile.data.remote.CloudCompletion
import com.dominion.mobile.data.remote.EngineTool
import com.google.gson.JsonObject
import java.util.concurrent.atomic.AtomicBoolean

/** A trusted, app-composed decision algorithm, created once per admitted turn.
 * No mutable application state, credentials, approval or execution APIs. */
fun interface MobileHarnessStrategyFactory {
    fun create(): MobileHarnessStrategy
}

data class HarnessTurn(
    val model: String,
    val messages: List<CloudChatMessage>,
    val originalRequest: CloudChatMessage,
    val availableTools: List<String>,
    val reads: Int,
    val modelCalls: Int,
    val repairs: Int
)

data class HarnessReadCandidate(val tool: String, val args: JsonObject)

data class HarnessFailure(
    val originalText: String,
    val tool: String,
    val args: JsonObject,
    val availableReads: Set<String>,
    val learnedAlternative: String?
)

fun interface HarnessInference {
    suspend fun complete(): CloudCompletion
}

interface MobileHarnessStrategy {
    fun initialRead(text: String, availableTools: Set<String>): HarnessReadCandidate? = null
    suspend fun next(turn: HarnessTurn, inference: HarnessInference): CloudCompletion
    fun shouldRepair(reason: String, outcomes: List<String>, repair: Int): Boolean = true
    fun recover(failure: HarnessFailure): HarnessReadCandidate? = null
}

/** One-shot host inference. Concurrent or later calls cannot exceed the turn budget. */
internal class SingleTurnInference(private val request: suspend () -> CloudCompletion) : HarnessInference {
    private val available = AtomicBoolean(true)
    override suspend fun complete(): CloudCompletion {
        check(available.compareAndSet(true, false)) { "Inference already used or closed" }
        return request()
    }
    fun close() { available.set(false) }
}

object DefaultMobileHarnessStrategyFactory : MobileHarnessStrategyFactory {
    override fun create(): MobileHarnessStrategy = object : MobileHarnessStrategy {
        override fun initialRead(text: String, availableTools: Set<String>): HarnessReadCandidate? =
            MobileSearchIntent.initial(text)?.takeIf { it.first in availableTools }
                ?.let { HarnessReadCandidate(it.first, it.second) }

        override suspend fun next(turn: HarnessTurn, inference: HarnessInference): CloudCompletion =
            inference.complete()

        override fun recover(failure: HarnessFailure): HarnessReadCandidate? {
            if (failure.tool == "public.search" && failure.args["source"].asString == "news" &&
                "korea.lookup" in failure.availableReads) {
                val query = failure.args["query"].asString
                if (failure.originalText.contains(query))
                    return HarnessReadCandidate("korea.lookup", JsonObject().apply {
                        addProperty("source", "naver-news")
                        addProperty("query", query)
                    })
            }
            return failure.learnedAlternative?.takeIf { it in failure.availableReads }
                ?.let { HarnessReadCandidate(it, failure.args.deepCopy()) }
        }
    }
}

/** All candidates pass existing host admission. Initial/recovery shortcuts
 * are restricted to public reads and cannot expand a failed request. */
internal object MobileStrategyGuard {
    fun answer(answer: CloudCompletion, model: String): CloudCompletion {
        require(answer.model.matches(Regex("[A-Za-z0-9@._:/-]{1,160}")) &&
            (answer.model == model || model == "dominion/free-auto") &&
            answer.content.isNotBlank() && answer.content.length <= 16000)
        return answer
    }

    fun readCandidate(candidate: HarnessReadCandidate, tools: List<EngineTool>, original: String): Pair<String, JsonObject>? {
        if (candidate.tool != "public.search" || !MobileCore.explicitSearch(original)) return null
        val checked = checkedRead(candidate, tools) ?: return null
        val query = checked.second["query"].asString
        if (!original.contains(query)) return null
        // Preserve the existing explicit-search/private-data admission.
        val admitted = MobileSearchIntent.initial(original) ?: return null
        return checked.takeIf { it.first == admitted.first && it.second == admitted.second }
    }

    fun recoveryCandidate(candidate: HarnessReadCandidate, tools: List<EngineTool>,
        original: String, failedTool: String, failedArgs: JsonObject): Pair<String, JsonObject>? {
        val checked = checkedRead(candidate, tools) ?: return null
        val (tool, args) = checked
        return when {
            failedTool == "public.search" && failedArgs["source"].asString == "news" &&
                tool == "korea.lookup" && args["source"].asString == "naver-news" &&
                args["query"].asString == failedArgs["query"].asString &&
                original.contains(args["query"].asString) -> checked
            failedTool in setOf("web.read","browser.read") && tool in setOf("web.read","browser.read") &&
                tool != failedTool && args["url"].asString == failedArgs["url"].asString -> checked
            else -> null
        }
    }

    private fun checkedRead(candidate: HarnessReadCandidate, tools: List<EngineTool>): Pair<String, JsonObject>? =
        runCatching {
            require(tools.any { it.name == candidate.tool && !it.approval } && candidate.tool != "errand.plan")
            candidate.tool to MobileCore.validate(candidate.tool, candidate.args.deepCopy())
        }.getOrNull()
}
