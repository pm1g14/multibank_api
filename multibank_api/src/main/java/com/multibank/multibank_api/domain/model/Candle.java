package com.multibank.multibank_api.domain.model;

import com.multibank.multibank_api.domain.events.BidAskEvent;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class Candle {
    private long time;
    private double open;
    private double high;
    private double low;
    private double close;
    private long volume;

    public Candle() {
        this.time = LocalDateTime.now().toInstant(ZoneOffset.UTC).toEpochMilli();
    }

    public Candle(long time, double open, double high, double low, double close, long volume) {
        this.time = time;
        this.open = open;
        this.high = high;
        this.low = low;
        this.close = close;
        this.volume = volume;
    }

    public synchronized boolean append(BidAskEvent event) {
        if (event == null) return false;
        double midPrice = (event.bid() + event.ask()) / 2.0;
        if (volume == 0L) {
            open = midPrice;
            low = midPrice;
        }
        low = Math.min(midPrice, low);
        high = Math.max(midPrice, high);
        close = midPrice;
        volume++;
        return true;
    }

    public double getOpen() {
        return open;
    }


    public double getClose() {
        return close;
    }

    public double getHigh() {
        return high;
    }

    public double getLow() {
        return low;
    }

    public double getVolume() {
        return volume;
    }

    public long getTime() {
        return time;
    }
}



