CREATE SEQUENCE IF NOT EXISTS hibernate_sequence START 1 INCREMENT 1;

CREATE TABLE IF NOT EXISTS app_user (
                                        id          BIGINT PRIMARY KEY,
                                        name        VARCHAR(255),
    username    VARCHAR(255),
    password    VARCHAR(255),
    role        VARCHAR(255),
    imageurl    VARCHAR(255),
    provider_id VARCHAR(255),
    active      BOOLEAN NOT NULL,
    provider    VARCHAR(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS todo (
                                    id        BIGINT PRIMARY KEY,
                                    task      VARCHAR(255),
    author_id BIGINT REFERENCES app_user (id)
    );