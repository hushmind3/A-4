package defpackage

/**
 * APK original: src/sources/defpackage/bz0.java.
 * All 3 constructors and all 6 dispatch branches transcribed.
 * Original Kotlin-generated callback switch IDs are preserved.
 */
class bz0 private constructor(
    @JvmField val a: Int,
    @JvmField val b: Boolean,
    @JvmField val c: Any?,
    @JvmField val d: Any?
) : b75 {
    constructor(controller: tz0, actor: ay5, enabled: Boolean) :
        this(0, enabled, controller, actor)

    // The fourth parameter is unused by the original constructor.
    constructor(controller: c53, enabled: Boolean, unused: String?, target: String?) :
        this(3, enabled, controller, target)

    constructor(enabled: Boolean, owner: Any?, value: Any?, kind: Int) :
        this(kind, enabled, owner, value)

    override fun invoke(): Any? {
        val value = d
        val owner = c
        val enabled = b
        when (a) {
            0 -> {
                val controller = owner as tz0
                controller.d = value as ay5
                controller.h = enabled
            }
            1 -> {
                val controller = owner as dy5
                @Suppress("UNCHECKED_CAST")
                val listener = value as kotlin.Function1<Boolean, *>
                if (!enabled) {
                    controller.c.I()?.k(false)
                    listener.invoke(false)
                }
            }
            2 -> {
                val controller = owner as dy5
                val view = value as ti2
                if (!enabled) {
                    controller.k.a(false)
                    view.n(null)
                    view.r(null)
                    view.j(null)
                    view.u(null)
                    (view.e.h as b75).invoke()
                }
            }
            3 -> {
                val target = value as String
                val host = (owner as c53).u.a
                val controller = host.a
                if (!g53.h(controller)) {
                    host.l(target)
                    val navigation = host.b.o0
                    navigation.Q()
                    wz9.K(navigation, dx9.b, null, null, 14)
                    host.a()
                    if (enabled) g53.p(controller)
                }
            }
            4 -> {
                @Suppress("UNCHECKED_CAST")
                val set = owner as MutableSet<String>
                val name = value as String
                if (enabled) set.add(name)
            }
            else -> {
                val item = value as pe9
                if (enabled && owner != null) item.a = owner
            }
        }
        return Unit
    }
}
