package com.dominion.mobile.data.remote

data class VoicePreset(val id:String,val name:String,val name_en:String,val description:String)
data class VoicePresetCatalog(val revision:String,val default_id:String,val voices:List<VoicePreset>) {
    fun checked():VoicePresetCatalog=apply{
        require(revision.length in 1..80&&voices.size in 1..24&&voices.map{it.id}.distinct().size==voices.size)
        require(voices.any{it.id==default_id})
        voices.forEach{
            require(it.id.matches(Regex("[a-z][a-z0-9-]{0,63}"))&&it.name.length in 1..80&&
                it.name_en.length in 1..80&&it.description.length<=200)
        }
    }
}
