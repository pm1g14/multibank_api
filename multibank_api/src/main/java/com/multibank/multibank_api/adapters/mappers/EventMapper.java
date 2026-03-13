package com.multibank.multibank_api.adapters.mappers;

public interface EventMapper<T, U> {

    T fromExternalEvent(U event);

    U toExternalEvent(T event);
}
