CREATE TABLE tickets (
                         id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         customer_email VARCHAR(255) NOT NULL,
                         subject VARCHAR(200) NOT NULL,
                         body TEXT NOT NULL,
                         category VARCHAR(20),
                         priority VARCHAR(20),
                         status VARCHAR(20) NOT NULL,
                         version BIGINT NOT NULL,
                         created_at TIMESTAMPTZ NOT NULL
);
CREATE INDEX idx_tickets_status_created ON tickets (status, created_at);

CREATE TABLE draft_replies (
                               id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                               ticket_id BIGINT NOT NULL UNIQUE REFERENCES tickets (id),
                               ai_text TEXT,
                               final_text TEXT,
                               sources TEXT NOT NULL,
                               approved_at TIMESTAMPTZ,
                               created_at TIMESTAMPTZ NOT NULL
);