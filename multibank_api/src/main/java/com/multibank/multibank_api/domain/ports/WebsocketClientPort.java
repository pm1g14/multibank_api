package com.multibank.multibank_api.domain.ports;

public interface WebsocketClientPort<T, U> {

    T subscribe(U parameters);
}
