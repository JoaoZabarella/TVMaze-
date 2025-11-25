CREATE TABLE series (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    external_id BIGINT UNIQUE,
    name VARCHAR(255),
    language VARCHAR(255),
    status VARCHAR(255),
    summary TEXT,
    rating DOUBLE,
    premiered DATE,
    ended DATE
);

CREATE TABLE genre (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE person (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    external_id BIGINT UNIQUE,
    name VARCHAR(255),
    country VARCHAR(255),
    birthday DATE
);

CREATE TABLE episode (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    external_id BIGINT UNIQUE,
    series_id BIGINT NOT NULL,
    season INT,
    number INT,
    name VARCHAR(255),
    airdate DATE,
    runtime INT,
    FOREIGN KEY (series_id) REFERENCES series(id)
);

CREATE TABLE cast_participation (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    series_id BIGINT NOT NULL,
    person_id BIGINT NOT NULL,
    character_name VARCHAR(255),
    FOREIGN KEY (series_id) REFERENCES series(id),
    FOREIGN KEY (person_id) REFERENCES person(id)
);

CREATE TABLE series_genre (
    series_id BIGINT NOT NULL,
    genre_id BIGINT NOT NULL,
    PRIMARY KEY (series_id, genre_id),
    FOREIGN KEY (series_id) REFERENCES series(id),
    FOREIGN KEY (genre_id) REFERENCES genre(id)
);
