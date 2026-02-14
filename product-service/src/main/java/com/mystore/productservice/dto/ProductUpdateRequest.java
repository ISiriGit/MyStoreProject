package com.mystore.productservice.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class ProductUpdateRequest {
    
    private String name;

    private String description;

    @Positive(message = "Pricae must be greater than 0")
    private Double price;
    
    @PositiveOrZero(message = "Quantity cannot be negative")
    private Integer quantity;
}
