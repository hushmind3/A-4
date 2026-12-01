package com.dominion.mobile.data.harness

import com.dominion.mobile.data.model.MemoryItem
import java.text.Normalizer
import java.util.Locale
import kotlin.math.ln


/** Account-scoped state is supplied by the caller. No plaintext index on disk. */
internal object MemoryRetrieval {
    private val separators = Regex("[^\\p{L}\\p{N}]+")
    private fun canonical(text: String) = Normalizer.normalize(text.trim(), Normalizer.Form.NFC)

    fun terms(value: String): Set<String> = buildSet {
        canonical(value).lowercase(Locale.ROOT).split(separators).forEach { word ->
            if (word.length >= 2) {
                add(word)
                if (word.any { it in '가'..'힣' }) word.windowed(2).forEach { add(it) }
            }
        }
    }

    fun retrieve(items: List<MemoryItem>, character: String, query: String): List<MemoryItem> {
        val q = terms(query.take(300))
        if (q.isEmpty()) return emptyList()
        // Filter before deduplication: inaccessible records must not suppress local ones.
        // Keep the newest exact duplicate in retrieval only; preserve stored originals.
        val visible = items.asSequence()
            .filter { it.characterId == character && it.serverBacked != true && it.retrievalEligible != false }
            .sortedWith(compareByDescending<MemoryItem> { it.createdAt }.thenBy { it.id })
            .distinctBy { canonical(it.text) }.toList()
        if (visible.isEmpty()) return emptyList()
        val df = mutableMapOf<String, Int>()
        var totalLength = 0L
        data class Match(val item: MemoryItem, val length: Int, val matched: Set<String>)
        val candidates = ArrayList<Match>()
        for (item in visible) {
            val doc = terms(item.text.take(4000))
            totalLength += doc.size
            val matched = doc.intersect(q)
            if (matched.isEmpty()) continue
            matched.forEach { term -> df[term] = (df[term] ?: 0) + 1 }
            candidates.add(Match(item, doc.size, matched))
        }
        val avg = (totalLength.toDouble() / visible.size).coerceAtLeast(1.0)
        val weights = df.mapValues { (_, count) ->
            ln(1 + (visible.size - count + 0.5) / (count + 0.5))
        }
        return candidates.map { hit ->
            val norm = 2.2 / (1 + 1.2 * (0.25 + 0.75 * hit.length / avg))
            hit.item to hit.matched.sumOf { weights.getValue(it) * norm }
        }.sortedWith(compareByDescending<Pair<MemoryItem, Double>> { it.second }
            .thenByDescending { it.first.createdAt }.thenBy { it.first.id })
            .take(4).map { it.first }
    }
}
