package defpackage

/**
 * Original src/sources/defpackage/ja0.java: wire (server) attachment kind,
 * carrying the lowercase string written by the upload outbox.
 */
enum class ja0(@JvmField val a: String) {
    IMAGE("image"),
    VIDEO("video"),
    FILE("file"),
}
