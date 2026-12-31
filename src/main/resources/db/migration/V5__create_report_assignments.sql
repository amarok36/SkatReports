CREATE TABLE IF NOT EXISTS report_assignments (
    id BIGSERIAL PRIMARY KEY,
    template_id BIGINT NOT NULL,
    assignee_id BIGINT NOT NULL,
    assigned_by BIGINT,
    deadline_date DATE NOT NULL,
    status VARCHAR(16) NOT NULL DEFAULT 'DRAFT'
    CHECK (status IN ('DRAFT','SUBMITTED','APPROVED','REJECTED','OVERDUE')),
    reviewer_id BIGINT,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),

    FOREIGN KEY (template_id) REFERENCES report_templates(id) ON DELETE CASCADE,
    FOREIGN KEY (assignee_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (assigned_by) REFERENCES users(id) ON DELETE SET NULL,
    FOREIGN KEY (reviewer_id) REFERENCES users(id) ON DELETE SET NULL
    );