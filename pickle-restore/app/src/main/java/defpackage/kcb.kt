package defpackage

// Original kcb.java: system action result and R8 2/8 default mask.
class kcb(@JvmField val a: String,@JvmField val b: String?,@JvmField val c: String?,
    @JvmField val d: Map<*, *>?) {
    constructor(status: String,error: String?,data: Map<*, *>?,mask: Int):this(
        status,if(mask and 2!=0) null else error,null,if(mask and 8!=0) null else data)
    fun a(): Boolean=a=="ok"
    override fun equals(other: Any?)=this===other ||
        (other is kcb && a==other.a && b==other.b && c==other.c && d==other.d)
    override fun hashCode(): Int=((a.hashCode()*31+(b?.hashCode()?:0))*31+(c?.hashCode()?:0))*31+(d?.hashCode()?:0)
    override fun toString()="SystemActionResult(status=$a, error=$b, message=$c, data=$d)"
}
