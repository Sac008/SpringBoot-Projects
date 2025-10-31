package com.example.OrderService.clients;

import com.example.OrderService.dto.ProductDto;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductServiceClient {

    private final RestTemplate restTemplate;

    public ProductServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ProductDto getProductById(Long productId) {
        // don't hardcore the url , we will use Service Discovery
        String url = "http://ECOMMERCESPRING/api/products/" + productId;

        ResponseEntity<ProductDto> response = restTemplate.getForEntity(url , ProductDto.class);
        return response.getBody();
    }
}
