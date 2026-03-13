package com.multibank.multibank_api.adapters.facade;

import com.multibank.multibank_api.application.services.CandleAggregatorService;
import com.multibank.multibank_api.domain.events.BidAskEvent;
import com.multibank.multibank_api.domain.model.Candle;
import com.multibank.multibank_api.domain.model.CandleKey;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.BlockingQueue;

@Service
public class CandleAggregatorServiceFacade {

    private CandleAggregatorService candleAggregatorService;

    public CandleAggregatorServiceFacade(CandleAggregatorService candleAggregatorService) {
        this.candleAggregatorService = candleAggregatorService;
    }

    public void aggregate(BidAskEvent event) {
        candleAggregatorService.aggregate(event);
    }

    public BlockingQueue<Map.Entry<CandleKey, Candle>> getDbQueue() {
        return candleAggregatorService.getDbQueue();
    }
}
