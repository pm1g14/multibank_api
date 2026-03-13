package com.multibank.multibank_api.domain.enums;

import java.util.List;

public enum SupportedMarketsEnum {
    BTCUSDC("BTC-USDC"),
    BTCUSDT("BTC-USDT"),
    SOLUSDC("SOL-USDC"),
    SOLUSDT("SOL-USDT");


    private String currPair;

    private SupportedMarketsEnum(String currPair) {
        this.currPair = currPair;
    }

    public List<String> allValues() {
        return List.of(BTCUSDC.name(), BTCUSDT.name(), SOLUSDC.name(), SOLUSDT.name());
    }
}
