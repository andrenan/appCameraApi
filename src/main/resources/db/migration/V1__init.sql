CREATE TABLE IF NOT EXISTS token_tag (
    id              UUID PRIMARY KEY,
    token           VARCHAR(64) NOT NULL,
    created_at_utc  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_by      VARCHAR(120),
    requester_ip    INET,
    user_agent      TEXT
);
CREATE UNIQUE INDEX IF NOT EXISTS ux_token_tag_token ON token_tag(token);
CREATE INDEX IF NOT EXISTS ix_token_tag_created_at ON token_tag(created_at_utc);