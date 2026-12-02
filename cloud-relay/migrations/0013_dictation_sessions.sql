-- Bounded recognition grants and operational metadata only. No PCM/transcripts.
CREATE TABLE IF NOT EXISTS dictation_sessions (
 id TEXT PRIMARY KEY,account_id TEXT NOT NULL REFERENCES accounts(id),
 app_session_id TEXT NOT NULL REFERENCES app_sessions(id),token_hash TEXT NOT NULL,
 provider TEXT NOT NULL,transport TEXT NOT NULL,language TEXT NOT NULL,
 sample_rate INTEGER NOT NULL,max_seconds INTEGER NOT NULL,
 created_at INTEGER NOT NULL,expires_at INTEGER NOT NULL,
 state TEXT NOT NULL DEFAULT 'issued',lease_id TEXT,lease_until INTEGER NOT NULL DEFAULT 0,
 attempts INTEGER NOT NULL DEFAULT 0,uploaded_samples INTEGER NOT NULL DEFAULT 0,
 max_received_samples INTEGER NOT NULL DEFAULT 0,outcome TEXT,stream_seconds REAL
);
CREATE INDEX IF NOT EXISTS dictation_sessions_owner ON dictation_sessions(account_id,expires_at);
