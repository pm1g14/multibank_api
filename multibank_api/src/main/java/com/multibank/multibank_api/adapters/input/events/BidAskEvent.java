package com.multibank.multibank_api.adapters.input.events;

public record BidAskEvent(
        String symbol,
        double bid,
        double ask,
        long timestamp
) {
}
