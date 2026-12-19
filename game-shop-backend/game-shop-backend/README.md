# Game Shop Backend

A small Java + SQL backend that models the shop of an online game: players earn coins,
browse items, and buy them. Every purchase is one database transaction, so a player
never loses coins without getting the item (or the other way around).

I built this to practice Java, JDBC and relational database design, based on the
shop and DataStore systems from my Roblox game.

## Stack
- Java 17, Maven
- SQLite via JDBC
- JUnit 5

## Database design
`players` and `items` are the main tables. `purchases` is a history log, and
`inventory` links a player to the items they own (with a quantity).

<!-- TODO: add a simple diagram or a screenshot of the tables -->

## Run it
```bash
mvn test            # run the tests
mvn compile exec:java -Dexec.mainClass=dev.lucas.shop.Main
```

## What I learned
<!-- TODO: fill this in at the end: transactions, JOINs, PreparedStatement, testing -->

## Roadmap
- [ ] REST API
- [ ] Top spenders report (GROUP BY)
- [ ] Item rarity and limited stock
