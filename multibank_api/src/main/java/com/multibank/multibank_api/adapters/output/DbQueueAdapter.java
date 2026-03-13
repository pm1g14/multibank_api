package com.multibank.multibank_api.adapters.output;

import com.multibank.multibank_api.adapters.entities.CandleEntity;
import com.multibank.multibank_api.adapters.facade.CandleAggregatorServiceFacade;
import com.multibank.multibank_api.domain.model.Candle;
import com.multibank.multibank_api.domain.model.CandleKey;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class DbQueueAdapter {
    private CandleAggregatorServiceFacade serviceFacade;
    private CandleAggregatorAdapter dbAdapter;

    public DbQueueAdapter(CandleAggregatorServiceFacade serviceFacade, CandleAggregatorAdapter dbAdapter) {
        this.serviceFacade = serviceFacade;
        this.dbAdapter = dbAdapter;
    }


    @PostConstruct
    public void init() {
        Thread.ofVirtual().start(() -> {
            while(true) {
                List<Map.Entry<CandleKey, Candle>> batch = new ArrayList<>();
                try {
                    serviceFacade.getDbQueue().take();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Storing to db...");

                serviceFacade.getDbQueue().drainTo(batch, 100);

                try {
                    dbAdapter.storeAll(batch);
                } catch (Exception e) {
                    System.err.println("Db sync failed..." + e.getMessage());
                }
            }
        });

    }
}
