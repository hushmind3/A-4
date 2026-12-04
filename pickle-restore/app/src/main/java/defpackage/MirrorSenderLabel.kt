package defpackage

/** Original poe.c(qd2) rule separated from unrelated Android UI utilities. */
object MirrorSenderLabel {
    @JvmStatic fun display(handle: String?, displayName: String?, fallback: String?): String? {
        if (handle == null && displayName == null) return fallback
        if (!displayName.isNullOrEmpty()) return displayName
        return if (!handle.isNullOrEmpty()) "@$handle" else fallback
    }
}
