package com.multibank.multibank_api.application.mappers;

public interface ResponseMapper<T, U> {

    T fromDbModel(U model);

    U toDbModel(T dto);
}
