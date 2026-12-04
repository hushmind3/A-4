package defpackage
import kotlinx.serialization.json.JsonElement
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.MutableStateFlow

// Original wv9; all state mutation is on the owning dispatcher.
class wv9 {
    @JvmField val a: (Any, Any) -> Boolean = { left, right -> left == right }
    @JvmField val b = MutableStateFlow(vv9(null,false,0,false,false,0,0))
    @JvmField var c: String? = null
    @JvmField var d: Any? = null
    @JvmField var e = 0
    @JvmField var f = 0
    @JvmField var g = 0
    @JvmField var h: String? = null
    @JvmField var i = 0
    @JvmField var j: Pair<Int,Boolean>? = null
    @JvmField val k = ArrayList<Pair<Int,CompletableDeferred<Boolean>>>()

    fun a(value: Any) {
        d = value
        val current = e()
        if (current == null || !a(current,value)) {
            val state = b.value
            b.value = vv9.a(state,value,false,0,false,false,0,state.g+1,44)
        }
    }
    fun b(key: String, cache: tu9?): Any? {
        val cached = cache?.d(key)
        c = key; d = cached?.first; e = cached?.second ?: 0
        val state = b.value
        b.value = vv9.a(state,d,false,0,false,false,0,state.g+1,44)
        return d
    }
    fun c(revision: Int, patch: (JsonElement) -> JsonElement?) {
        e = maxOf(e,revision)
        (d as? JsonElement)?.let { d = patch(it) }
        val visible = e() as? JsonElement ?: return
        val next = patch(visible) ?: return
        val current = e()
        if (current == null || !a(next,current)) b.value = vv9.a(b.value,next,false,0,false,false,0,0,126)
    }
    suspend fun d(revision: Int): Boolean {
        j?.let { if(it.first > revision) return it.second }
        val waiter = CompletableDeferred<Boolean>()
        k.add(revision to waiter)
        return waiter.await()
    }
    fun e(): Any? = b.value.a
    fun f(value: Any,key: String,kind: String,revision: Int,cache: tu9?,force: Boolean): Boolean {
        if(key != c) return false
        val resolved = cache?.l(key,kind,value,revision)
        val next = if(resolved == null) value else resolved.first as JsonElement
        e = maxOf(e,resolved?.second ?: revision)
        val old = d
        if(!force && old != null && a(next,old)) return false
        a(next)
        return true
    }
    fun g() { val state = b.value; b.value = vv9.a(state,null,false,state.c+1,false,false,0,0,123) }
    fun h(revision: Int, success: Boolean) {
        if(revision != i) return
        j = revision to success
        val ready = k.filter { it.first < revision }
        k.removeAll { it.first < revision }
        ready.forEach { it.second.complete(success) }
    }
}
