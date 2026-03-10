package com.multibank.multibank_api.application.mappers;

import com.multibank.multibank_api.application.models.HistoricDataResponse;
import com.multibank.multibank_api.domain.model.HistoricDataResponseModel;

public class HistoricDataResponseMapper implements ResponseMapper<HistoricDataResponse, HistoricDataResponseModel> {
    @Override
    public HistoricDataResponse fromDbModel(HistoricDataResponseModel model) {
        return null;
    }

    @Override
    public HistoricDataResponseModel toDbModel(HistoricDataResponse dto) {
        return null;
    }
}
