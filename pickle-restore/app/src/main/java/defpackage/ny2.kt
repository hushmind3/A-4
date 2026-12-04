package defpackage

import kotlin.time.Duration

// sb4 is the Kotlin Duration value-class representation; source-level ABI is adapted.
class ny2(@JvmField val a: String, @JvmField val b: Map<*, *>, val c: Duration?, @JvmField val d: Boolean) {
    override fun equals(other: Any?) = this === other || (other is ny2 && a == other.a && b == other.b && c == other.c && d == other.d)
    override fun hashCode() = ((a.hashCode()*31+b.hashCode())*31+(c?.hashCode()?:0))*31+java.lang.Boolean.hashCode(d)
    override fun toString() = "CompiledScreenData(kind=$a, args=$b, debounce=$c, manualRefetch=$d)"
}
