package com.mystore.orderservice.client;

import com.mystore.orderservice.dto.ProductDetails;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductServiceClient {

    private final RestTemplate restTemplate;

    public ProductServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ProductDetails getProductById(Long productId) {

        String url = "http://localhost:8080/api/products/" + productId;

        return restTemplate.getForObject(url, ProductDetails.class);
    }

    public List<ProductDetails> getProductsByIds(List<Long> productIds) {

        String url = "http://localhost:8080/api/products/bulk";
        ResponseEntity<List<ProductDetails>> response =
            restTemplate.exchange(url, HttpMethod.POST, new HttpEntity<>(productIds), 
                              new ParameterizedTypeReference<List<ProductDetails>>() {});
    
        List<ProductDetails> products = response.getBody() != null ? response.getBody() : List.of();

        //validating the fetched products against the requested productIds
        Set<Long> returnedIds = products.stream().
                    map(product -> product.getId()).collect(Collectors.toSet());
        List<Long> missingProducts= productIds.stream().filter(id -> !returnedIds.contains(id)).toList();
        if(!missingProducts.isEmpty()){
            throw new RuntimeException("Products not found for IDs: " + missingProducts);
        }
        return products;
    }
}
