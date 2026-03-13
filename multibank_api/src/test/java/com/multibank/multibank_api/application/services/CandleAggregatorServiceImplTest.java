package com.multibank.multibank_api.application.services;

import com.multibank.multibank_api.domain.events.BidAskEvent;
import com.multibank.multibank_api.domain.ports.CandleAggregatorRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
public class CandleAggregatorServiceImplTest {

    @Mock
    CandleAggregatorRepositoryPort port;

    @InjectMocks
    CandleAggregatorServiceImpl candleAggregatorService;

    @BeforeEach
    public void reset() {
        candleAggregatorService.getCandleBucket().clean();
        candleAggregatorService.getDbQueue().clear();
    }

    @Test
    public void testAggregateShouldStoreTheCorrectDataInTheDatabaseForEventsCloserThanOneSec() {
        long now = 1710000000500L;
        BidAskEvent event1 = new BidAskEvent(
                "btcusd", 1.0, 1.2, now - 14L);
        BidAskEvent event2 = new BidAskEvent(
                "btcusd", 2.0, 2.2, now - 13L);
        BidAskEvent event3 = new BidAskEvent(
                "btcusd", 3.0, 3.2, now - 12L);
        BidAskEvent event4 = new BidAskEvent(
                "btcusd", 4.0, 4.2, now - 11L);
        BidAskEvent event5 = new BidAskEvent(
                "btcusd", 5.0, 5.2, now - 10L);
        candleAggregatorService.aggregate(event1);
        candleAggregatorService.aggregate(event2);
        candleAggregatorService.aggregate(event3);
        candleAggregatorService.aggregate(event4);
        candleAggregatorService.aggregate(event5);
        var result = candleAggregatorService.getCandleBucket();
        assertEquals(5, result.getKeys().size());
        result.getKeys().forEach(k -> {
            var candle = result.getCandle(k);
            assertEquals(5.1, candle.getClose());
            assertEquals(5.1, candle.getHigh());
            assertEquals(1.1, candle.getOpen());
            assertEquals(1.1, candle.getLow());
            assertEquals(5.0, candle.getVolume());
        });
    }

    @Test
    public void testAggregateShouldStoreTheCorrectDataInTheDatabaseForEventsFartherApartThanOneSec() {
        long now = 1710000000500L;

        BidAskEvent event1 = new BidAskEvent("btcusd", 1.0, 1.2, now - 8000L);
        BidAskEvent event2 = new BidAskEvent("btcusd", 2.0, 2.2, now - 6000L);
        BidAskEvent event3 = new BidAskEvent("btcusd", 3.0, 3.2, now - 4000L);
        BidAskEvent event4 = new BidAskEvent("btcusd", 4.0, 4.2, now - 2000L);
        BidAskEvent event5 = new BidAskEvent("btcusd", 5.0, 5.2, now - 10L);
        candleAggregatorService.aggregate(event1);
        candleAggregatorService.aggregate(event2);
        candleAggregatorService.aggregate(event3);
        candleAggregatorService.aggregate(event4);
        candleAggregatorService.aggregate(event5);
        var result = candleAggregatorService.getCandleBucket();
        assertEquals(14, result.getKeys().size());
        var key1 = result.getKeys().get(0);
    }

    @Test
    public void testManyThreads() throws InterruptedException {
        long now = 1710000000500L;
        Thread thread1 = new Thread(() -> {
            BidAskEvent event1 = new BidAskEvent("btcusd", 1.0, 1.2, now - 10L);
            candleAggregatorService.aggregate(event1);
        });
        Thread thread2 = new Thread(() -> {
            BidAskEvent event1 = new BidAskEvent("btcusd", 1.0, 1.2, now - 20000L);
            candleAggregatorService.aggregate(event1);
        });
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        var result = candleAggregatorService.getCandleBucket();
        assertEquals(10, result.getKeys().size());
    }

    @Test
    public void testFlushing() {
        long now = 1710000000500L;
        assertEquals(0, candleAggregatorService.getDbQueue().size());
        BidAskEvent event1 = new BidAskEvent("btcusd", 1.0, 1.2, now - 8000L);
        BidAskEvent event2 = new BidAskEvent("btcusd", 2.0, 2.2, now - 6000L);
        BidAskEvent event3 = new BidAskEvent("btcusd", 3.0, 3.2, now - 4000L);
        BidAskEvent event4 = new BidAskEvent("btcusd", 4.0, 4.2, now - 2000L);
        BidAskEvent event5 = new BidAskEvent("btcusd", 5.0, 5.2, now - 10L);
        candleAggregatorService.aggregate(event1);
        candleAggregatorService.aggregate(event2);
        candleAggregatorService.aggregate(event3);
        candleAggregatorService.aggregate(event4);
        candleAggregatorService.aggregate(event5);
        candleAggregatorService.storeAndflush();
        assertTrue(candleAggregatorService.getCandleBucket().getKeys().isEmpty());
        assertEquals(14, candleAggregatorService.getDbQueue().size());
    }
}
