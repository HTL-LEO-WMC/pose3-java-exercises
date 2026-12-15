-- The shop schema from the JDBC deck. Step 1 runs these statements from Java,
-- this file is here so that you can also load it with the sqlite3 CLI:
--   sqlite3 shop.db < schema.sql

CREATE TABLE IF NOT EXISTS categories (
    id          INTEGER PRIMARY KEY,
    name        VARCHAR(40)  NOT NULL,
    description VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS products (
    id          INTEGER PRIMARY KEY,
    name        VARCHAR(60)  NOT NULL UNIQUE,
    categoryId  INTEGER,
    unitPrice   REAL,
    stock       INTEGER,
    addedOn     DATE,
    CONSTRAINT FK_products_category
        FOREIGN KEY (categoryId) REFERENCES categories(id)
);

CREATE TABLE IF NOT EXISTS users (
    id          INTEGER PRIMARY KEY,
    username    VARCHAR(40)  NOT NULL UNIQUE,
    password    VARCHAR(40)  NOT NULL
);
