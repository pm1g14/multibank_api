package com.multibank.multibank_api.adapters.output;

import com.multibank.multibank_api.adapters.entities.CandleEntity;
import com.multibank.multibank_api.domain.ports.CandleAggregatorRepositoryPort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandleAggregatorRepository  extends JpaRepository<CandleEntity, Long> {

}
