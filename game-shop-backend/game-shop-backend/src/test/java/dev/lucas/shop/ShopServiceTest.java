package dev.lucas.shop;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tests are written for you. Your goal: make them all green, one task at a time. */
class ShopServiceTest {

    private ShopService shop;

    @BeforeEach
    void setUp() throws Exception {
        // a fresh temporary database file for every test, so tests never affect each other
        Path file = Files.createTempFile("shop-test", ".db");
        file.toFile().deleteOnExit();
        Database db = new Database("jdbc:sqlite:" + file);
        db.init();
        shop = new ShopService(db);
    }

    @Test
    void task1_createPlayerStartsWithZeroCoins() throws SQLException {
        Player p = shop.createPlayer("alice");
        assertTrue(p.id() > 0);
        assertEquals("alice", p.username());
        assertEquals(0, p.coins());
    }

    @Test
    void task1_duplicateUsernameIsRejected() throws SQLException {
        shop.createPlayer("alice");
        assertThrows(SQLException.class, () -> shop.createPlayer("alice"));
    }

    @Test
    void task2_addCoinsIncreasesBalance() throws SQLException {
        Player p = shop.createPlayer("bob");
        shop.addCoins(p.id(), 120);
        shop.addCoins(p.id(), 30);
        assertEquals(150, shop.getPlayer(p.id()).coins());
    }

    @Test
    void task3_listItemsIsSortedByPrice() throws SQLException {
        List<Item> items = shop.listItems();
        assertFalse(items.isEmpty());
        for (int i = 1; i < items.size(); i++) {
            assertTrue(items.get(i - 1).price() <= items.get(i).price());
        }
    }

    @Test
    void task4_buyItemTakesCoinsAndGivesItem() throws Exception {
        Player p = shop.createPlayer("carol");
        shop.addCoins(p.id(), 500);
        Item item = shop.listItems().get(0);

        shop.buyItem(p.id(), item.id());

        assertEquals(500 - item.price(), shop.getPlayer(p.id()).coins());
        assertEquals(1, shop.getInventory(p.id()).size());
    }

    @Test
    void task4_notEnoughCoinsChangesNothing() throws Exception {
        Player p = shop.createPlayer("dave");
        shop.addCoins(p.id(), 1);
        Item item = shop.listItems().get(0);

        assertThrows(PurchaseException.class, () -> shop.buyItem(p.id(), item.id()));

        assertEquals(1, shop.getPlayer(p.id()).coins());     // coins untouched
        assertTrue(shop.getInventory(p.id()).isEmpty());      // nothing given
    }

    @Test
    void task4_unknownItemIsRejected() throws Exception {
        Player p = shop.createPlayer("erin");
        shop.addCoins(p.id(), 500);
        assertThrows(PurchaseException.class, () -> shop.buyItem(p.id(), 9999));
        assertEquals(500, shop.getPlayer(p.id()).coins());
    }

    @Test
    void task5_buyingTwiceRaisesQuantityNotRows() throws Exception {
        Player p = shop.createPlayer("frank");
        shop.addCoins(p.id(), 1000);
        Item item = shop.listItems().get(0);

        shop.buyItem(p.id(), item.id());
        shop.buyItem(p.id(), item.id());

        assertEquals(1000 - 2 * item.price(), shop.getPlayer(p.id()).coins());
        assertEquals(1, shop.getInventory(p.id()).size()); // one row, quantity 2 (see schema)
    }
}
