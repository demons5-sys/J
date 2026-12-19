package dev.lucas.shop;

import java.sql.SQLException;
import java.util.List;

/**
 * The shop logic. YOUR JOB: implement every method marked TODO.
 * Work through TASKS.md in order, and run `mvn test` after each task.
 *
 * Tip: use try-with-resources and PreparedStatement (never build SQL by joining strings,
 * that is how SQL injection happens).
 */
public class ShopService {

    private final Database db;

    public ShopService(Database db) {
        this.db = db;
    }

    /** Task 1: insert a new player with 0 coins and return it (with its generated id). */
    public Player createPlayer(String username) throws SQLException {
        // TODO: INSERT INTO players ... then read the generated key
        throw new UnsupportedOperationException("TODO: createPlayer");
    }

    /** Task 2: add coins to a player (like earning money in the game). */
    public void addCoins(long playerId, int amount) throws SQLException {
        // TODO: UPDATE players SET coins = coins + ? WHERE id = ?
        throw new UnsupportedOperationException("TODO: addCoins");
    }

    /** Task 3: return every item in the shop, cheapest first. */
    public List<Item> listItems() throws SQLException {
        // TODO: SELECT ... FROM items ORDER BY price
        throw new UnsupportedOperationException("TODO: listItems");
    }

    /**
     * Task 4 (the important one): buy an item.
     * Rules: the player must exist, the item must exist, and the player needs enough coins.
     * Do ALL of this in ONE transaction, so it either fully works or changes nothing:
     *   1. take the coins from the player
     *   2. add a row to purchases
     *   3. add the item to inventory (or raise quantity if already owned)
     * Use conn.setAutoCommit(false), conn.commit(), and conn.rollback() on failure.
     */
    public void buyItem(long playerId, long itemId) throws SQLException, PurchaseException {
        // TODO
        throw new UnsupportedOperationException("TODO: buyItem");
    }

    /** Task 5: what does a player own? Needs a JOIN between inventory and items. */
    public List<Item> getInventory(long playerId) throws SQLException {
        // TODO: SELECT i.* FROM inventory inv JOIN items i ON ... WHERE inv.player_id = ?
        throw new UnsupportedOperationException("TODO: getInventory");
    }

    /** Task 1 helper: read one player by id (return null if missing). */
    public Player getPlayer(long playerId) throws SQLException {
        // TODO: SELECT ... FROM players WHERE id = ?
        throw new UnsupportedOperationException("TODO: getPlayer");
    }
}
