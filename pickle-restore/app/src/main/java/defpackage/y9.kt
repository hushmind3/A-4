package defpackage

/**
 * Original src/sources/defpackage/y9.java is an R8-merged suspend lambda
 * dispatcher. The active tree creates only case 8 (contact-group move from
 * fz9); the other cases are not instantiated here.
 */
class y9(
    @JvmField val c: Any?,
    @JvmField val d: Any?,
    @JvmField val e: Any?,
    @Suppress("UNUSED_PARAMETER") completion: lc3<*>?,
    @JvmField val a: Int,
) : Function1<Any?, Any?> {
    override fun invoke(obj: Any?): Any? {
        val state = c as aia
        val groupId = d as String
        val allowed = e as String
        return state.a.S.I(
            obj as lc3<*>,
            "PATCH",
            "api/contact-groups/$groupId",
            mapOf("move" to u96(allowed)),
        )
    }
}
