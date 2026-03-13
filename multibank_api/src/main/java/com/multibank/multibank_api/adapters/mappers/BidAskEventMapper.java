package com.multibank.multibank_api.adapters.mappers;

import com.multibank.multibank_api.adapters.input.events.BidAskEventRaw;
import com.multibank.multibank_api.domain.events.BidAskEvent;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Component
public class BidAskEventMapper implements EventMapper<BidAskEvent, BidAskEventRaw> {

    @Override
    public BidAskEvent fromExternalEvent(BidAskEventRaw event) {
        double bidEvent = Double.parseDouble(event.b());
        double askEvent = Double.parseDouble(event.a());
        long timestamp = LocalDateTime.now().toInstant(ZoneOffset.UTC).toEpochMilli();
        return new BidAskEvent(
            event.s(),bidEvent, askEvent, timestamp
        );
    }

    @Override
    public BidAskEventRaw toExternalEvent(BidAskEvent event) {
        return null;
    }
}
