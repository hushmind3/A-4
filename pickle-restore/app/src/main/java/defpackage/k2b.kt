package defpackage

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive

// Original k2b.java: nullable values are encoded as JsonNull by f86.c.
class k2b(@JvmField val a: String?,@JvmField val b: String?,@JvmField val c: String?) {
    fun a(): Map<String,JsonElement> = linkedMapOf(
        "outcome" to (a?.let(::JsonPrimitive) ?: JsonNull),
        "code" to (b?.let(::JsonPrimitive) ?: JsonNull),
        "plan" to (c?.let(::JsonPrimitive) ?: JsonNull))
    override fun equals(other: Any?)=this===other ||
        (other is k2b && a!!.equals(other.a) && b!!.equals(other.b) && c!!.equals(other.c))
    override fun hashCode(): Int=(a!!.hashCode()*31+b!!.hashCode())*31+c!!.hashCode()
    override fun toString()="PurchaseResult(outcome=$a, code=$b, plan=$c)"
}
