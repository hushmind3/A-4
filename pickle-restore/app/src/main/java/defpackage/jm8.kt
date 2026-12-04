package defpackage
// Source: src/sources/defpackage/jm8.java
class jm8(@JvmField val a: String,@JvmField val b: String,@JvmField val c: String) {
    override fun equals(other: Any?)=this===other || (other is jm8 && a==other.a && b==other.b && c==other.c)
    override fun hashCode(): Int=(a.hashCode()*31+b.hashCode())*31+c.hashCode()
    override fun toString()="PurchaseResult(outcome=$a, code=$b, plan=$c)"
}
