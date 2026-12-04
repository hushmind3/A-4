package defpackage
// Source: src/sources/defpackage/h7a.java
class h7a(@JvmField val a: String,@JvmField val b: Int,@JvmField val c: String,@JvmField val d: String) {
    override fun equals(other: Any?)=this===other || (other is h7a && a==other.a && b==other.b && c==other.c && d==other.d)
    override fun hashCode(): Int=((a.hashCode()*31+b)*31+c.hashCode())*31+d.hashCode()
    override fun toString()="Statement(release=$a, version=$b, sha256=$c, gitCommit=$d)"
}
