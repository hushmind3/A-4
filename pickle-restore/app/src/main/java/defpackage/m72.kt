package defpackage

import com.pickle.client.mirror.ChatMirrorStoreError

/**
 * Chat mirror schema and ordered migration executor.
 * The 15 SQL statements below were copied exactly from the Java string
 * constants; no column defaults, trigger expressions, or schema version changed.
 * Source: src/sources/defpackage/m72.java.
 */
abstract class m72 {
    companion object {
        // hl1.invoke case 28: four original SQL migration versions, lazily constructed.
        @JvmField val a: Lazy<List<l72>> = lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
            ChatMirrorMigrations.create(c)
        }
        @JvmField val b: Regex = Regex("^Error code: (\\d+)")
        @JvmField val c: List<String> = listOf(
            "CREATE TABLE rooms (\n    room_id TEXT PRIMARY KEY NOT NULL,\n    kind TEXT NOT NULL DEFAULT 'character',\n    title TEXT NOT NULL DEFAULT '',\n    peer TEXT,\n    member_count INTEGER NOT NULL DEFAULT 0,\n    last_seq INTEGER NOT NULL DEFAULT 0,\n    role TEXT NOT NULL DEFAULT 'member',\n    last_event_at REAL,\n    listed INTEGER NOT NULL DEFAULT 0,\n    log_epoch TEXT,\n    projection_version INTEGER,\n    cursor_seq INTEGER NOT NULL DEFAULT 0,\n    backfill_seq INTEGER,\n    backfill_done INTEGER NOT NULL DEFAULT 0,\n    read_seq INTEGER NOT NULL DEFAULT 0,\n    read_acked_seq INTEGER NOT NULL DEFAULT 0,\n    observer INTEGER NOT NULL DEFAULT 0,\n    draft_text TEXT NOT NULL DEFAULT '',\n    draft_reply TEXT,\n    unread INTEGER NOT NULL DEFAULT 0,\n    muted INTEGER NOT NULL DEFAULT 0,\n    pinned_at REAL,\n    peer_read_seq INTEGER NOT NULL DEFAULT 0,\n    peer_read_at REAL,\n    request_id TEXT NOT NULL DEFAULT '',\n    request_role TEXT NOT NULL DEFAULT '',\n    peer_joined_at REAL,\n    hidden_seq INTEGER NOT NULL DEFAULT 0,\n    extra_conversation_unread INTEGER NOT NULL DEFAULT 0\n)",
            "CREATE TABLE messages (\n    local_order INTEGER PRIMARY KEY AUTOINCREMENT,\n    room_id TEXT NOT NULL,\n    id TEXT NOT NULL,\n    seq INTEGER,\n    origin TEXT NOT NULL,\n    send_state TEXT,\n    kind TEXT NOT NULL,\n    channel TEXT,\n    text TEXT NOT NULL DEFAULT '',\n    at REAL NOT NULL,\n    parts TEXT,\n    reply_to TEXT,\n    attachments TEXT,\n    files TEXT,\n    duration_s REAL,\n    request TEXT,\n    path TEXT,\n    title TEXT,\n    inline_images TEXT,\n    image_meta TEXT,\n    mine INTEGER,\n    sender TEXT,\n    system TEXT,\n    send_error TEXT,\n    pages TEXT,\n    file_meta TEXT,\n    post_card TEXT,\n    input_context TEXT,\n    app_references TEXT,\n    inline_files TEXT,\n    inline_pages TEXT,\n    app_reference_cards TEXT,\n    video_meta TEXT,\n    outbox TEXT,\n    UNIQUE (room_id, id)\n)",
            "CREATE INDEX messages_by_seq ON messages (room_id, seq)",
            "CREATE VIRTUAL TABLE messages_fts USING fts5(\n    text, content='messages', content_rowid='local_order', tokenize='trigram'\n)",
            "CREATE TRIGGER messages_fts_after_insert AFTER INSERT ON messages BEGIN\n    INSERT INTO messages_fts (rowid, text) VALUES (new.local_order, new.text);\nEND",
            "CREATE TRIGGER messages_fts_after_delete AFTER DELETE ON messages BEGIN\n    INSERT INTO messages_fts (messages_fts, rowid, text)\n        VALUES ('delete', old.local_order, old.text);\nEND",
            "CREATE TRIGGER messages_fts_after_update AFTER UPDATE OF text ON messages BEGIN\n    INSERT INTO messages_fts (messages_fts, rowid, text)\n        VALUES ('delete', old.local_order, old.text);\n    INSERT INTO messages_fts (rowid, text) VALUES (new.local_order, new.text);\nEND",
            "CREATE TABLE reactions (\n    room_id TEXT NOT NULL,\n    target_id TEXT NOT NULL,\n    part INTEGER NOT NULL,\n    actor TEXT NOT NULL,\n    emoji TEXT NOT NULL,\n    at REAL NOT NULL,\n    seq INTEGER NOT NULL,\n    PRIMARY KEY (room_id, target_id, part, actor)\n)",
            "CREATE TABLE reaction_overlay (\n    room_id TEXT NOT NULL,\n    target_id TEXT NOT NULL,\n    part INTEGER NOT NULL,\n    actor TEXT NOT NULL,\n    emoji TEXT NOT NULL,\n    at REAL NOT NULL,\n    local_stamp INTEGER NOT NULL,\n    created_at REAL NOT NULL,\n    PRIMARY KEY (room_id, target_id, part, actor)\n)",
            "CREATE TABLE card_states (\n    room_id TEXT NOT NULL,\n    id TEXT NOT NULL,\n    state TEXT NOT NULL,\n    option_id TEXT,\n    screenshot TEXT,\n    seq INTEGER NOT NULL,\n    option_ids TEXT,\n    PRIMARY KEY (room_id, id)\n)",
            "CREATE TABLE card_answer_overlay (\n    room_id TEXT NOT NULL,\n    id TEXT NOT NULL,\n    state TEXT NOT NULL,\n    option_id TEXT,\n    created_at REAL NOT NULL,\n    option_ids TEXT,\n    PRIMARY KEY (room_id, id)\n)",
            "CREATE TABLE social_users (\n    list TEXT NOT NULL,\n    position INTEGER NOT NULL,\n    user_id TEXT NOT NULL,\n    handle TEXT NOT NULL DEFAULT '',\n    display_name TEXT NOT NULL DEFAULT '',\n    avatar_url TEXT NOT NULL DEFAULT '',\n    requested_at REAL,\n    character_avatar_url TEXT NOT NULL DEFAULT '',\n    character_name TEXT NOT NULL DEFAULT '',\n    since_at REAL,\n    character_level INTEGER NOT NULL DEFAULT 0,\n    relation_label TEXT NOT NULL DEFAULT '',\n    speech_style TEXT NOT NULL DEFAULT '',\n    PRIMARY KEY (list, user_id)\n)",
            "CREATE TABLE profiles (\n    user_id TEXT PRIMARY KEY NOT NULL,\n    handle TEXT NOT NULL DEFAULT '',\n    display_name TEXT NOT NULL DEFAULT '',\n    avatar_url TEXT NOT NULL DEFAULT '',\n    character_avatar_url TEXT NOT NULL DEFAULT '',\n    character_name TEXT NOT NULL DEFAULT '',\n    seen_at REAL NOT NULL\n)",
            "CREATE TABLE pushed_messages (\n    room_id TEXT NOT NULL,\n    seq INTEGER NOT NULL,\n    bubbles INTEGER NOT NULL,\n    PRIMARY KEY (room_id, seq)\n)",
            "CREATE TABLE hidden_parts (\n    room_id TEXT NOT NULL,\n    message_id TEXT NOT NULL,\n    part INTEGER NOT NULL,\n    PRIMARY KEY (room_id, message_id, part)\n)"
        )

        @JvmStatic fun a(db: bo9) {
            val cursor = db.t0("PRAGMA user_version")
            val version: Int
            var thrown: Throwable? = null
            try {
                version = if (cursor.p0()) cursor.getLong(0).toInt() else 0
            } catch (error: Throwable) {
                thrown = error
                throw error
            } finally {
                MirrorSqlExecutor.closeFinally(cursor, thrown)
            }

            val migrations = a.value
            if (version > migrations.size) {
                throw ChatMirrorStoreError(r92.a)
            }
            if (version == migrations.size) return

            MirrorSqlExecutor.execute(db, "BEGIN IMMEDIATE")
            try {
                for (migration in migrations.drop(version)) {
                    for (statement in migration.b) {
                        MirrorSqlExecutor.execute(db, statement)
                    }
                }
                MirrorSqlExecutor.execute(db, "PRAGMA user_version = " + migrations.size)
                MirrorSqlExecutor.execute(db, "COMMIT")
            } catch (failure: Throwable) {
                MirrorSqlExecutor.execute(db, "ROLLBACK")
                throw failure
            }
        }
    }
}
