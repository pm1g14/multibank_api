package com.multibank.multibank_api.adapters.mappers;

import com.multibank.multibank_api.adapters.entities.CandleEntity;
import com.multibank.multibank_api.domain.enums.SupportedIntervalsEnum;
import com.multibank.multibank_api.domain.enums.SupportedMarketsEnum;
import com.multibank.multibank_api.domain.model.Candle;
import com.multibank.multibank_api.domain.model.CandleBucket;
import com.multibank.multibank_api.domain.model.CandleKey;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class CandleAggregatorMapper implements ResponseMapper<Map.Entry<CandleKey, Candle>, CandleEntity> {

    @Override
    public Map.Entry<CandleKey, Candle> fromDbModel(CandleEntity model) {
        return null;
    }

    @Override
    public CandleEntity toDbModel(Map.Entry<CandleKey, Candle> dto) {
        CandleKey key = dto.getKey();
        Candle candle = dto.getValue();
        String symbol = key.symbol();
        String interval= SupportedIntervalsEnum.toString(key.interval());
        long timestamp= key.startTimestamp();
        BigDecimal open = BigDecimal.valueOf(candle.getOpen());
        BigDecimal close = BigDecimal.valueOf(candle.getClose());
        BigDecimal high = BigDecimal.valueOf(candle.getHigh());
        BigDecimal low = BigDecimal.valueOf(candle.getLow());
        BigDecimal vol = BigDecimal.valueOf(candle.getVolume());
        return new CandleEntity(
            symbol,
            interval,
            timestamp,
            open,
            close,
            high,
            low,
            vol
        );
    }
}
