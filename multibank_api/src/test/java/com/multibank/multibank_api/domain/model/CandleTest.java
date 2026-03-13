package com.multibank.multibank_api.domain.model;

import com.multibank.multibank_api.domain.events.BidAskEvent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CandleTest {

    @Test
    public void testAddNewEventToCandle() {
        Candle candle = new Candle();
        var now = 1710000000500L;
        BidAskEvent event1 = new BidAskEvent(
                "btcusd", 1.0, 1.2, now - 14L);
        assertEquals(0.0, candle.getClose());
        assertEquals(0.0, candle.getHigh());
        assertEquals(0.0, candle.getLow());
        assertEquals(0.0, candle.getOpen());
        assertEquals(0.0, candle.getVolume());
        candle.append(event1);
        assertEquals(1.1, candle.getClose());
        assertEquals(1.1, candle.getHigh());
        assertEquals(1.1, candle.getLow());
        assertEquals(1.1, candle.getOpen());
        assertEquals(1.0, candle.getVolume());
    }

    @Test
    public void testAddNewEventsToCandle() {
        Candle candle = new Candle();
        var now = 1710000000500L;
        BidAskEvent event1 = new BidAskEvent(
                "btcusd", 1.0, 1.2, now - 14L);
        BidAskEvent event2 = new BidAskEvent(
                "btcusd", 5.0, 8.2, now - 14L);
        assertEquals(0.0, candle.getClose());
        assertEquals(0.0, candle.getHigh());
        assertEquals(0.0, candle.getLow());
        assertEquals(0.0, candle.getOpen());
        assertEquals(0.0, candle.getVolume());
        candle.append(event1);
        candle.append(event2);
        assertEquals(6.6, candle.getClose());
        assertEquals(6.6, candle.getHigh());
        assertEquals(1.1, candle.getLow());
        assertEquals(1.1, candle.getOpen());
        assertEquals(2.0, candle.getVolume());
    }
}
