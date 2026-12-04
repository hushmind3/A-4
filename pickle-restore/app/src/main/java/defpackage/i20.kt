package defpackage

// Original: src/sources/defpackage/i20.java — account request kinds.
enum class i20(@JvmField val a: String, @JvmField val b: Boolean) {
    c("phone_code", false),
    d("issue", true),
    e("refresh", true),
    f("revoke", false)
}
