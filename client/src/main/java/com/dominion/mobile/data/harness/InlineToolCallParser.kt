package com.dominion.mobile.data.harness

import com.google.gson.JsonObject
import com.google.gson.JsonParser

/*
 * Adapted from Kai, SimonSchubert/Kai, commit ca2fee593ae2736cd16c6adccae6ce69a24c0490,
 * InlineToolCallParser.kt. Apache-2.0; see licenses/Kai-Apache-2.0.txt.
 * Modified: Gson, single-call admission, strict complete blocks, string-only
 * argument schema (matching the mobile host), and reject ambiguous outputs.
 */
internal object InlineToolCallParser {
    private const val OPEN_TAG="<tool_call>"
    private const val CLOSE_TAG="</tool_call>"
    private val functionTagRegex=Regex("""<function=([\w.\-]+)>([\s\S]*?)</function>""")
    private val parameterTagRegex=Regex("""<parameter=([\w.\-]+)>([\s\S]*?)</parameter>""")

    fun parse(content:String):Pair<String,JsonObject>?{
        if(content.length>16000)return null
        val open=content.indexOf(OPEN_TAG)
        if(open<0)return null
        val close=content.indexOf(CLOSE_TAG,open+OPEN_TAG.length)
        if(close<0||content.indexOf(OPEN_TAG,open+OPEN_TAG.length)>=0||
            content.indexOf(CLOSE_TAG,close+CLOSE_TAG.length)>=0)return null
        val inner=content.substring(open+OPEN_TAG.length,close).trim()
        if(inner.startsWith("{"))return parseJsonFlavor(inner)
        val function=functionTagRegex.matchEntire(inner)?:return null
        val body=function.groupValues[2]
        val args=JsonObject()
        for(match in parameterTagRegex.findAll(body)){
            val key=match.groupValues[1]
            if(args.has(key))return null
            args.addProperty(key,match.groupValues[2].trim())
        }
        if(parameterTagRegex.replace(body,"").isNotBlank())return null
        return function.groupValues[1].replace('_','.') to args
    }

    private fun parseJsonFlavor(inner:String):Pair<String,JsonObject>?=runCatching{
        val obj=JsonParser.parseString(inner).asJsonObject
        require(obj.keySet() in listOf(setOf("name","arguments"),setOf("name","parameters"),setOf("tool","args")))
        val name=(obj.get("name")?:obj.get("tool")).asString
        val raw=obj.get("arguments")?:obj.get("parameters")?:obj.get("args")
        val args=if(raw.isJsonObject)raw.asJsonObject else JsonParser.parseString(raw.asString).asJsonObject
        require(name.matches(Regex("[A-Za-z0-9_.-]{1,64}")))
        name.replace('_','.') to args
    }.getOrNull()
}
