package com.multibank.multibank_api.domain.events;

public record BidAskEvent(
        String symbol,
        double bid,
        double ask,
        long timestamp
) {
}
