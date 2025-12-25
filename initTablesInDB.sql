CREATE TABLE IF NOT EXISTS profile (
                                       id_profile BIGSERIAL PRIMARY KEY,
                                       login VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    salt VARCHAR(255));

CREATE TABLE IF NOT EXISTS coffee (
                                      id BIGSERIAL PRIMARY KEY,
                                      typeCoffee VARCHAR(255) NOT NULL,
    intensity INT NOT NULL,
    id_profile BIGINT,
    FOREIGN KEY (id_profile) REFERENCES profile(id_profile)
    ON DELETE SET NULL);

CREATE INDEX idx_profile_login ON profile(login);

CREATE INDEX idx_coffee_profile ON coffee(id_profile);