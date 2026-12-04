package defpackage

/** Original zy1.java: the chat feed part marker. */
interface zy1

/** Original xy1.java: a text block with the exact part index and source. */
data class xy1(@JvmField val a: Int, @JvmField val b: String, @JvmField val c: List<*>) : zy1 {
    override fun toString() = "Text(part=$a, source=$b, blocks=$c)"
}

/** Original ty1.java singleton part variant. */
class ty1 : zy1 {
    companion object { @JvmField val a = ty1() }
    override fun equals(other: Any?) = this === other || other is ty1
    override fun hashCode() = -1592099456
    override fun toString() = "Card"
}

/** Original ry1.java singleton part variant. */
class ry1 : zy1 {
    companion object { @JvmField val a = ry1() }
    override fun equals(other: Any?) = this === other || other is ry1
    override fun hashCode() = -966448320
    override fun toString() = "Attachments"
}

/** Original sy1.java singleton part variant. */
class sy1 : zy1 {
    companion object { @JvmField val a = sy1() }
    override fun equals(other: Any?) = this === other || other is sy1
    override fun hashCode() = -1592099634
    override fun toString() = "Call"
}

/** Original vy1.java singleton part variant. */
class vy1 : zy1 {
    companion object { @JvmField val a = vy1() }
    override fun equals(other: Any?) = this === other || other is vy1
    override fun hashCode() = -244861131
    override fun toString() = "Subagent"
}

/** Original wy1.java singleton part variant. */
class wy1 : zy1 {
    companion object { @JvmField val a = wy1() }
    override fun equals(other: Any?) = this === other || other is wy1
    override fun hashCode() = -518940513
    override fun toString() = "System"
}

/** Original yy1.java singleton part variant. */
class yy1 : zy1 {
    companion object { @JvmField val a = yy1() }
    override fun equals(other: Any?) = this === other || other is yy1
    override fun hashCode() = -1591546309
    override fun toString() = "User"
}

