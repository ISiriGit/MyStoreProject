package com.mystore.productservice.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import com.mystore.productservice.dto.ProductCreateRequest;
import com.mystore.productservice.dto.ProductUpdateRequest;
import com.mystore.productservice.exception.ProductNotFoundException;
import com.mystore.productservice.model.Product;

import jakarta.transaction.Transactional;

@SpringBootTest
@Transactional
class ProductServiceTest {

    @Autowired
    private ProductService productService;

    @Test
    void contextLoads() {
        // placeholder to ensure Spring context loads
    }
    @Test
    void testCreateProduct() {
        // 1. Prepare input DTO
        ProductCreateRequest request = new ProductCreateRequest();
        request.setName("Test Product2");
        request.setDescription("This is a test product2");
        request.setPrice(88.88);
        request.setQuantity(20);

        // 2. Call the service
        Product savedProduct = productService.createProduct(request);

        // 3. Verify the results
        assertNotNull(savedProduct.getId(), "Saved product should have an ID");
        assertEquals(request.getName(), savedProduct.getName());
        assertEquals(request.getDescription(), savedProduct.getDescription());
        assertEquals(request.getPrice(), savedProduct.getPrice());
        assertEquals(request.getQuantity(), savedProduct.getQuantity());
    }
    @Test
    void testUpdateNonExistentProductThrowsException() {
        // Arrange
        ProductUpdateRequest updateRequest = new ProductUpdateRequest();
        updateRequest.setName("Test");
        updateRequest.setPrice(100.0);

        Long invalidId = 999L; // ID that does not exist

        // Act & Assert
        assertThrows(ProductNotFoundException.class, () -> {
            productService.updateProduct(invalidId, updateRequest);
        });
    }

}
