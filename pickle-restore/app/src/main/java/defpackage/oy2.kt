package defpackage
class oy2(@JvmField val a: ny2,@JvmField val b: qw2?) {
    override fun equals(other: Any?)=this===other || (other is oy2 && a==other.a && b==other.b)
    override fun hashCode()=a.hashCode()*31+(b?.hashCode()?:0)
    override fun toString()="CompiledScreenLookup(request=$a, when=$b)"
}
