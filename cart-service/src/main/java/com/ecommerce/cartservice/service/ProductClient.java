package com.ecommerce.cartservice.service;

import com.ecommerce.cartservice.dto.ProductDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
public class ProductClient {

    private final RestClient restClient;

    public ProductClient(@Value("${product.service.base-url:http://localhost:8082}") String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public ProductDto getProductById(Long productId) {
        try {
            return restClient.get()
                    .uri("/api/products/getProductById/{id}", productId)
                    .retrieve()
                    .body(ProductDto.class);
        } catch (org.springframework.web.client.HttpClientErrorException e) {
            log.warn("Client error fetching product with id: {} - Status: {}", productId, e.getStatusCode());
            return null;
        } catch (org.springframework.web.client.HttpServerErrorException e) {
            log.error("Server error fetching product with id: {} - Status: {}", productId, e.getStatusCode());
            return null;
        } catch (Exception e) {
            log.error("Unexpected error fetching product with id: {}", productId, e);
            return null;
        }
    }
}


