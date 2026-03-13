package com.multibank.multibank_api.adapters.output;

import com.multibank.multibank_api.adapters.entities.CandleEntity;
import com.multibank.multibank_api.adapters.mappers.CandleAggregatorMapper;
import com.multibank.multibank_api.domain.model.Candle;
import com.multibank.multibank_api.domain.model.CandleKey;
import com.multibank.multibank_api.domain.ports.CandleAggregatorRepositoryPort;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

@Component
public class CandleAggregatorAdapter implements CandleAggregatorRepositoryPort<Map.Entry<CandleKey, Candle>> {

    private CandleAggregatorRepository repo;
    private CandleAggregatorMapper modelMapper;

    public CandleAggregatorAdapter(CandleAggregatorRepository repo, CandleAggregatorMapper mapper) {
        this.repo = repo;
        this.modelMapper = mapper;
    }


    public void storeAll(List<Map.Entry<CandleKey, Candle>> dtos) {
        List<CandleEntity> entities = dtos.stream().map(d -> modelMapper.toDbModel(d)).toList();
        repo.saveAll(entities);
    }

    @Override
    public void store(Map.Entry<CandleKey, Candle> dto) {
        CandleEntity entity = modelMapper.toDbModel(dto);
        repo.save(entity);
    }
}
