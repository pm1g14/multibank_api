package com.multibank.multibank_api.domain.model;

import com.multibank.multibank_api.domain.enums.SupportedIntervalsEnum;
import com.multibank.multibank_api.domain.events.BidAskEvent;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class CandleBucket {

    private Map<CandleKey, Candle> buckets;

    public  CandleBucket() {
        this.buckets = new ConcurrentHashMap<>();
    }

    public void clean() {
        buckets.clear();
    }

    public Map<CandleKey, Candle> getBuckets() {
        return buckets;
    }

    public boolean addEvent(BidAskEvent event, SupportedIntervalsEnum interval) {
        long startTimestamp = event.timestamp() - (event.timestamp() % interval.getValue());
        CandleKey key = new CandleKey(event.symbol(), interval, startTimestamp);
        Candle candle = buckets.computeIfAbsent(key, k -> {
            var c = new Candle();
            c.append(event);
            return c;
        });
        if (Math.abs(event.timestamp() - candle.getTime()) <= interval.getValue()) {
            return candle.append(event);
        }
        return false;
    }

    public List<CandleKey> getKeys() {
        return buckets.keySet().stream().toList();
    }

    public Candle getCandle(CandleKey key) {
        return buckets.computeIfAbsent(key, k -> new Candle());    }

}
