package com.mystore.orderservice.dto;

import lombok.Data;

@Data
public class ProductDetails {
    private Long id;
    private String name;
    private Double price;
    private Integer availableQuantity;
}
