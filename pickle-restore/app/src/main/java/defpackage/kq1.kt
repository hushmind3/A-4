package defpackage
// Source: src/sources/defpackage/kq1.java
class kq1(@JvmField val a: String,@JvmField val b: String,@JvmField val c: String?,
    @JvmField val d: List<*>?,@JvmField val e: String?,@JvmField val f: String?,@JvmField val g: String?) {
    constructor(requestId: String,action: String,item: String?,flags: Int):this(
        requestId,action,null,null,null,if(flags and 32!=0) null else "payment_card",
        if(flags and 64!=0) null else item)
    override fun equals(other: Any?)=this===other || (other is kq1 && a==other.a && b==other.b &&
        c==other.c && d==other.d && e==other.e && f==other.f && g==other.g)
    override fun hashCode(): Int {
        var result=a.hashCode()
        result=31*result+b.hashCode()
        result=31*result+(c?.hashCode()?:0)
        result=31*result+(d?.hashCode()?:0)
        result=31*result+(e?.hashCode()?:0)
        result=31*result+(f?.hashCode()?:0)
        return 31*result+(g?.hashCode()?:0)
    }
    override fun toString()="ChatAgentRequestAnswer(requestId=$a, action=$b, optionId=$c, optionIds=$d, value=$e, itemDataset=$f, itemName=$g)"
}
