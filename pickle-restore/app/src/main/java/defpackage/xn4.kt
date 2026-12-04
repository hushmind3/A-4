package defpackage

enum class xn4(@JvmField val a: String) {
    LAUNCH("launch"),
    FOREGROUND("foreground"),
    AGENT_LOST("agent_lost"),
    ROOM_DISCONNECTED("room_disconnected"),
    TRANSPORT_DEAD("transport_dead"),
    USER_RETRY("user_retry"),
    WORLD_READY("world_ready"),
    ROOM_DEMAND("room_demand")
}
