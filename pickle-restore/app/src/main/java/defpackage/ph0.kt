package defpackage

/** Original ph0(yw2): app interaction/accessibility property capture.
 * The unrelated transport-builder and constraint-solver SDK roles are not ported.
 */
class ph0(node: yw2) {
    @JvmField var a: Any? = node.b["accessibility_hidden"]?.d()
    @JvmField var b: Any? = node.b["accessibility_label"]?.j()
    @JvmField var c: Any? = node.b["accessibility_selected"]?.d()
    @JvmField var d: Any? = node.b["accessibility_value"]?.j()
    @JvmField var e: Any? = node.b["confirm_cancel_label"]?.j()
    @JvmField var f: Any? = node.b["confirm_destructive"]?.b()
    @JvmField var g: Any? = node.b["confirm_label"]?.j()
    @JvmField var h: Any? = node.b["confirm_message"]?.j()
    @JvmField var i: Any? = node.b["confirm_title"]?.j()
    @JvmField var j: Any? = node.b["disabled"]?.d()
    @JvmField var k: Any? = node.b["haptic"]?.i()?.let { id -> x21.entries.firstOrNull { it.a == id } }
    @JvmField var l: Any? = (node.b["press"] as? by2)?.a
}
