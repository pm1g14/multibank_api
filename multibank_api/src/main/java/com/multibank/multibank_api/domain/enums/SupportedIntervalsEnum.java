package com.multibank.multibank_api.domain.enums;

public enum SupportedIntervalsEnum {

    ONE_SEC(1000),
    FIVE_SEC(5000),
    ONE_MIN(60000),
    FIFTEEN_MIN(900000),
    ONE_HR(3600000);

    private long interval;
    private SupportedIntervalsEnum(long intervalMillis) {
        this.interval = intervalMillis;
    }

    public long getValue() {
        return interval;
    }

    public static String toString(SupportedIntervalsEnum thisEnum) {
        return switch (thisEnum) {
            case ONE_HR -> "1h";
            case ONE_MIN -> "1m";
            case ONE_SEC -> "1s";
            case FIVE_SEC -> "5s";
            case FIFTEEN_MIN -> "15m";
            default -> throw new IllegalArgumentException("Unsupported enum value");
        };
    }
}
