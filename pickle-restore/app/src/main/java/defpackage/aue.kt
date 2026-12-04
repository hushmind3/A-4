package defpackage

import kotlinx.serialization.json.*

// App component descriptor parser and curve base. SDK UTF-8 branches excluded.
abstract class aue {
    companion object {
        @JvmStatic fun c(value: JsonElement): a03? {
            val obj=value as? JsonObject ?: return null
            val tree=obj["tree"] ?: return null
            val props=LinkedHashMap<String,zz2>()
            (obj["props"] as? JsonObject)?.forEach { (name,raw) ->
                val prop=raw as? JsonObject ?: return@forEach
                val type=prop["type"]?.let(r5f::g) ?: return@forEach
                props[name]=zz2(type,prop["default"],prop.containsKey("default"))
            }
            val derived=LinkedHashMap<String,String>()
            (obj["derived"] as? JsonObject)?.forEach { (name,raw) -> r5f.g(raw)?.let { derived[name]=it } }
            return a03(props,derived,tree)
        }
    }
}
