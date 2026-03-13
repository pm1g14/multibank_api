package com.multibank.multibank_api.adapters.mappers;

public interface ResponseMapper<T, U> {

    T fromDbModel(U model);

    U toDbModel(T dto);
}
