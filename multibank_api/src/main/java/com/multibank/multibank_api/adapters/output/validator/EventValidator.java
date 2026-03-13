package com.multibank.multibank_api.adapters.output.validator;

public interface EventValidator<U> {

    boolean isValid(U event);
}
