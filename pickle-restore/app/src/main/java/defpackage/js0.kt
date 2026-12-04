package defpackage
import kotlinx.serialization.json.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

// App-owned expression scope, with SDK observer/overlay boundaries.
class js0(locals: Map<String,JsonElement>,params: Map<String,JsonElement>,
    @JvmField val a: Map<String,g16>,private val overlayPresented: ((String)->Boolean)?,
    @JvmField val d: Boolean,@JvmField val e: Boolean,@JvmField val f: Boolean,
    private val scope: CoroutineScope): or4 {
    private val bindings=HashMap<String,HashMap<String,is0>>()
    private val widgets=HashMap<String,HashMap<String,is0>>()
    @JvmField val g=locals.mapValues { y07(it.value) }
    @JvmField val h=LinkedHashMap(params.mapValues { y07(it.value) })
    @JvmField var i: wv9?=null
    @JvmField var j: JsonElement?=null
    @JvmField var k: ((String)->Unit)?=null
    @JvmField var l: Map<String,bw9> = emptyMap()
    @JvmField val m=MutableStateFlow(false)
    @JvmField val n=y07(JsonPrimitive(true))
    @JvmField var o=false
    @JvmField val p=LinkedHashMap<String,JsonElement>()
    @JvmField var q: LinkedHashMap<String,JsonElement>?=null
    @JvmField val r=LinkedHashSet<String>()
    @JvmField var s: ((String)->Unit)?=null
    @JvmField var t: xd0?=null
    @JvmField var u: LinkedHashMap<String,JsonElement>?=null
    private var loadingJob: Job?=null
    private var shownAt: Long?=null
    init {
        for((key,value) in a) {
            val parts=key.split('.')
            if(parts.size==2) bindings.getOrPut(parts[0]) { HashMap() }[parts[1]]=is0(key,value)
            else if(parts.size==3 && parts[0]=="widget") widgets.getOrPut(parts[1]) { HashMap() }[parts[2]]=is0(key,value)
        }
    }
    override fun a(path: ArrayList<wf8>)=g(path,true)
    fun b(excluded: Set<String>) { if(q==null) q=LinkedHashMap(p.filterKeys { it !in excluded }) }
    fun c(): Boolean=i?.let { j!=null && it.e()==null && !it.b.value.b } ?: false
    fun d(): Boolean=r5f.d(n.a()) ?: true
    fun e(name: String): y07?=g[name]?.also { it.c?.read() }
    fun f(path: String): JsonElement=g(ArrayList<wf8>(path.split('.').map { sf8(it) }),true)
    fun g(path: ArrayList<wf8>,allowSkeleton: Boolean): JsonElement {
        val root=(path.getOrNull(0) as? sf8)?.a ?: return JsonNull
        val field=(path.getOrNull(1) as? sf8)?.a
        fun walk(value: JsonElement?,offset: Int)=value?.let { pr4.c(path,it,offset) } ?: JsonNull
        when(root) {
            "lookup" -> {
                s?.invoke(root)
                val lookup=field?.let { l[it] } ?: return JsonNull
                val condition=lookup.a.b
                return if(condition==null || pr4.e(pr4.b(condition,eo4(lookup.b,null,6)))) walk(lookup.d,2) else JsonNull
            }
            "overlay" -> return if(path.size==3 && field!=null && (path[2] as? sf8)?.a=="presented") JsonPrimitive(overlayPresented?.invoke(field)?:false) else JsonNull
            "params" -> return walk(field?.let { h[it]?.a() },2)
            "screen" -> {
                if(path.size!=2 || field==null) return JsonNull
                return when(field) {
                    "data_failed" -> { s?.invoke(root); JsonPrimitive(i?.b?.value?.b?:false) }
                    "next_page_failed" -> { s?.invoke(root); JsonPrimitive(i?.b?.value?.e?:false) }
                    "card" -> JsonPrimitive(d)
                    "drawer_root" -> JsonPrimitive(e)
                    "visible" -> JsonPrimitive(d())
                    "embedded" -> JsonPrimitive(f)
                    else -> { r.add("screen."+field); JsonNull }
                }
            }
            "widget" -> {
                val prop=(path.getOrNull(2) as? sf8)?.a
                if(field==null || prop==null) return JsonNull
                val binding=widgets[field]?.get(prop)
                return if(binding!=null) walk(j(root,binding),3) else { r.add("widget."+field+"."+prop); JsonNull }
            }
            "data" -> {
                s?.invoke(root)
                if(allowSkeleton && m.value && j!=null) return walk(j,1)
                return walk(i?.e() as? JsonElement,1)
            }
            "local" -> {
                val local=field?.let { g[it] } ?: return JsonNull
                val key="local."+field
                val value=u?.get(key) ?: local.a()
                local.b?.let { t?.i(key,it) }
                return walk(value,2)
            }
        }
        if(field==null) return JsonNull
        val binding=bindings[root]?.get(field)
        return if(binding!=null) walk(j(root,binding),2) else { r.add(root+"."+field); JsonNull }
    }
    fun h(name: String,value: JsonElement,animation: s2c?) { g[name]?.c(animation,value) }
    fun j(root: String,binding: is0): JsonElement {
        val key=binding.a
        q?.get(key)?.let { return it }
        s?.invoke(root)
        u?.get(key)?.let { return it }
        t?.let { tracker -> (binding.b.c?.invoke() ?: ((tracker.b as Map<*, *>)[key] as s2c?))?.let { tracker.i(key,it) } }
        return binding.b.a().also { if(o) p[key]=it }
    }
    fun k(params: Map<String,JsonElement>) { params.forEach { (key,value) -> h[key]?.b(value) } }
    fun l(atom: en7?) {
        val show=c()
        val showDelay=atom?.c?.get("show_delay") ?: 0.0
        val minShow=atom?.c?.get("min_show") ?: 0.0
        loadingJob?.cancel(); loadingJob=null
        if(show) {
            if(m.value) return
            if(showDelay>0) loadingJob=scope.launch { delay((showDelay*1000).toLong()); m.value=true; shownAt=System.nanoTime() }
            else { m.value=true; shownAt=System.nanoTime() }
        } else if(m.value) {
            val remaining=minShow-(shownAt?.let { (System.nanoTime()-it)/1e9 } ?: minShow)
            if(remaining<=0) m.value=false
            else loadingJob=scope.launch { delay((remaining*1000).toLong()); m.value=false }
        }
    }
}
