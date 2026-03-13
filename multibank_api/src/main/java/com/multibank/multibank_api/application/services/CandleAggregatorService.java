package com.multibank.multibank_api.application.services;

import com.multibank.multibank_api.domain.events.BidAskEvent;
import com.multibank.multibank_api.domain.model.Candle;
import com.multibank.multibank_api.domain.model.CandleBucket;
import com.multibank.multibank_api.domain.model.CandleKey;

import java.util.Map;
import java.util.concurrent.BlockingQueue;

public interface CandleAggregatorService {
    CandleBucket getCandleBucket();
    BlockingQueue<Map.Entry<CandleKey, Candle>> getDbQueue();
    void aggregate(BidAskEvent event);
}
