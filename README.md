## Coding Challenge: Candle Aggregation Service

The repository is an implementation of a candle aggregation service. It consumes bid/ask trades from Binance websockets, aggregates them to 1s, 5s, 1m, 15m, 1h intervals and adds them as candles to the database. A Postgres database is used for this implementation.

## How to Run The DB
There is a docker-compose.yml file in the configs folder. To start the container, navigate to the config folder and run:

`docker-compose up -d`

Then login to psql like so:
`psql -U admin -d trading_platform`

## Assumptions made
Postgres was picked because I currently do not have familiarity with more appropriate databases for series storing.
For this implementation it is assumed that events arrive in order. There's no explicit checks for updateId or some other indicator on each event.

## Tradeoffs made
* Events from binance for any symbol are gathered in a Map. This can be a bottleneck and other alternatives can be used (like distributed caching or queues).
* Events are flushed from the Map to make space for new events every 10s. When they are flushed, they are added to a database queue. Another thread then independently stores to the database. This was done to prevent latency due to I/O operations. An alternative like Kafka could be used to store these events. Also there could be different queues per symbol.
* The database table can be split per symbol for better load distribution and to prevent a single candle table to become huge very fast.

