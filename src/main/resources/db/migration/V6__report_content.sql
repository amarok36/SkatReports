CREATE TABLE IF NOT EXISTS report_content (
    id BIGSERIAL PRIMARY KEY,
    assignment_id BIGINT NOT NULL,
    content_text TEXT,
    submitted_by BIGINT NOT NULL,
    submitted_at TIMESTAMP NOT NULL DEFAULT now(),
    version INT NOT NULL DEFAULT 1,

    FOREIGN KEY (assignment_id) REFERENCES report_assignments(id) ON DELETE CASCADE,
    FOREIGN KEY (submitted_by) REFERENCES users(id) ON DELETE CASCADE
    );