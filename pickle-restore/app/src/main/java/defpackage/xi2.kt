package defpackage

// Direct transcription of src/sources/defpackage/xi2.java.
class xi2(layout: yw2) {
    @JvmField val a: String
    @JvmField val b: String
    @JvmField val c: String
    @JvmField val d: qv2?
    @JvmField val e: qv2?
    @JvmField val f: sy2?
    @JvmField val g: qv2?
    @JvmField val h: qv2
    @JvmField val i: sy2?
    @JvmField val j: yw2?

    init {
        val values = layout.b
        a = values.getValue("activity_kind_local").i()!!
        b = values.getValue("activity_label_local").i()!!
        c = values.getValue("calendar_local").i()!!
        d = values["composer_disabled"]?.d()
        e = values["composer_hidden"]?.d()
        f = values["observer_text"]?.j()
        g = values["search_active"]?.d()
        h = values.getValue("search_focus").d()!!
        i = values["search_query"]?.j()
        j = values["tail"]?.g()
    }
}
