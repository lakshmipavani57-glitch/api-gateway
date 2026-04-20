package com.practice.microservices.api_gateway.config;

import org.springframework.boot.actuate.health.StatusAggregator;
import org.springframework.boot.actuate.health.SimpleStatusAggregator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HealthConfig {

    //Spring boot 3 is not creating this bean by default which is required by circuit breaker,
    // so we have to create this bean manually, otherwise we will get an error "No StatusAggregator found"
    //It was created by default till Spring boot 2
    @Bean
    public StatusAggregator statusAggregator() {
        return new SimpleStatusAggregator();
    }
}

