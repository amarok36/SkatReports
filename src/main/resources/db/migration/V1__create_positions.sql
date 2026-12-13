CREATE TABLE IF NOT EXISTS positions (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(32) NOT NULL
    );

INSERT INTO positions (title)
VALUES ('Senior developer'),
       ('Middle developer'),
       ('Junior developer');