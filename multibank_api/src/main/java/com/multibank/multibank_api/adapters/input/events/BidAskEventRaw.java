package com.multibank.multibank_api.adapters.input.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BidAskEventRaw(
        String u,
        String s,
        String b,
        String B,
        String a,
        String A
) {
}
