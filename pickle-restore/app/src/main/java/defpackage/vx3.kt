package defpackage

enum class vx3(@JvmField val a: String) {
    Root("root"), Sheet("sheet"), Card("card"), ChatCard("chat_card"), Embedded("embedded");
    companion object {
        @JvmField val c = Root
        @JvmField val d = Sheet
        @JvmField val e = Card
        @JvmField val f = ChatCard
        @JvmField val g = Embedded
        @JvmStatic fun fromWire(value: String): vx3? = values().firstOrNull { it.a == value }
    }
}
