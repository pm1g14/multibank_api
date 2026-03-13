package com.multibank.multibank_api.adapters.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "candles",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_candle_lookup",
                        columnNames = {"symbol", "candle_interval", "bucket_timestamp"}
                )
        }
)
public class CandleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String symbol;
    @Column(name = "candle_interval", nullable = false)
    private String interval;
    @Column(name = "bucket_timestamp", nullable = false)
    private Long timestamp;
    @Column(precision = 18, scale = 8)
    private BigDecimal open;

    @Column(precision = 18, scale = 8)
    private BigDecimal high;

    @Column(precision = 18, scale = 8)
    private BigDecimal low;

    @Column(precision = 18, scale = 8)
    private BigDecimal close;

    @Column(precision = 18, scale = 8)
    private BigDecimal volume;

    public CandleEntity(
            String symbol,
            String interval,
            long timestamp,
            BigDecimal open,
            BigDecimal close,
            BigDecimal low,
            BigDecimal high,
            BigDecimal volume
    ) {
       this.symbol = symbol;
       this.interval = interval;
       this.timestamp = timestamp;
       this.open = open;
       this.close = close;
       this.low = low;
       this.high = high;
       this.volume = volume;
    }

    public CandleEntity() {

    }
}
