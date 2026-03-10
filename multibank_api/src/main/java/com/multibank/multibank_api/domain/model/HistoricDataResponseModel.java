package com.multibank.multibank_api.domain.model;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

public record HistoricDataResponseModel(
        String status,
        List<BigInteger> timestamp,
        List<Double> open,
        List<Double> high,
        List<Double> low,
        List<Double> close,
        List<BigDecimal> volume
) {
}
