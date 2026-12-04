package defpackage

/**
 * Original source: src/sources/defpackage/hl1.java, invoke() case 28.
 * Initial 15 schema statements are preserved as m72.c, supplied by the caller.
 * The exact four migration boundaries and SQL order are essential for existing
 * ChatMirrorStore user_version and FTS5 data compatibility.
 */
internal object ChatMirrorMigrations {
    fun create(initialSql: List<String>): List<l72> = listOf(
        l72("v1", initialSql),
        l72("v2", listOf(
            "ALTER TABLE messages ADD COLUMN send_after_seq INTEGER NOT NULL DEFAULT 0",
            "UPDATE messages SET send_after_seq = COALESCE((\n" +
                "    SELECT max(confirmed.seq) FROM messages AS confirmed\n" +
                "    WHERE confirmed.room_id = messages.room_id AND confirmed.at <= messages.at\n" +
                "), 0)\nWHERE origin = 'send' AND seq IS NULL",
            "UPDATE messages SET send_state = 'failed', send_error = 'retry_required'\n" +
                "WHERE origin = 'send' AND seq IS NULL AND send_state IN ('pending', 'sent')"
        )),
        l72("v3", listOf("ALTER TABLE messages ADD COLUMN notice TEXT")),
        l72("v4", listOf("ALTER TABLE messages ADD COLUMN disclosure TEXT"))
    )
}
