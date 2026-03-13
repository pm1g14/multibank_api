package com.multibank.multibank_api.domain.model;

import com.multibank.multibank_api.domain.enums.SupportedIntervalsEnum;

public record CandleKey(
    String symbol, SupportedIntervalsEnum interval, long startTimestamp
) {

}
