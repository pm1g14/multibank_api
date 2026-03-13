package com.multibank.multibank_api.adapters.output;

import com.multibank.multibank_api.adapters.facade.CandleAggregatorServiceFacade;
import com.multibank.multibank_api.adapters.input.events.BidAskEventRaw;
import com.multibank.multibank_api.adapters.mappers.BidAskEventMapper;
import com.multibank.multibank_api.adapters.mappers.EventMapper;
import com.multibank.multibank_api.adapters.output.validator.BidAskEventValidator;
import com.multibank.multibank_api.adapters.output.validator.EventValidator;
import com.multibank.multibank_api.domain.events.BidAskEvent;
import com.multibank.multibank_api.domain.model.MarketParameters;
import com.multibank.multibank_api.domain.ports.WebsocketClientPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

@Component
public class MarketDataWebsocketClient implements WebsocketClientPort<BidAskEventRaw, MarketParameters> {

    private EventMapper<BidAskEvent, BidAskEventRaw> eventMapper;
    private EventValidator<BidAskEvent> validator;
    private CandleAggregatorServiceFacade serviceFacade;

    public MarketDataWebsocketClient(EventMapper<BidAskEvent, BidAskEventRaw> eventMapper, EventValidator<BidAskEvent> validator, CandleAggregatorServiceFacade serviceFacade) {
        this.eventMapper = eventMapper;
        this.validator = validator;
        this.serviceFacade = serviceFacade;
    }

    @Value("${market.data.events.websocket.url}")
    private String marketDataUrl;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public BidAskEventRaw subscribe(MarketParameters marketParameters) {
        String stringUrl = marketDataUrl + marketParameters.symbol() + "@bookTicker";
        HttpClient client = HttpClient.newHttpClient();
        CompletableFuture<WebSocket> wsFuture = client.newWebSocketBuilder().buildAsync(
                URI.create(stringUrl), new WebSocket.Listener() {
                    @Override
                    public void onOpen(WebSocket webSocket) {
                        WebSocket.Listener.super.onOpen(webSocket);
                    }

                    @Override
                    public CompletionStage<?> onText(WebSocket webSocket, CharSequence data, boolean last) {
                        String json = data.toString();
                        try {
                            System.out.println("Received event...");
                            BidAskEventRaw rawEvent = objectMapper.readValue(json, BidAskEventRaw.class);
                            BidAskEvent internalEvent = eventMapper.fromExternalEvent(rawEvent);
                            if (validator.isValid(internalEvent)) {
                                serviceFacade.aggregate(internalEvent);
                            }
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                        return WebSocket.Listener.super.onText(webSocket, data, last);
                    }

                    @Override
                    public CompletionStage<?> onClose(WebSocket webSocket, int statusCode, String reason) {
                        System.out.println("Closed: " + reason);
                        return WebSocket.Listener.super.onClose(webSocket, statusCode, reason);
                    }

                    @Override
                    public void onError(WebSocket webSocket, Throwable error) {
                        System.err.println("Error occurred: " + error.getMessage());
                    }
                }
        );
        wsFuture.join();
        return null;
    }
}
