package defpackage

/** App alternatives merged by R8 with SDK static helper classes.
 * ex2/fx2/uv2/vv2/wv2/xv2/yv2 Smali constructors call Object.<init> and only
 * assign their captured value. SDK profile/transcoder/encoding helpers are
 * not part of these app variant bases and remain in src/sources.
 */
abstract class zre
abstract class tre
abstract class vre

class ex2(@JvmField val b: String?) : zre() {
    override fun equals(other: Any?): Boolean = this === other || (other is ex2 && b!!.equals(other.b))
    override fun hashCode(): Int = b!!.hashCode()
    override fun toString(): String = "ButtonStyle(name=$b)"
}

class fx2(@JvmField val b: en7?) : zre() {
    override fun equals(other: Any?): Boolean = this === other || (other is fx2 && b!!.equals(other.b))
    override fun hashCode(): Int = b!!.hashCode()
    override fun toString(): String = "MotionAtom(atom=$b)"
}

class uv2(@JvmField val c: hob?) : tre() {
    override fun equals(other: Any?): Boolean = this === other || (other is uv2 && c!!.equals(other.c))
    override fun hashCode(): Int = c!!.hashCode()
    override fun toString(): String = "Color(color=$c)"
}

class vv2(@JvmField val c: qw2?) : tre() {
    override fun equals(other: Any?): Boolean = this === other || (other is vv2 && c!!.equals(other.c))
    override fun hashCode(): Int = c!!.hashCode()
    override fun toString(): String = "Expression(expression=$c)"
}

class wv2(@JvmField val h: hob?) : vre() {
    override fun equals(other: Any?): Boolean = this === other || (other is wv2 && h!!.equals(other.h))
    override fun hashCode(): Int = h!!.hashCode()
    override fun toString(): String = "Color(color=$h)"
}

class xv2(@JvmField val h: qw2?) : vre() {
    override fun equals(other: Any?): Boolean = this === other || (other is xv2 && h!!.equals(other.h))
    override fun hashCode(): Int = h!!.hashCode()
    override fun toString(): String = "Expression(expression=$h)"
}

class yv2(@JvmField val h: tw2?) : vre() {
    override fun equals(other: Any?): Boolean = this === other || (other is yv2 && h!!.equals(other.h))
    override fun hashCode(): Int = h!!.hashCode()
    override fun toString(): String = "Gradient(gradient=$h)"
}
