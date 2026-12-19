package dev.lucas.shop;

/** A record is a short way to write an immutable data class (Java 16+). */
public record Player(long id, String username, int coins) {
}
