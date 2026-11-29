CREATE TABLE IF NOT EXISTS accounts (
    id BIGSERIAL PRIMARY KEY,
    login VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(120) NOT NULL,
    role VARCHAR(20) NOT NULL
    );

INSERT INTO accounts (login, password, role)
VALUES
    ('admin', '$2a$10$PjEzNfrhbtll1VVjae22gu2Rk956niE27iytdtkvMVKLxdoQKiyoC', 'ADMIN'),
    ('user', '$2a$10$tPpv6BJ0Rn7c3dWhefvoROJraxoAzo/Q/8n3SXuCM731bbc1FsSm6', 'USER');