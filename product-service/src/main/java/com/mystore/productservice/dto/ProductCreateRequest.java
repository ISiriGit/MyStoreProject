package com.mystore.productservice.dto;

import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class ProductCreateRequest {

    @NotBlank(message = "Product name cannot be empty")
    private String name;

    @NotBlank(message = "Description cannot be empty")
    private String description;

    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be greater than 0")
    private Double price;

    @NotNull(message = "Quantity cannot be null")
    @PositiveOrZero(message = "Quantity cannot be negative")
    private Integer quantity;

    @NotBlank(message = "Category cannot be empty")
    private String category;

    @NotBlank(message = "Brand cannot be empty")
    private String brand;
}
