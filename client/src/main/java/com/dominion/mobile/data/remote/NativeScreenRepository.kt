package com.dominion.mobile.data.remote

import com.dominion.mobile.data.NativeUiModules
import com.dominion.mobile.data.NativeUiScreen
import com.dominion.mobile.data.local.EncryptedRecordStore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

data class NativeScreenReply(val status: Int, val etag: String?, val json: String?)
data class NativeScreenCacheEntry(val route: String, val etag: String?, val json: String, val updatedAt: Long)
data class NativeScreenCache(val schema: Int = 1, val screens: List<NativeScreenCacheEntry> = emptyList())
fun interface NativeScreenSource { suspend fun get(route: String, etag: String?): NativeScreenReply }

/** Cache belongs to the existing encrypted account store. A screen download is
 * validated against this app's renderer/host capabilities before persistence. */
internal class NativeScreenRepository(private val cloud: CloudAccountRepository?,
    private val cache: EncryptedRecordStore<NativeScreenCache>, private val modules: NativeUiModules,
    private val bundled: (String) -> String?, private val source: NativeScreenSource? = null) {
    private val gate = Mutex()
    suspend fun load(route: String, actions: Set<String>, kinds: Set<String>, refresh: Boolean): NativeUiScreen = gate.withLock {
        require(route.matches(Regex("[a-z][a-z0-9_/-]{0,119}")) && !route.contains(".."))
        val owner = cloud?.savedAccountId()
        val saved = withContext(Dispatchers.IO) { runCatching { cache.load() }.getOrNull() }
            ?.takeIf { it.schema == 1 && it.screens.size <= 16 } ?: NativeScreenCache()
        val previous = saved.screens.singleOrNull { it.route == route && it.json.length <= 96000 }
        fun compile(json: String) = modules.compiler.compile(json, actions, kinds).also { require(it.route == route) }
        val cached = previous?.let { runCatching { compile(it.json) }.getOrNull() }
        if(!refresh){
            val immediate=cached?:bundled(route)?.let{runCatching{compile(it)}.getOrNull()}
            check(cloud?.savedAccountId()==owner)
            if(immediate!=null)return@withLock immediate
        }
        var result: NativeUiScreen? = null
        if (owner != null) {
            try {
                val reply = (source ?: NativeScreenSource { name, tag -> requireNotNull(cloud).nativeScreen(name, tag) }).get(route, previous?.etag)
                check(cloud?.savedAccountId() == owner)
                if (reply.status == 304) result = requireNotNull(cached)
                else if (reply.status == 200) {
                    val json = requireNotNull(reply.json)
                    val screen = compile(json)
                    val next = NativeScreenCache(screens = (listOf(NativeScreenCacheEntry(route, reply.etag, json,
                        System.currentTimeMillis())) + saved.screens.filter { it.route != route }).take(16))
                    withContext(Dispatchers.IO) { cache.save(next) }
                    result = screen
                }
            } catch (cancelled: CancellationException) { throw cancelled }
            catch (_: Exception) { /* Last valid version remains usable offline. */ }
        }
        check(cloud?.savedAccountId() == owner)
        result ?: cached ?: compile(requireNotNull(bundled(route)) { "Native screen unavailable" })
    }
}
