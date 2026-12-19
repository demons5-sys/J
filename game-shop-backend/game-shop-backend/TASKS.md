# Your tasks

Work in order. After each task run `mvn test` and watch more tests turn green.
Open `ShopService.java`: every method you must write is marked `TODO`.

## Before you start (30 minutes)
- [ ] Read `schema.sql` line by line. Draw the 4 tables and their arrows on paper.
- [ ] Read `Database.java`. Explain to yourself what `try-with-resources` and `PreparedStatement` do.
- [ ] Run `mvn test`. Everything should fail with "TODO". That is correct.

## Task 1: players
- [ ] `createPlayer(username)`: INSERT, then read the generated id (`Statement.RETURN_GENERATED_KEYS`)
- [ ] `getPlayer(id)`: SELECT one row, return `null` if it does not exist
- SQL practice: write the same queries by hand in a SQLite shell first.

## Task 2: earning coins
- [ ] `addCoins(playerId, amount)`: UPDATE `coins = coins + ?`
- Think: why `coins = coins + ?` and not read-then-write? (Hint: two requests at the same time.)

## Task 3: the shop list
- [ ] `listItems()`: SELECT with `ORDER BY price`, map each row to an `Item`

## Task 4: buying (the hardest, the most valuable)
- [ ] Turn off auto-commit: `conn.setAutoCommit(false)`
- [ ] Check the item exists and find its price
- [ ] Take the coins with one UPDATE that also checks the balance:
      `UPDATE players SET coins = coins - ? WHERE id = ? AND coins >= ?`
      If it changes 0 rows, the player cannot afford it, so `rollback()` and throw `PurchaseException`
- [ ] INSERT into `purchases`
- [ ] Add to `inventory` (if the row exists, `quantity = quantity + 1`; look up "SQLite UPSERT")
- [ ] `commit()`. On any error, `rollback()`.

## Task 5: inventory
- [ ] `getInventory(playerId)`: a JOIN of `inventory` and `items`

## Then make it a real portfolio project
- [ ] Run `Main.java` and paste the output into the README
- [ ] Add 2 more tests of your own (for example: an item you already own, a negative amount)
- [ ] Add a method `topSpenders(limit)` using `GROUP BY` and `SUM` on `purchases`
- [ ] Add a small REST API (Spring Boot or the built-in `com.sun.net.httpserver`)
- [ ] Write the README sections: what it does, how to run, what you learned
- [ ] Commit after each task with a clear message ("Implement buyItem with transaction")
