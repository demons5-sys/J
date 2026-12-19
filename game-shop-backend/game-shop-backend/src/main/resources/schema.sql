-- Game shop schema (SQLite)
-- Run order matters: parent tables first, then tables that reference them.

PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS players (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    username    TEXT    NOT NULL UNIQUE,
    coins       INTEGER NOT NULL DEFAULT 0 CHECK (coins >= 0),
    created_at  TEXT    NOT NULL DEFAULT (datetime('now'))
);

CREATE TABLE IF NOT EXISTS items (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    name        TEXT    NOT NULL UNIQUE,
    price       INTEGER NOT NULL CHECK (price >= 0)
);

-- One row per purchase event (a history / receipt log)
CREATE TABLE IF NOT EXISTS purchases (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    player_id   INTEGER NOT NULL REFERENCES players(id),
    item_id     INTEGER NOT NULL REFERENCES items(id),
    price_paid  INTEGER NOT NULL CHECK (price_paid >= 0),
    purchased_at TEXT   NOT NULL DEFAULT (datetime('now'))
);

-- What a player currently owns (one row per player + item)
CREATE TABLE IF NOT EXISTS inventory (
    player_id   INTEGER NOT NULL REFERENCES players(id),
    item_id     INTEGER NOT NULL REFERENCES items(id),
    quantity    INTEGER NOT NULL DEFAULT 1 CHECK (quantity > 0),
    PRIMARY KEY (player_id, item_id)
);

CREATE INDEX IF NOT EXISTS idx_purchases_player ON purchases(player_id);
