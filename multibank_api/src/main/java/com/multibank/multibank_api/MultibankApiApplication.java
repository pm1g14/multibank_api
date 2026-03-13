package com.multibank.multibank_api;

import com.multibank.multibank_api.adapters.output.MarketDataWebsocketClient;
import com.multibank.multibank_api.domain.model.MarketParameters;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@SpringBootApplication
public class MultibankApiApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(MultibankApiApplication.class, args);
        MarketDataWebsocketClient client = context.getBean(MarketDataWebsocketClient.class);
        Executor executor = Executors.newVirtualThreadPerTaskExecutor();
        executor.execute(() -> client.subscribe(new MarketParameters("btcusdt", "1s")));
        executor.execute(() -> client.subscribe(new MarketParameters("btcusdc", "1s")));
        executor.execute(() -> client.subscribe(new MarketParameters("ethusdc", "1s")));
        executor.execute(() -> client.subscribe(new MarketParameters("solusdc", "1s")));
    }

}
