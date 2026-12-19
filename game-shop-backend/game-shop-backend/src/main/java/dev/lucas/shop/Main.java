package dev.lucas.shop;

/** Small demo you can run once the tasks are done: mvn compile exec:java (or run from your IDE). */
public class Main {
    public static void main(String[] args) throws Exception {
        Database db = new Database("jdbc:sqlite:shop.db");
        db.init();
        ShopService shop = new ShopService(db);

        Player p = shop.createPlayer("demo_player");
        shop.addCoins(p.id(), 500);
        System.out.println("Shop items: " + shop.listItems());

        long firstItemId = shop.listItems().get(0).id();
        shop.buyItem(p.id(), firstItemId);
        System.out.println("Inventory: " + shop.getInventory(p.id()));
        System.out.println("Coins left: " + shop.getPlayer(p.id()).coins());
    }
}
