CREATE TABLE IF NOT EXISTS report_templates (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(256) NOT NULL,
    description TEXT,
    is_active BOOLEAN NOT NULL DEFAULT true,
    created_by BIGINT,

    FOREIGN KEY (created_by) REFERENCES users (id) ON DELETE SET NULL
    );

INSERT INTO report_templates (title, description,  created_by)
VALUES ('Тестовый отчет', 'Тестовое описание', 1);