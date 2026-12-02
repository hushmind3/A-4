-- OAuth credentials are AES-GCM sealed by the Worker; metadata only is public.
CREATE TABLE IF NOT EXISTS service_connections (
 account_id TEXT NOT NULL REFERENCES accounts(id),service TEXT NOT NULL,
 subject TEXT NOT NULL,display_name TEXT NOT NULL,scopes TEXT NOT NULL,
 credential_enc TEXT NOT NULL,has_refresh INTEGER NOT NULL,expires_at INTEGER NOT NULL,
 state TEXT NOT NULL,updated_at INTEGER NOT NULL,PRIMARY KEY(account_id,service)
);
CREATE TABLE IF NOT EXISTS service_connection_requests (
 id TEXT PRIMARY KEY,account_id TEXT NOT NULL REFERENCES accounts(id),
 app_session_id TEXT NOT NULL REFERENCES app_sessions(id),service TEXT NOT NULL,
 state TEXT NOT NULL,expires_at INTEGER NOT NULL,created_at INTEGER NOT NULL
);
CREATE INDEX IF NOT EXISTS service_requests_owner ON service_connection_requests(account_id,expires_at);
