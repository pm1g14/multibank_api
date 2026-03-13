package com.multibank.multibank_api.adapters.output.validator;

import com.multibank.multibank_api.domain.events.BidAskEvent;
import io.micrometer.common.util.StringUtils;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.function.Predicate;

@Component
public class BidAskEventValidator implements EventValidator<BidAskEvent> {
    @Override
    public boolean isValid(BidAskEvent event) {
        return event != null && !StringUtils.isBlank(event.symbol()) && isValidPrice.test(event) && isValidTimestamp.test(event);
    }

    private final Predicate<BidAskEvent> isValidPrice = (BidAskEvent e) -> e.bid() > 0.0 || e.ask() > 0.0 || (e.bid() < e.ask());
    private final Predicate<BidAskEvent> isValidTimestamp = (BidAskEvent e) -> e.timestamp() <= LocalDateTime.now().toInstant(ZoneOffset.UTC).toEpochMilli();
}
