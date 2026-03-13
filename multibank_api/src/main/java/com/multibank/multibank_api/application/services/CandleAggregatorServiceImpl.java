package com.multibank.multibank_api.application.services;

import com.multibank.multibank_api.adapters.mappers.CandleAggregatorMapper;
import com.multibank.multibank_api.adapters.output.CandleAggregatorRepository;
import com.multibank.multibank_api.domain.enums.SupportedIntervalsEnum;
import com.multibank.multibank_api.domain.events.BidAskEvent;
import com.multibank.multibank_api.domain.model.Candle;
import com.multibank.multibank_api.domain.model.CandleBucket;
import com.multibank.multibank_api.domain.model.CandleKey;
import com.multibank.multibank_api.domain.ports.CandleAggregatorRepositoryPort;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import javax.swing.text.html.parser.Entity;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional
public class CandleAggregatorServiceImpl implements CandleAggregatorService {

    private CandleBucket candleBucket;
    private ScheduledExecutorService scheduledExecutor;
    private final BlockingQueue<Map.Entry<CandleKey, Candle>> dbQueue = new LinkedBlockingQueue<>(1000);

    public CandleAggregatorServiceImpl(CandleAggregatorRepositoryPort<Map.Entry<CandleKey, Candle>> port) {
        this.scheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.candleBucket = new CandleBucket();
    }

    public CandleBucket getCandleBucket() {
        return candleBucket;
    }

    public BlockingQueue<Map.Entry<CandleKey, Candle>> getDbQueue() {
        return dbQueue;
    }

    @Override
    public void aggregate(BidAskEvent event) {
       candleBucket.addEvent(event, SupportedIntervalsEnum.ONE_SEC);
       candleBucket.addEvent(event, SupportedIntervalsEnum.FIVE_SEC);
       candleBucket.addEvent(event, SupportedIntervalsEnum.ONE_MIN);
       candleBucket.addEvent(event, SupportedIntervalsEnum.FIFTEEN_MIN);
       candleBucket.addEvent(event, SupportedIntervalsEnum.ONE_HR);
    }

    @PostConstruct
    public void init() {
        this.scheduledExecutor.scheduleAtFixedRate(this::storeAndflush, 10, 10, TimeUnit.SECONDS);
    }


    void storeAndflush() {
        long now = LocalDateTime.now().toInstant(ZoneOffset.UTC).toEpochMilli();
        candleBucket.getBuckets().entrySet().removeIf(entry -> {
            CandleKey key = entry.getKey();
            long candleEndTime = key.startTimestamp() + key.interval().getValue();

            if (now > candleEndTime) {
                dbQueue.add(entry);
                return true;
            }
            return false;
        });
    }

}