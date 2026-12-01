-- Standalone mobile notification registration. Existing account schema
-- (accounts, app_sessions with inference capability) is a prerequisite.
CREATE TABLE IF NOT EXISTS assistant_push (
 token TEXT PRIMARY KEY,account_id TEXT NOT NULL REFERENCES accounts(id),
 app_session_id TEXT NOT NULL REFERENCES app_sessions(id),created_at INTEGER NOT NULL
);
CREATE INDEX IF NOT EXISTS assistant_push_account ON assistant_push(account_id);
