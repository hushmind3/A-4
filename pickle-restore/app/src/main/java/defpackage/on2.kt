package defpackage

/** Original on2.java: sync trigger source (10 wire-stable values). */
enum class on2(@JvmField val a: String) {
    ATTACH("attach"), LIVE("live"), HINT("hint"),
    PROVISIONAL("provisional"), RETRY("retry"),
    FOREGROUND("foreground"), PUSH("push"), STREAM("stream"),
    ROOM_ENTERED("roomEntered"), ROOM_LEFT("roomLeft")
}
