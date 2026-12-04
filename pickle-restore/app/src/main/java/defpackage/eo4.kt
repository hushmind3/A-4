package defpackage
import kotlinx.serialization.json.*
import java.util.concurrent.ConcurrentHashMap

class eo4(@JvmField val a: js0,@JvmField val b: Map<String,JsonElement>,@JvmField val c: Boolean): or4 {
    constructor(a: js0,b: Map<String,JsonElement>?,mask: Int): this(a,if(mask and 2!=0) emptyMap() else requireNotNull(b),false)
    override fun a(path: ArrayList<wf8>): JsonElement {
        val name=(path.firstOrNull() as? sf8)?.a
        val local=name?.let { b[it] }
        return if(local!=null) pr4.c(path,local,1) else a.g(path,!c)
    }
    fun b(expression: qw2)=pr4.e(pr4.b(expression,this))
    fun c(expression: qw2)=r5f.e(pr4.b(expression,this))
    fun d(expression: qw2)=pr4.d(pr4.b(expression,this))
    fun e(name: String,item: JsonElement,index: Int,count: Int): eo4 {
        val keys=d.computeIfAbsent(name) { do4(it) }
        val locals=HashMap(b)
        locals[name]=item
        locals[keys.a]=JsonPrimitive(index.toDouble())
        locals[keys.b]=if(index==0) e else f
        locals[keys.c]=if(index==count-1) e else f
        return eo4(a,locals,c)
    }
    override fun equals(other: Any?): Boolean=other is eo4 && a===other.a && c==other.c &&
        b.size==other.b.size && b.all { (key,value) -> other.b[key]?.let { r5f.h(value,it) } == true }
    override fun hashCode()=System.identityHashCode(a)*31+b.keys.hashCode()
    companion object {
        @JvmField val d=ConcurrentHashMap<String,do4>()
        @JvmField val e=JsonPrimitive(true)
        @JvmField val f=JsonPrimitive(false)
    }
}
