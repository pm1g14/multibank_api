package com.multibank.multibank_api.application.models;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

public record HistoricDataResponse(
        String s,
        List<BigInteger> t,
        List<Double> o,
        List<Double> h,
        List<Double> l,
        List<Double> c,
        List<BigDecimal> v
) {
}
