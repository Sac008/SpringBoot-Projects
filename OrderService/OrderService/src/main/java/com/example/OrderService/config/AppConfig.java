package com.example.OrderService.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {

    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

// Adding @LoadBalanced on a restTemplate enables client-side load balancing,
// it becomes smart enough to intercept the local service names and resolve them into actual instances
// Urls from Eureka.

// @LoadBalanced annotation contacts eureka and fetch the particular instance mentioned in
// "http://ECOMMERCESPRING/api/products/"(ECOMMERCESPRING). If there are multiple instances
// via some algorithm it fetches one of them, and this is all done by @LoadBalanced.