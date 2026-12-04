package defpackage

/** Original stream close outcomes, transcribed from m24.java. */
enum class m24(@JvmField val a: String) {
    COMPLETED("completed"),
    CANCELLED("cancelled"),
    FAILED("failed")
}
