package dev.lucas.shop;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Opens connections and creates the tables.
 * This class is finished for you: read it and make sure you understand every line.
 */
public final class Database {

    private final String url;

    /** Example urls: "jdbc:sqlite:shop.db" (a file) or "jdbc:sqlite::memory:" (temporary). */
    public Database(String url) {
        this.url = url;
    }

    public Connection connect() throws SQLException {
        Connection conn = DriverManager.getConnection(url);
        try (Statement st = conn.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON"); // SQLite needs this on every connection
        }
        return conn;
    }

    /** Runs schema.sql then seed.sql from src/main/resources. */
    public void init() throws SQLException {
        try (Connection conn = connect(); Statement st = conn.createStatement()) {
            for (String file : new String[] {"schema.sql", "seed.sql"}) {
                for (String sql : readSqlStatements(file)) {
                    st.execute(sql);
                }
            }
        }
    }

    private static String[] readSqlStatements(String resource) {
        try (InputStream in = Database.class.getResourceAsStream("/" + resource)) {
            if (in == null) {
                throw new IllegalStateException("Missing resource: " + resource);
            }
            String text = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            StringBuilder cleaned = new StringBuilder();
            for (String line : text.split("\n")) {
                if (!line.trim().startsWith("--")) {
                    cleaned.append(line).append('\n');
                }
            }
            return java.util.Arrays.stream(cleaned.toString().split(";"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .toArray(String[]::new);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + resource, e);
        }
    }
}
