package com.example.f1_predictor.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient openF1WebClient() {
        return WebClient.builder()
                .baseUrl("https://api.openf1.org/v1")
                .build();
    }
}
