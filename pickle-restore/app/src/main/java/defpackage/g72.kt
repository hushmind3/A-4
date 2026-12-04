package defpackage

enum class g72(@JvmField val a:String) { SEND("send"), LIVE("live"), SYNC("sync");
    companion object { @JvmField val g=values().asList() }
}
