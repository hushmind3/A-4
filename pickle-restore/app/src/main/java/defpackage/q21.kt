package defpackage

/** Original src/sources/defpackage/q21.java, tap dispatch helper c(). */
object q21 {
    @JvmStatic
    fun c(node: yw2, expressions: eo4, controller: hz5, callback: Function1<Any?, Any?>) {
        val tap = (node.i["tap"] as List<*>?) ?: emptyList<Any?>()
        val button = if (node.a == "button") ph0(node) else null
        val label = button?.let { (it.i as? sy2)?.a(expressions) }?.takeIf { it.isNotEmpty() }
        if (button == null || label == null) {
            controller.b.f(tap, expressions)
            return
        }
        val message = (button.h as? sy2)?.a(expressions)?.takeIf { it.isNotEmpty() }
        val title = (button.g as? sy2)?.a(expressions) ?: ""
        val cancelLabel = (button.e as? sy2)?.a(expressions)?.takeIf { it.isNotEmpty() }
        callback.invoke(
            ceb(
                label,
                message,
                title,
                cancelLabel,
                button.f == true,
                tap,
                expressions,
            )
        )
    }
}
