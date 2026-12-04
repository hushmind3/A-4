package defpackage

/** Original fq1.java, the five-field activity display state. */
data class fq1(
    @JvmField val a: Boolean,
    @JvmField val b: Boolean,
    @JvmField val c: eq1?,
    @JvmField val d: Boolean,
    @JvmField val e: Boolean
) {
    companion object {
        @JvmStatic fun a(
            previous: fq1, shown: Boolean, arriving: Boolean, activity: eq1?,
            mine: Boolean, toolUsed: Boolean, mask: Int
        ) = fq1(
            if (mask and 1 != 0) previous.a else shown,
            if (mask and 2 != 0) previous.b else arriving,
            if (mask and 4 != 0) previous.c else activity,
            if (mask and 8 != 0) previous.d else mine,
            if (mask and 16 != 0) previous.e else toolUsed
        )
    }

    /** Original fq1.b(): serialized activity kind. */
    fun b(): String {
        if (!a || c == null) return ""
        return when (c) {
            bq1.a -> "thinking"
            dq1.a -> "typing"
            is cq1 -> "tool"
            is aq1 -> "retrying"
            else -> throw NoWhenBranchMatchedException()
        }
    }

    /** Original fq1.c(): only tool and retry carry visible labels. */
    fun c(): String = if (!a) "" else when (val activity = c) {
        is cq1 -> activity.a
        is aq1 -> activity.a
        else -> ""
    }

    override fun toString(): String =
        "Display(shown=$a, arriving=$b, activity=$c, mine=$d, toolUsed=$e)"
}

/** Original gq1.java: actual activity, presentation and ownership input state. */
data class gq1(@JvmField val a: Boolean, @JvmField val b: eq1?, @JvmField val c: Boolean) {
    override fun toString(): String = "Input(presented=$a, activity=$b, mine=$c)"
}

/** Original hq1.java: delay before appearing and minimum display hold. */
data class hq1(@JvmField val a: Double, @JvmField val b: Double) {
    override fun toString() = "Timing(appearDelay=$a, minHold=$b)"
}

/** Original ky1/gy1/hy1/iy1/jy1: message delivery projection variants. */
interface ky1

class gy1 : ky1 {
    companion object { @JvmField val a = gy1() }
    override fun equals(other: Any?) = this === other || other is gy1
    override fun hashCode() = 1066916354
    override fun toString() = "Delivered"
}

class hy1 : ky1 {
    companion object { @JvmField val a = hy1() }
    override fun equals(other: Any?) = this === other || other is hy1
    override fun hashCode() = -836653897
    override fun toString() = "InFlight"
}

class iy1 : ky1 {
    companion object { @JvmField val a = iy1() }
    override fun equals(other: Any?) = this === other || other is iy1
    override fun hashCode() = 945258675
    override fun toString() = "NotDelivered"
}

data class jy1(@JvmField val a: Double?) : ky1 {
    override fun toString() = "Seen(at=$a)"
}
