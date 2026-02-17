package com.mystore.productservice.mapper;

import com.mystore.productservice.dto.ProductCreateRequest;
import com.mystore.productservice.dto.ProductResponse;
import com.mystore.productservice.model.Product;

public class ProductMapper {

    public static Product toEntity(ProductCreateRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setCategory(request.getCategory()); // Set category to null for now, as it's not included in the ProductCreateRequest DTO
        return product;
    }

    public static ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setQuantity(product.getQuantity());
        response.setCategory(product.getCategory());
        response.setBrand(product.getBrand());
        response.setCreatedAt(product.getCreatedAt());
        response.setUpdatedAt(product.getUpdatedAt());

        return response;
    }
}
