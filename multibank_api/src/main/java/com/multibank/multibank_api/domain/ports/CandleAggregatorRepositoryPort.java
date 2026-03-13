package com.multibank.multibank_api.domain.ports;


import com.multibank.multibank_api.adapters.entities.CandleEntity;

import javax.swing.text.html.parser.Entity;
import java.util.List;

public interface CandleAggregatorRepositoryPort<T> {

    void store(T dto);
    void storeAll(List<T> dtos);
}
